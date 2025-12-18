package com.example.project3.Controller;

import com.example.project3.Api.ApiResponse;
import com.example.project3.DTOIn.AccountDTOIn;
import com.example.project3.DTOIn.DepositWithdrawDTOIn;
import com.example.project3.DTOIn.TransferDTOIn;
import com.example.project3.DTOOut.AccountDTOOut;
import com.example.project3.Model.User;
import com.example.project3.Service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/account")
@RequiredArgsConstructor
public class AccountController {
    private final AccountService accountService;

    @PostMapping("/create")
    public ResponseEntity<?> createAccount(@AuthenticationPrincipal User user, @Valid @RequestBody AccountDTOIn accountDTOIn) {
        accountService.createAccount(user, accountDTOIn);
        return ResponseEntity.status(200).body(new ApiResponse("Account has been created"));
    }
    @GetMapping("/get")
    public ResponseEntity<?> getAllAccounts() {
        return ResponseEntity.status(200).body(accountService.getAllAccounts());
    }
    @GetMapping("/get/{accountId}")
    public ResponseEntity<?> getAccountById(@PathVariable Integer accountId) {
        return ResponseEntity.status(200).body(accountService.getAccountById(accountId));
    }

    @GetMapping("/my-accounts")
    public ResponseEntity<?> getMyAccounts(@AuthenticationPrincipal User user) {
        return ResponseEntity.status(200).body(accountService.getMyAccounts(user));
    }

    @PutMapping("/update/{accountId}")
    public ResponseEntity<?> updateAccount(@PathVariable Integer accountId, @Valid @RequestBody AccountDTOIn accountDTOIn) {
        accountService.updateAccount(accountId, accountDTOIn);
        return ResponseEntity.status(200).body(new ApiResponse("Account has been updated"));
    }

    @DeleteMapping("/delete/{accountId}")
    public ResponseEntity<?> deleteAccount(@PathVariable Integer accountId) {
        accountService.deleteAccount(accountId);
        return ResponseEntity.status(200).body(new ApiResponse("Account has been deleted"));
    }

    @PutMapping("/activate/{accountId}")
    public ResponseEntity<?> activateAccount(@PathVariable Integer accountId) {
        accountService.activateAccount(accountId);
        return ResponseEntity.status(200).body(new ApiResponse("Account activated successfully"));
    }

    @PutMapping("/block/{accountId}")
    public ResponseEntity<?> blockAccount(@PathVariable Integer accountId) {
        accountService.blockAccount(accountId);
        return ResponseEntity.status(200).body(new ApiResponse("Account blocked successfully"));
    }

    @PostMapping("/deposit")
    public ResponseEntity<?> deposit(@AuthenticationPrincipal User user, @Valid @RequestBody DepositWithdrawDTOIn depositWithdrawDTOIn) {
        accountService.deposit(user, depositWithdrawDTOIn);
        return ResponseEntity.status(200).body(new ApiResponse("A deposit has been made, amount: " + depositWithdrawDTOIn.getAmount()));
    }

    @PostMapping("/withdraw")
    public ResponseEntity<?> withdraw(@AuthenticationPrincipal User user, @Valid @RequestBody DepositWithdrawDTOIn depositWithdrawDTOIn) {
        accountService.withdraw(user, depositWithdrawDTOIn);
        return ResponseEntity.status(200).body(new ApiResponse("A Withdraw has been made, amount: " + depositWithdrawDTOIn.getAmount()));
    }

    @PostMapping("/transfer")
    public ResponseEntity<?> transfer(@AuthenticationPrincipal User user, @Valid @RequestBody TransferDTOIn transferDTOIn) {
        accountService.transfer(user, transferDTOIn);
        return ResponseEntity.status(200).body(new ApiResponse("A Transfer has been made, amount: " + transferDTOIn.getAmount()));
    }

}
