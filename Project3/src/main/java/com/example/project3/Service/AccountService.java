package com.example.project3.Service;

import com.example.project3.Api.ApiException;
import com.example.project3.DTOIn.AccountDTOIn;
import com.example.project3.DTOIn.DepositWithdrawDTOIn;
import com.example.project3.DTOIn.TransferDTOIn;
import com.example.project3.DTOOut.AccountDTOOut;
import com.example.project3.Model.Account;
import com.example.project3.Model.Customer;
import com.example.project3.Model.User;
import com.example.project3.Repository.AccountRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountService {
    private final AccountRepository accountRepository;

    public void createAccount(User user, AccountDTOIn accountDTOIn) {

        Customer customer = user.getCustomer();

        if (customer == null) {
            throw new ApiException("Customer profile not found");
        }

        if (accountRepository.findAccountByAccountNumber(accountDTOIn.getAccountNumber()) != null) {
            throw new ApiException("Account number already exists");
        }

        Account account = new Account();
        account.setAccountNumber(accountDTOIn.getAccountNumber());
        account.setBalance(accountDTOIn.getBalance());
        account.setIsActive(false);
        account.setCustomer(customer);

        accountRepository.save(account);
    }


    //in config its by admin
    public List<AccountDTOOut> getAllAccounts() {
        List<Account> accounts = accountRepository.findAll();
        List<AccountDTOOut> accountDTOOuts = new ArrayList<>();

        for (Account a : accounts) {
            String customerName = a.getCustomer().getUser().getName();

            accountDTOOuts.add(new AccountDTOOut(a.getId(), a.getAccountNumber(), a.getBalance(), a.getIsActive(), customerName));
        }

        return accountDTOOuts;
    }


    public AccountDTOOut getAccountById(Integer accountId) {
        Account account = accountRepository.findAccountById(accountId);

        if (account == null) {
            throw new ApiException("Account with id: " + accountId + " not found");
        }

        String customerName = account.getCustomer().getUser().getName();

        return new AccountDTOOut(account.getId(), account.getAccountNumber(), account.getBalance(), account.getIsActive(), customerName);
    }

    //in config its by customer
    public List<AccountDTOOut> getMyAccounts(User user) {

        Customer customer = user.getCustomer();

        if (customer == null) {
            throw new ApiException("Customer profile not found");
        }

        List<Account> accounts = accountRepository.findAllByCustomer(customer);
        List<AccountDTOOut> accountDTOOuts = new ArrayList<>();

        for (Account a : accounts) {
            accountDTOOuts.add(new AccountDTOOut(a.getId(), a.getAccountNumber(), a.getBalance(), a.getIsActive(), user.getName()));
        }

        return accountDTOOuts;
    }


    public void updateAccount(Integer accountId, AccountDTOIn accountDTO) {
        Account account = accountRepository.findAccountById(accountId);

        if (account == null) {
            throw new ApiException("Account with id: " + accountId + " not found");
        }


        if (!account.getAccountNumber().equals(accountDTO.getAccountNumber())) {
            Account existingAccount = accountRepository.findAccountByAccountNumber(accountDTO.getAccountNumber());
            if (existingAccount != null) {
                throw new ApiException("Account number already exists");
            }
        }

        account.setAccountNumber(accountDTO.getAccountNumber());
        account.setBalance(accountDTO.getBalance());

        accountRepository.save(account);
    }


    public void deleteAccount(Integer accountId) {
        Account account = accountRepository.findAccountById(accountId);

        if (account == null) {
            throw new ApiException("Account with id: " + accountId + " not found");
        }

        accountRepository.delete(account);
    }

    //in config its by admin
    public void activateAccount(Integer accountId) {
        Account account = accountRepository.findAccountById(accountId);

        if (account == null) {
            throw new ApiException("Account with id: " + accountId + " not found");
        }

        if (account.getIsActive()) {
            throw new ApiException("Account is already active");
        }

        account.setIsActive(true);
        accountRepository.save(account);
    }


    //in config its by admin
    public void blockAccount(Integer accountId) {
        Account account = accountRepository.findAccountById(accountId);

        if (account == null) {
            throw new ApiException("Account with id: " + accountId + " not found");
        }

        if (!account.getIsActive()) {
            throw new ApiException("Account is already blocked");
        }

        account.setIsActive(false);
        accountRepository.save(account);
    }

    //in config its by user
    @Transactional
    public void deposit(User user, DepositWithdrawDTOIn depositWithdrawDTOIn) {
        Account account = accountRepository.findAccountById(depositWithdrawDTOIn.getAccount_id());

        if (account == null) {
            throw new ApiException("Account with id: " + depositWithdrawDTOIn.getAccount_id() + " not found");
        }

        if (!account.getCustomer().getId().equals(user.getCustomer().getId())) {
            throw new ApiException("You can only deposit to your own accounts");
        }

        if (!account.getIsActive()) {
            throw new ApiException("Account is not active. Cannot deposit.");
        }

        account.setBalance(account.getBalance() + depositWithdrawDTOIn.getAmount());
        accountRepository.save(account);
    }

    @Transactional
    public void withdraw(User user, DepositWithdrawDTOIn depositWithdrawDTOIn) {
        Account account = accountRepository.findAccountById(depositWithdrawDTOIn.getAccount_id());

        if (account == null) {
            throw new ApiException("Account with id: " + depositWithdrawDTOIn.getAccount_id() + " not found");
        }


        if (!account.getCustomer().getId().equals(user.getCustomer().getId())) {
            throw new ApiException("You can only withdraw from your own accounts");
        }

        if (!account.getIsActive()) {
            throw new ApiException("Account is not active. Cannot withdraw.");
        }

        if (account.getBalance() < depositWithdrawDTOIn.getAmount()) {
            throw new ApiException("Insufficient balance. Current balance: " + account.getBalance());
        }

        account.setBalance(account.getBalance() - depositWithdrawDTOIn.getAmount());
        accountRepository.save(account);
    }


    @Transactional
    public void transfer(User user, TransferDTOIn transferDTOIn) {
        Account fromAccount = accountRepository.findAccountById(transferDTOIn.getFrom_account_id());
        Account toAccount = accountRepository.findAccountById(transferDTOIn.getTo_account_id());

        if (fromAccount == null) {
            throw new ApiException("From account with id: " + transferDTOIn.getFrom_account_id() + " not found");
        }

        if (toAccount == null) {
            throw new ApiException("To account with id: " + transferDTOIn.getTo_account_id() + " not found");
        }

        if (!fromAccount.getCustomer().getId().equals(user.getCustomer().getId())) {
            throw new ApiException("You can only transfer from your own accounts");
        }

        if (!fromAccount.getIsActive()) {
            throw new ApiException("From account is not active. Cannot transfer.");
        }

        if (!toAccount.getIsActive()) {
            throw new ApiException("To account is not active. Cannot transfer.");
        }

        if (fromAccount.getId().equals(toAccount.getId())) {
            throw new ApiException("Cannot transfer to the same account");
        }

        if (fromAccount.getBalance() < transferDTOIn.getAmount()) {
            throw new ApiException("Insufficient balance. Current balance: " + fromAccount.getBalance());
        }

        fromAccount.setBalance(fromAccount.getBalance() - transferDTOIn.getAmount());
        toAccount.setBalance(toAccount.getBalance() + transferDTOIn.getAmount());

        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);
    }


}