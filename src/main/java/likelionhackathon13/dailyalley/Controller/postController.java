package likelionhackathon13.dailyalley.Controller;

import likelionhackathon13.dailyalley.Dto.postDto;
import likelionhackathon13.dailyalley.Exception.NotExistenceException;
import likelionhackathon13.dailyalley.Service.postService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
public class postController {
    private final postService postService;

    @PostMapping("/ai")
    public ResponseEntity<?> posttoai(@RequestBody postDto dto) {
        try {
            postService.posttoai(dto);
            return ResponseEntity.ok(Map.of("message", "입력성공"));
        } catch(NotExistenceException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("message", e.getMessage()));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("message", "서버에서 불가피한 문제가 생겼습니다."));
        }
    }

    @GetMapping("/ai")
    public ResponseEntity<?> aitopost(@RequestParam Long storeId) {
        try {
            return ResponseEntity.ok(Map.of("contents", postService.aitopost(storeId)));
        } catch (NotExistenceException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("message", e.getMessage()));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("message", "서버에서 불가피한 문제가 생겼습니다."));
        }
    }
}