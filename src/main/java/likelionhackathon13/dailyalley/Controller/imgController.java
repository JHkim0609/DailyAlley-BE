package likelionhackathon13.dailyalley.Controller;

import io.minio.GetPresignedObjectUrlArgs;
import io.minio.MinioClient;
import io.minio.http.Method;
import io.swagger.v3.oas.annotations.Operation;
import likelionhackathon13.dailyalley.Exception.DuplicatenameException;
import likelionhackathon13.dailyalley.Exception.NotExistenceException;
import likelionhackathon13.dailyalley.Exception.NotExistencenameException;
import likelionhackathon13.dailyalley.Service.imgService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.concurrent.TimeUnit;

@RestController
@RequiredArgsConstructor
public class imgController {
    private final imgService imgService;
    private MinioClient minioClient;

    @Operation(
            summary = "이미지 업로드 url 신청",
            description = "storeId: 가게 고유 번호, name: 이미지 이름 /// 저장할 이름에 확장자 있어야 합니다.jpg, .png등"
    )
    @GetMapping("/putimg")
    public ResponseEntity<?> uploadimg(@RequestParam long storeId, String name) {
        try{
            String presignedurl = imgService.putimg(storeId, name);
            return ResponseEntity.ok(Map.of("url", presignedurl));
        } catch (NotExistenceException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("message", e.getMessage()));
        } catch (DuplicatenameException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("message", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("message", e.getMessage()));
        }
    }
    @Operation(
            summary = "이미지 업로드 url 신청",
            description = "storeId: 가게 고유 번호, name: 이미지 이름 /// 조회할 이름에 확장자 있어야 합니다.jpg, .png등"
    )
    @GetMapping("/getimg")
    public ResponseEntity<?> downloadimg(@RequestParam long storeId, String name) {
        try {
            String presignedurl = imgService.getimg(storeId, name);
            return ResponseEntity.ok(Map.of("url", presignedurl));
        } catch (NotExistencenameException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("message", e.getMessage()));
        } catch (NotExistenceException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("message", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("message", "서버에서 불가피한 문제가 생겼습니다."));
        }
    }
}
