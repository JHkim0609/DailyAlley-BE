package likelionhackathon13.dailyalley.Service;

import jakarta.persistence.EntityManager;
import likelionhackathon13.dailyalley.Dto.StoreDto;
import likelionhackathon13.dailyalley.Dto.snsDto;
import likelionhackathon13.dailyalley.Entity.StoreEntity;
import likelionhackathon13.dailyalley.Entity.snsEntity;
import likelionhackathon13.dailyalley.Exception.DuplicateIdException;
import likelionhackathon13.dailyalley.Exception.NotExistenceException;
import likelionhackathon13.dailyalley.Repository.StoreRepository;
import likelionhackathon13.dailyalley.Repository.snsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StoreService {
    private final StoreRepository storeRepository;
    private final snsRepository snsRepository;
    private final AES256 aes256;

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

    public void snswrite(snsDto dto) throws Exception {
        Optional<snsEntity> temp = snsRepository.findById(dto.getSnsId());
        if (temp.isPresent()) throw new DuplicateIdException();
        snsEntity entity = snsEntity
                .builder()
                .storeId(dto.getStoreId())
                .snsId(dto.getSnsId())
                .password(aes256.encrypt(dto.getPassword()))
                .type(dto.getType())
                .created_date(LocalDateTime.now())
                .modify_date(LocalDateTime.now())
                .build();
        snsRepository.save(entity);
    }
}
