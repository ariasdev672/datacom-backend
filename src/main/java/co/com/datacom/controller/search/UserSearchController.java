package co.com.datacom.controller.search;

import co.com.datacom.dto.search.UserSearchResponseDTO;
import co.com.datacom.service.search.UserSearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/user-search")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('USER', 'ADMIN')")
public class UserSearchController {

    private final UserSearchService userSearchService;

    @GetMapping
    public ResponseEntity<UserSearchResponseDTO> searchByUsername(
            @RequestParam("username") String username) {
        UserSearchResponseDTO result = userSearchService.searchByUsername(username);
        return ResponseEntity.ok(result);
    }
}
