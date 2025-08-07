package ru.org.samsonov.backend.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import feign.Client;
import feign.Feign;
import feign.Response;
import feign.codec.ErrorDecoder;
import lombok.extern.log4j.Log4j2;
import org.apache.http.conn.ssl.NoopHostnameVerifier;
import org.apache.http.conn.ssl.TrustStrategy;
import org.apache.http.ssl.SSLContexts;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.org.samsonov.backend.model.api.v1.exception.Error;
import ru.org.samsonov.backend.model.api.v1.exception.InternalServerError;
import ru.org.samsonov.backend.model.testplangenerator.UnsupportedPluginsException;

import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import java.io.IOException;

@Configuration
@Log4j2
public class CustomFeignConfiguration {

    @Bean
    public Feign.Builder feignBuilder() {
        Client trustSSLSockets = new Client.Default(
                getSSLSocketFactory(),
                new NoopHostnameVerifier());

        log.info("feignBuilder called");
        return Feign.builder().client(trustSSLSockets)
                .errorDecoder(new CustomErrorDecoder());
    }

    private SSLSocketFactory getSSLSocketFactory() {
        try {
            TrustStrategy acceptingTrustStrategy = (chain, authType) -> {
                //Do your validations
                return true;
            };

            SSLContext sslContext = SSLContexts.custom().loadTrustMaterial(null, acceptingTrustStrategy).build();
            return sslContext.getSocketFactory();
        } catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    @Log4j2
    public static class CustomErrorDecoder implements ErrorDecoder {
        private final ErrorDecoder defaultErrorDecoder = new Default();

        @Override
        public Exception decode(String methodKey, Response response) {

            switch (response.status()) {
                case 501:
                    try {
                        UnsupportedPluginsException exception = new ObjectMapper().readValue(response.body().asReader(), UnsupportedPluginsException.class);
                        return UnsupportedPluginsException.builder()
                                .testingTool(exception.getTestingTool())
                                .unsupportedClasses(exception.getUnsupportedClasses())
                                .unsupportedPlugins(exception.getUnsupportedPlugins())
                                .build();
                    } catch (IOException e) {

                        log.error("Caught exception - failed to read response body from test plan generator! Cause:", e);
                        return new InternalServerError(Error.INTERNAL_SERVER_ERROR, "Test plan file contains unsupported elements", e);
                    }
                default:
                    return defaultErrorDecoder.decode(methodKey, response);
            }
        }
    }
}
