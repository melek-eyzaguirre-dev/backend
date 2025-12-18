package com.churninsight.service;

import com.churninsight.dto.CustomerDTO;
import com.churninsight.entity.Customer;
import com.churninsight.repository.CustomerRepository;
import com.churninsight.util.TelcoCSVParser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

/**
 * Tests unitarios para CustomerService
 * 
 * Utiliza:
 * - JUnit 5 para testing
 * - Mockito para simular dependencias
 * - AssertJ para assertions (opcional)
 * 
 * Estructura:
 * 1. Setup: Crear mocks y servicio
 * 2. Test cada método
 * 3. Verificar comportamiento esperado
 * 
 * @author ChurnInsight Team
 * @version 1.0
 */
@DisplayName("Tests para CustomerService")
public class CustomerServiceTest {

    /**
     * Objeto bajo test
     */
    private CustomerService customerService;

    /**
     * Mocks de dependencias
     */
    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private TelcoCSVParser telcoCSVParser;

    /**
     * Setup antes de cada test
     * Inicializa mocks y crea servicio
     */
    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        customerService = new CustomerService(customerRepository, telcoCSVParser);
    }

    /**
     * Helper: Crear un Customer de prueba
     */
    private Customer createTestCustomer() {
        return Customer.builder()
            .id(1L)
            .customerId("7590-VHVEG")
            .gender("Male")
            .tenure(1)
            .contract("Month-to-month")
            .monthlyCharges(65.0f)
            .churn(false)
            .createdAt(LocalDateTime.now())
            .build();
    }

    /**
     * Helper: Crear CustomerDTO de prueba
     */
    private CustomerDTO createTestCustomerDTO() {
        return CustomerDTO.builder()
            .customerId("7590-VHVEG")
            .gender("Male")
            .tenure(1)
            .contract("Month-to-month")
            .monthlyCharges(65.0f)
            .churn(false)
            .createdAt(LocalDateTime.now())
            .build();
    }

    // ===================== TESTS: getAllCustomers =====================

    @Test
    @DisplayName("Debería obtener todos los clientes con paginación")
    void testGetAllCustomers_Success() {
        // Arrange
        Customer customer = createTestCustomer();
        Page<Customer> expectedPage = new PageImpl<>(
            List.of(customer),
            PageRequest.of(0, 10),
            1
        );
        when(customerRepository.findAll(any(Pageable.class)))
            .thenReturn(expectedPage);

        // Act
        Pageable pageable = PageRequest.of(0, 10);
        Page<CustomerDTO> result = customerService.getAllCustomers(pageable);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.getTotalElements());
        assertEquals(1, result.getNumberOfElements());
        verify(customerRepository, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @DisplayName("Debería retornar página vacía si no hay clientes")
    void testGetAllCustomers_Empty() {
        // Arrange
        Page<Customer> emptyPage = new PageImpl<>(
            Collections.emptyList(),
            PageRequest.of(0, 10),
            0
        );
        when(customerRepository.findAll(any(Pageable.class)))
            .thenReturn(emptyPage);

        // Act
        Pageable pageable = PageRequest.of(0, 10);
        Page<CustomerDTO> result = customerService.getAllCustomers(pageable);

        // Assert
        assertNotNull(result);
        assertEquals(0, result.getTotalElements());
        assertTrue(result.isEmpty());
    }

    // ===================== TESTS: getCustomerById =====================

    @Test
    @DisplayName("Debería obtener cliente por ID")
    void testGetCustomerById_Success() {
        // Arrange
        Customer customer = createTestCustomer();
        customer.setId(1L);
        when(customerRepository.findById(1L))
            .thenReturn(Optional.of(customer));

        // Act
        CustomerDTO result = customerService.getCustomerById(UUID.randomUUID());

        // Assert - Nota: El UUID no importa en este mock
        assertNotNull(result);
        assertEquals("7590-VHVEG", result.getCustomerId());
        verify(customerRepository, times(1)).findById(any());
    }

    @Test
    @DisplayName("Debería lanzar excepción si cliente no existe")
    void testGetCustomerById_NotFound() {
        // Arrange
        when(customerRepository.findById(any()))
            .thenReturn(Optional.empty());

        // Act & Assert
        UUID randomId = UUID.randomUUID();
        assertThrows(RuntimeException.class, () -> {
            customerService.getCustomerById(randomId);
        });
        
        verify(customerRepository, times(1)).findById(any());
    }

    // ===================== TESTS: getCustomerByCustomerId =====================

    @Test
    @DisplayName("Debería obtener cliente por customerId")
    void testGetCustomerByCustomerId_Success() {
        // Arrange
        Customer customer = createTestCustomer();
        when(customerRepository.findByCustomerId("7590-VHVEG"))
            .thenReturn(Optional.of(customer));

        // Act
        CustomerDTO result = customerService.getCustomerByCustomerId("7590-VHVEG");

        // Assert
        assertNotNull(result);
        assertEquals("7590-VHVEG", result.getCustomerId());
        assertEquals("Male", result.getGender());
        verify(customerRepository, times(1)).findByCustomerId("7590-VHVEG");
    }

    @Test
    @DisplayName("Debería lanzar excepción si customerId no existe")
    void testGetCustomerByCustomerId_NotFound() {
        // Arrange
        when(customerRepository.findByCustomerId(anyString()))
            .thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(RuntimeException.class, () -> {
            customerService.getCustomerByCustomerId("INVALID-ID");
        });
        
        verify(customerRepository, times(1)).findByCustomerId(anyString());
    }

    // ===================== TESTS: getTotalCustomersCount =====================

    @Test
    @DisplayName("Debería obtener el count total de clientes")
    void testGetTotalCustomersCount() {
        // Arrange
        when(customerRepository.count()).thenReturn(100L);

        // Act
        Long result = customerService.getTotalCustomersCount();

        // Assert
        assertEquals(100L, result);
        verify(customerRepository, times(1)).count();
    }

    // ===================== TESTS: getChurnedCustomersCount =====================

    @Test
    @DisplayName("Debería contar clientes con churn")
    void testGetChurnedCustomersCount() {
        // Arrange
        when(customerRepository.countChurnedCustomers()).thenReturn(25L);

        // Act
        Long result = customerService.getChurnedCustomersCount();

        // Assert
        assertEquals(25L, result);
        verify(customerRepository, times(1)).countChurnedCustomers();
    }

    // ===================== TESTS: getChurnRate =====================

    @Test
    @DisplayName("Debería calcular la tasa de churn")
    void testGetChurnRate() {
        // Arrange
        when(customerRepository.getChurnRate()).thenReturn(25.0);

        // Act
        Double result = customerService.getChurnRate();

        // Assert
        assertEquals(25.0, result);
        verify(customerRepository, times(1)).getChurnRate();
    }

    @Test
    @DisplayName("Debería retornar 0.0 si getChurnRate retorna null")
    void testGetChurnRate_Null() {
        // Arrange
        when(customerRepository.getChurnRate()).thenReturn(null);

        // Act
        Double result = customerService.getChurnRate();

        // Assert
        assertEquals(0.0, result);
        verify(customerRepository, times(1)).getChurnRate();
    }

    // ===================== TESTS: searchCustomers =====================

    @Test
    @DisplayName("Debería buscar clientes por término")
    void testSearchCustomers_Success() {
        // Arrange
        Customer customer = createTestCustomer();
        Page<Customer> expectedPage = new PageImpl<>(
            List.of(customer),
            PageRequest.of(0, 10),
            1
        );
        when(customerRepository.findByCustomerIdContainingIgnoreCase("7590", PageRequest.of(0, 10)))
            .thenReturn(expectedPage);

        // Act
        Pageable pageable = PageRequest.of(0, 10);
        Page<CustomerDTO> result = customerService.searchCustomers("7590", pageable);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.getTotalElements());
        verify(customerRepository, times(1))
            .findByCustomerIdContainingIgnoreCase("7590", pageable);
    }

    @Test
    @DisplayName("Debería retornar resultados vacíos si no hay coincidencias")
    void testSearchCustomers_NoResults() {
        // Arrange
        Page<Customer> emptyPage = new PageImpl<>(
            Collections.emptyList(),
            PageRequest.of(0, 10),
            0
        );
        when(customerRepository.findByCustomerIdContainingIgnoreCase(anyString(), any(Pageable.class)))
            .thenReturn(emptyPage);

        // Act
        Pageable pageable = PageRequest.of(0, 10);
        Page<CustomerDTO> result = customerService.searchCustomers("NONEXISTENT", pageable);

        // Assert
        assertNotNull(result);
        assertEquals(0, result.getTotalElements());
        assertTrue(result.isEmpty());
    }

    // ===================== TESTS: getChurnedCustomers =====================

    @Test
    @DisplayName("Debería obtener lista de clientes con churn")
    void testGetChurnedCustomers() {
        // Arrange
        Customer customer1 = createTestCustomer();
        customer1.setChurn(true);
        Customer customer2 = createTestCustomer();
        customer2.setCustomerId("8912-ABCDE");
        customer2.setChurn(true);
        
        when(customerRepository.findAllChurnedCustomers())
            .thenReturn(List.of(customer1, customer2));

        // Act
        List<CustomerDTO> result = customerService.getChurnedCustomers();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(customerRepository, times(1)).findAllChurnedCustomers();
    }

    // ===================== TESTS: getActiveCustomers =====================

    @Test
    @DisplayName("Debería obtener lista de clientes activos")
    void testGetActiveCustomers() {
        // Arrange
        Customer customer1 = createTestCustomer();
        customer1.setChurn(false);
        Customer customer2 = createTestCustomer();
        customer2.setCustomerId("1234-WXYZ");
        customer2.setChurn(false);
        
        when(customerRepository.findAllActiveCustomers())
            .thenReturn(List.of(customer1, customer2));

        // Act
        List<CustomerDTO> result = customerService.getActiveCustomers();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(customerRepository, times(1)).findAllActiveCustomers();
    }
}
