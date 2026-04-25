package yoot.day1.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;
import yoot.day1.common.enums.TeacherRole;
import yoot.day1.domain.AuditableEntity;

@Entity
@Data
public class Teachers extends AuditableEntity {

    @Column(length = 20, nullable = false, unique = true)
    private String teacher_code;

    @Column(length = 100, nullable = false)
    private String full_name;

    @Column(length = 20, nullable = false, unique = true)
    private String phone;

    @Column(length = 100)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TeacherRole teacherRole;

    @Column(length = 255)
    private String cccdImageUrl;

    @Column(nullable = false)
    private boolean isActive;
}
