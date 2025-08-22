package likelionhackathon13.dailyalley.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class postEntity {
    private Long storeId;
    private String info;
    private String hashtag;
    private String tag;
    @Column(columnDefinition = "TEXT", nullable = true)
    private String body;
    private LocalDateTime created_date;
    private LocalDateTime modify_date;
}