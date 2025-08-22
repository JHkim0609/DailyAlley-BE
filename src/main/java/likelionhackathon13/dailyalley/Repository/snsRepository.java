package likelionhackathon13.dailyalley.Repository;

import likelionhackathon13.dailyalley.Entity.snsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface snsRepository extends JpaRepository<snsEntity, String> {
}