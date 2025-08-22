package likelionhackathon13.dailyalley.Service;

import likelionhackathon13.dailyalley.Dto.StoreDto;
import likelionhackathon13.dailyalley.Entity.StoreEntity;
import likelionhackathon13.dailyalley.Exception.NotExistenceException;
import likelionhackathon13.dailyalley.Repository.StoreRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StoreService {
    private final StoreRepository storeRepository;

    public long write(StoreDto dto){
        try {
            StoreEntity entity = StoreEntity
                    .builder()
                    .name(dto.getName())
                    .type(dto.getType())
                    .location(dto.getLocation())
                    .descript(dto.getDescript())
                    .created_date(LocalDateTime.now())
                    .modify_date(LocalDateTime.now())
                    .build();
            storeRepository.save(entity);
            return entity.getStoreId();
        } catch(Exception e) {
            throw new RuntimeException();
        }
    }

    public StoreDto findById(Long id) {
        Optional<StoreEntity> temp = storeRepository.findById(id);
        if (temp.isEmpty()) throw new NotExistenceException();
        StoreDto dto = new StoreDto();
        dto.entitytodto(temp.get());
        return dto;
    }
}
