package ru.org.samsonov.backend.utils;

import org.springframework.stereotype.Component;
import ru.org.samsonov.backend.model.api.v1.exception.BadRequestError;
import ru.org.samsonov.backend.model.api.v1.exception.Error;
import ru.org.samsonov.backend.model.testconfiguration.TestConfiguration;
import ru.org.samsonov.backend.model.testconfiguration.TestProfile;

import java.util.Optional;

@Component
public class TestProjectUtils {

    public TestProfile validateTestProfile(TestProfile testProfile) {
        if (testProfile.getGroups() == null || testProfile.getGroups().isEmpty()) {
            throw new BadRequestError(Error.BAD_REQUEST, "Empty profile!");
        }

        testProfile.getGroups().stream()
                .flatMap(group -> group.getRequests().stream())
                .forEach(request -> {
                    if (null == request.getMethod()) {
                        throw new BadRequestError(Error.BAD_REQUEST, "Empty HTTP method value!");
                    }

                    if (null == request.getUrl()) {
                        throw new BadRequestError(Error.BAD_REQUEST, "Empty URL value!");
                    }
                });

        return testProfile;
    }

    public TestConfiguration completeDurationInformation(TestConfiguration testConfiguration) {
        TestConfiguration result = testConfiguration.toBuilder()
                .stepLength(Optional.ofNullable(testConfiguration.getStepLength()).orElse(0L))
                .rampUp(Optional.ofNullable(testConfiguration.getRampUp()).orElse(0L))
                .rampDown(Optional.ofNullable(testConfiguration.getRampDown()).orElse(0L))
                .durationAddedOnLastStep(Optional.ofNullable(testConfiguration.getDurationAddedOnLastStep()).orElse(0L))
                .build();

        result.setTotalDuration(
                result.getStepCount()
                        * (result.getRampUp() + result.getStepLength())
                        + result.getDurationAddedOnLastStep()
                        + result.getRampDown()
        );

        return result;
    }
}
