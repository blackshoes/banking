package com.banking.transaction.service.external;

import com.banking.sharedlib.dto.request.TnxDTORequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "account-service")
public interface AccountClient {

    @PostMapping("account/transfer")
    ResponseEntity transfer(@RequestBody TnxDTORequest tnxDTORequest);
}
