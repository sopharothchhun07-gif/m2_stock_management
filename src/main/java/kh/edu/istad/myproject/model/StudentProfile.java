package kh.edu.istad.myproject.model;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.List;
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "student_profiles")
public class StudentProfile {
    @Id
    @Column(name = "user_id", length = 255, nullable = false)
    private String userId;
    private String biography;
    private String facebookLink;
    private String githubLink;
    private String major;
    private String phoneNumber;
    private String university;
    @OneToMany(mappedBy = "student")
    private List<Enrollment> enrollments;
}