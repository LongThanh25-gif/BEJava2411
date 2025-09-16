package vn.com.t3h.controller.resource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import vn.com.t3h.service.ClaimService;
import vn.com.t3h.service.dto.ClaimDTO;
import vn.com.t3h.service.dto.reponse.BaseResponse;

import java.time.LocalDate;
import java.util.List;

/*
  Đánh dấu đây là 1 controller trả về dữ liệu dạng json cho api
 */
@RestController
@RequestMapping("/api/claim")
public class ClaimResource {

    @Autowired
    private ClaimService claimService;
    // localhost:8080/api/claim?page=0&size=4&claimCode=C001&fromDate=2024-04-28
    @GetMapping()
    public ResponseEntity<BaseResponse<List<ClaimDTO>>> getListClaim(
            @RequestParam(required = false) String claimCode, // required = false: có thể truyền param hoặc không truyên vào
            @RequestParam(required = false) LocalDate fromDate,
            @RequestParam(required = false) LocalDate toDate,
            @RequestParam(required = false) String codeStatus,
            Pageable pageable) {
        BaseResponse<List<ClaimDTO>> response = claimService.getClaim(claimCode, fromDate, toDate, codeStatus, pageable);
        return ResponseEntity.ok(response);
    }
}
