package ru.org.samsonov.backend.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.org.samsonov.backend.entity.TestProject;

import java.util.Optional;

@Repository
public interface TestProjectRepository extends JpaRepository<TestProject, Long> {

    Page<TestProject> findAllByUserId(Long userId, Pageable pageable);

    Optional<TestProject> findByUserIdAndId(Long userId, Long id);

    void deleteByUserIdAndId(Long userId, Long id);
}
