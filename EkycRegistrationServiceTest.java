package com.example.ekyc.service;

import com.example.ekyc.dto.RegistrationRequest;
import com.example.ekyc.dto.RegistrationResponse;
import com.example.ekyc.entity.EkycAccount;
import com.example.ekyc.repository.EkycAccountRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Lớp Unit Test kiểm thử EkycRegistrationServiceImpl sử dụng JUnit 5 và Mockito.
 */
@ExtendWith(MockitoExtension.class)
public class EkycRegistrationServiceTest {

    @Mock
    private EkycAccountRepository accountRepository;

    @InjectMocks
    private EkycRegistrationServiceImpl registrationService;

    private RegistrationRequest validRequest;

    @BeforeEach
    void setUp() {
        validRequest = new RegistrationRequest(
                "Nguyễn Văn An",
                "0912345678",
                "annv@gmail.com",
                "037202012345"
        );
    }

    /**
     * Test case kiểm thử đăng ký thành công (Happy Path).
     */
    @Test
    void registerAccount_Success() {
        // Arrange
        when(accountRepository.existsByPhone(validRequest.getPhone())).thenReturn(false);
        when(accountRepository.existsByCitizenId(validRequest.getCitizenId())).thenReturn(false);
        
        EkycAccount savedAccount = new EkycAccount(
                validRequest.getFullName(),
                validRequest.getPhone(),
                validRequest.getEmail(),
                validRequest.getCitizenId(),
                "9700123456",
                "ACTIVE"
        );
        savedAccount.setId(1L);
        when(accountRepository.save(any(EkycAccount.class))).thenReturn(savedAccount);

        // Act
        RegistrationResponse response = registrationService.registerAccount(validRequest);

        // Assert
        assertNotNull(response);
        assertEquals(1L, response.getAccountId());
        assertEquals("9700123456", response.getAccountNumber());
        assertEquals("ACTIVE", response.getStatus());

        verify(accountRepository, times(1)).existsByPhone(validRequest.getPhone());
        verify(accountRepository, times(1)).existsByCitizenId(validRequest.getCitizenId());
        verify(accountRepository, times(1)).save(any(EkycAccount.class));
    }

    /**
     * Test case kiểm thử lỗi trùng số điện thoại.
     */
    @Test
    void registerAccount_DuplicatePhone_ThrowsRuntimeException() {
        // Arrange
        when(accountRepository.existsByPhone(validRequest.getPhone())).thenReturn(true);

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            registrationService.registerAccount(validRequest);
        });

        assertEquals("Số điện thoại này đã tồn tại trên hệ thống!", exception.getMessage());
        verify(accountRepository, never()).save(any(EkycAccount.class));
    }

    /**
     * Test case kiểm thử lỗi trùng số CCCD.
     */
    @Test
    void registerAccount_DuplicateCitizenId_ThrowsRuntimeException() {
        // Arrange
        when(accountRepository.existsByPhone(validRequest.getPhone())).thenReturn(false);
        when(accountRepository.existsByCitizenId(validRequest.getCitizenId())).thenReturn(true);

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            registrationService.registerAccount(validRequest);
        });

        assertEquals("Số CCCD này đã được đăng ký tài khoản trước đó!", exception.getMessage());
        verify(accountRepository, never()).save(any(EkycAccount.class));
    }

    /**
     * Test case kiểm thử họ tên để trống.
     */
    @Test
    void registerAccount_EmptyName_ThrowsIllegalArgumentException() {
        // Arrange
        validRequest.setFullName("");

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            registrationService.registerAccount(validRequest);
        });

        assertEquals("Họ tên không được để trống!", exception.getMessage());
        verify(accountRepository, never()).save(any(EkycAccount.class));
    }

    /**
     * Test case kiểm thử số điện thoại không hợp lệ.
     */
    @Test
    void registerAccount_InvalidPhone_ThrowsIllegalArgumentException() {
        // Arrange
        validRequest.setPhone("0123456789"); // Sai đầu số di động VN

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            registrationService.registerAccount(validRequest);
        });

        assertEquals("Số điện thoại không hợp lệ!", exception.getMessage());
        verify(accountRepository, never()).save(any(EkycAccount.class));
    }

    /**
     * Test case kiểm thử số CCCD không hợp lệ (không đủ 12 số).
     */
    @Test
    void registerAccount_InvalidCitizenId_ThrowsIllegalArgumentException() {
        // Arrange
        validRequest.setCitizenId("0372020123"); // 10 chữ số (thiếu)

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            registrationService.registerAccount(validRequest);
        });

        assertEquals("Số CCCD phải có đúng 12 chữ số!", exception.getMessage());
        verify(accountRepository, never()).save(any(EkycAccount.class));
    }
}
