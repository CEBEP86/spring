package ru.org.samsonov.backend.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import ru.org.samsonov.backend.model.api.v1.ContentFormat;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.time.Instant;

/**
 * @author Samsonov K.
 *
 * <p>Обьект транспортировки данных проекта пользователя</p>
 */
@Data
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class TestProjectDto {

    /**
     * Идентификатор проекта
     */
    private Long id;

    /**
     * Название проекта
     */
    @NotNull
    @NotEmpty
    private String name;

    /**
     * Комментарий
     */
    private String comment;

    /**
     * Таймстемп создания
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", timezone = "UTC")
    private Instant createdOn;

    /**
     * Таймстемп последнего изменения
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", timezone = "UTC")
    private Instant lastModified;

    /**
     * Сам тест-проект
     */
    @NotNull
    @NotEmpty
    @ToString.Exclude
    private String content;

    /**
     * Формат представления тест-проекта в поле testProjectContent
     */
    @NotNull
    private ContentFormat contentFormat;

    /**
     * Формат представления тест-проекта в поле testProjectContent
     */
    private String downloadLink;

    /**
     * Тип нагрузки
     */
    private TestType testType;

    /**
     * Общее колличество запросов
     */
    private Long requestCount;

    /**
     * Общая продолжительность теста
     */
    private Long totalDuration;

}
