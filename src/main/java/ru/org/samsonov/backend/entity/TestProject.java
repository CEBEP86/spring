package ru.org.samsonov.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ru.org.samsonov.backend.model.api.v1.ContentFormat;
import ru.org.samsonov.backend.dto.TestType;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.time.Instant;

/**
 * @author Samsonov K.
 *
 * <p>Проект пользователя</p>
 */
@Data
@Entity
@Table(name = "TEST_PROJECT")
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class TestProject {

    /**
     * Идентификатор проекта
     */
    @Id
    @Column(name = "id", nullable = false)
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "test_projects_id_sequence")
    @SequenceGenerator(name = "test_projects_id_sequence",
            sequenceName = "SEQ_TEST_PROJECT", allocationSize = 1)
    private Long id;

    /**
     * Идентификатор пользователя
     */
    @Column(name = "user_id")
    private Long userId;

    /**
     * Дата создания
     */
    @NotNull
    private Instant createdOn;

    /**
     * Дата последнего изменения
     */
    @NotNull
    private Instant lastModified;

    /**
     * Идентикатор файла в s3
     */
    @NotNull
    private String location;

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
     * Тип представления проекта в сохранённом файле
     */
    @Enumerated(EnumType.STRING)
    private ContentFormat contentFormat;


    /**
     * Тип нагрузки
     */
    @Enumerated(EnumType.STRING)
    private TestType testType;

    /**
     * Общее колличество запросов
     */
    private Integer requestCount;

    /**
     * Общая продолжительность теста
     */
    private Long totalDuration;
}
