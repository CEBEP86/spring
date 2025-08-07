package ru.org.samsonov.backend.controller;

import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.org.samsonov.backend.dto.TestProjectDto;
import ru.org.samsonov.backend.service.TestProjectService;

import javax.validation.Valid;

/**
 * @author Samsonov Konstantin
 *
 * <p>Контроллер проектов</p>
 */
@RestController
@RequestMapping("/api/v1/project")
@Log4j2
public class TestProjectController {

    /**
     * Сервис работы с проектами
     */
    private final TestProjectService testProjectService;

    /**
     * Конструктор Контроллера проектов пользователя
     *
     * @param testProjectService - Сервис работы с файлами теста
     */
    @Autowired
    public TestProjectController(TestProjectService testProjectService) {
        this.testProjectService = testProjectService;
    }

    /**
     * Получение списка тестовых проектов из хранилища
     *
     * @param pageable - Пагинация
     * @return список тестовых проектов
     */
    @GetMapping
    public ResponseEntity<Page<TestProjectDto>> getTestProjects(@AuthenticationPrincipal Jwt jwt,
                                                                Pageable pageable) {
        Long userId = jwt.getClaim("user_id");
        return ResponseEntity.ok(testProjectService.getTestProjectsByUser(userId, pageable));
    }

    /**
     * Получение тестового проекта из хранилища
     *
     * @param testProjectId - Идентификатор тестового проекта
     * @return тестовый проект
     */
    @GetMapping(path = "/{testProjectId}")
    public ResponseEntity<TestProjectDto> getTestProject(@AuthenticationPrincipal Jwt jwt,
                                                         @PathVariable Long testProjectId) {
        Long userId = jwt.getClaim("user_id");
        return ResponseEntity.ok(testProjectService.getTestProjectForDownload(userId, testProjectId));
    }

    /**
     * Загрузка теста в хранилище
     *
     * @param testProjectDto - json, содержащий метаданные и yml с настройками проекта
     * @return метаданные по сохранённому проекту
     */
    @PostMapping
    public ResponseEntity<TestProjectDto> createTest(@AuthenticationPrincipal Jwt jwt,
                                                     @RequestBody @Valid TestProjectDto testProjectDto) {
        Long userId = jwt.getClaim("user_id");
        log.info("Receiving new project by user {}, projectDto: {}", userId, testProjectDto);
        TestProjectDto result = testProjectService.createTestProject(userId, testProjectDto);
        log.info("Created new test project for user {}: {}", userId, result);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(result);
    }

    /**
     * Загрузка новой версии теста в хранилище
     *
     * @param testProjectDto - json, содержащий метаданные и yml с настройками проекта
     * @return метаданные по сохранённому проекту
     */
    @PutMapping(path = "/{testProjectId}")
    public ResponseEntity<TestProjectDto> updateTest(@AuthenticationPrincipal Jwt jwt,
                                                     @PathVariable Long testProjectId,
                                                     @RequestBody TestProjectDto testProjectDto) {
        Long userId = jwt.getClaim("user_id");
        log.info("Receiving updated project {} by user {}, projectDto: {}", testProjectId, userId, testProjectDto);
        TestProjectDto result = testProjectService.updateTestProject(userId, testProjectId, testProjectDto);
        log.info("Updated test project {} for user {}: {}", testProjectId, userId, result);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(result);
    }

    /**
     * Удаление теста из хранилища
     *
     * @param testProjectId - Идентификатор тестового проекта
     * @return без контента
     */
    @DeleteMapping(path = "/{testProjectId}")
    public ResponseEntity deleteTestProject(@AuthenticationPrincipal Jwt jwt,
                                            @PathVariable Long testProjectId) {
        Long userId = jwt.getClaim("user_id");
        log.info("User {} requested deleting project {}", userId, testProjectId);
        testProjectService.deleteTestProject(userId, testProjectId);
        return ResponseEntity
                .noContent()
                .build();
    }
}
