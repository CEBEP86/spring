package ru.org.samsonov.backend.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ru.org.samsonov.backend.entity.TestProject;
import ru.org.samsonov.backend.dto.TestProjectDto;

/**
 * @author Samsonov K.
 *
 * <p>Сервис работы с проектами</p>
 */
public interface TestProjectService {

    /**
     * Получение тестовых проектов пользователя
     *
     * @param userId   Идентификтор пользователя
     * @param pageable пагинация
     * @return Список тестовыз проектов пользователя
     */
    Page<TestProjectDto> getTestProjectsByUser(Long userId, Pageable pageable);

    /**
     * Получение тестового проекта пользователя для скачаивания
     *
     * @param userId        Идентификтор пользователя
     * @param testProjectId Идентификтор тестового проекта
     * @return тестовый проект
     */
    TestProjectDto getTestProjectForDownload(Long userId, Long testProjectId);

    /**
     * Создание проекта
     *
     * @param userId         Идентификатор пользователя
     * @param testProjectDto json, содержащий метаданные и yml с настройками проекта
     * @return Cохранённый проект
     */
    TestProjectDto createTestProject(Long userId, TestProjectDto testProjectDto);

    /**
     * Создание проекта
     *
     * @param userId         Идентификатор пользователя
     * @param testProjectDto json, содержащий метаданные и yml с настройками проекта
     * @return Cохранённый проект
     */
    TestProjectDto updateTestProject(Long userId, Long testProjectId, TestProjectDto testProjectDto);

    /**
     * Получение тестового проекта
     *
     * @param userId        Идентификтор пользователя
     * @param testProjectId Идентификтор тестового проекта
     * @return тестовый проект
     */
    TestProject getTestProject(Long userId, Long testProjectId);

    /**
     * Удаление тестового проекта
     *
     * @param userId        Идентификтор пользователя
     * @param testProjectId Идентификтор тестового проекта
     */
    void deleteTestProject(Long userId, Long testProjectId);
}
