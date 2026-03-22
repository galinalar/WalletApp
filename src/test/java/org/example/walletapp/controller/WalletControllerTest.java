package org.example.walletapp.controller;

import jakarta.validation.ConstraintViolationException;
import org.example.walletapp.mapper.WalletMapper;
import org.example.walletapp.repository.WalletRepository;
import org.example.walletapp.service.WalletOpImpl;
import org.example.walletapp.service.WalletService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.reactive.server.WebTestClient;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(SpringExtension.class)
@WebMvcTest(WalletController.class)
@Import({WalletController.class})
class WalletControllerTest {

    @Autowired
    private MockMvc mockMvc;
    @MockitoBean
    private WalletService walletService;
    @MockitoBean
    private WalletRepository repository;
    @MockitoBean
    private WalletMapper mapper;
    @MockitoBean
    private WalletOpImpl walletOp;

    @Autowired
    private WebTestClient webTestClient;
    @BeforeEach
    public void setUp() {
        walletService = Mockito.mock(WalletService.class);
        repository = Mockito.mock(WalletRepository.class);
        mapper = Mockito.mock(WalletMapper.class);

    }


    @Test
    void getWalletInfo() throws Exception {
        String id = "b96f53b7-152e-4511-81e6-aae3d8734fe3";
//        WalletResponseDto responseDto = new WalletResponseDto(id, BigDecimal.valueOf(1111.11));

//        when(walletService.getWallet(any())).thenReturn(responseDto);//Service.getWallet(walletId)

        mockMvc.perform(MockMvcRequestBuilders.get("/api/v1/wallets/" + id))
                .andExpect(MockMvcResultMatchers.status().isOk());
//        verify()
//        WalletResponseDto result = webTestClient
//                .get().uri("/api/v1/wallets/{id}", id)
//                .exchange()
//                .expectStatus().isOk()
//                .expectBody(WalletResponseDto.class)
//                .returnResult()
//                .getResponseBody();
//
//        verify(walletService, times(1)).getWallet(id);



    }

    @Test
    void getWalletInfoValidError() throws Exception {
        MvcResult result = mockMvc.perform(MockMvcRequestBuilders.get("/api/v1/wallets/" + "iuhiu"))
                .andExpect(MockMvcResultMatchers.status().is4xxClientError()).andReturn();
        assertTrue(result.getResolvedException() instanceof ConstraintViolationException);


    }
}