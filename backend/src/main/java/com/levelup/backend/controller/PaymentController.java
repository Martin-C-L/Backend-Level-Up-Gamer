package com.levelup.backend.controller;


import cl.transbank.webpay.webpayplus.WebpayPlus;
import cl.transbank.webpay.webpayplus.responses.WebpayPlusTransactionCreateResponse;
import cl.transbank.webpay.webpayplus.responses.WebpayPlusTransactionCommitResponse;
import cl.transbank.common.IntegrationType;
import cl.transbank.webpay.common.WebpayOptions;


import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletResponse; 
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@RestController
@RequestMapping("/api/pagos")
@CrossOrigin(origins = "http://localhost:5173") 
public class PaymentController {

 
    @PostMapping("/iniciar")
    public Map<String, Object> iniciarPago(@RequestBody Map<String, Object> datos) {
        int amount = (int) datos.get("total");
        String buyOrder = "orden-" + new Random().nextInt(100000);
        String sessionId = "sesion-" + new Random().nextInt(100000);

        String returnUrl = "http://localhost:8080/api/pagos/retorno-transbank"; 

        try {
            // Configuración de Integración (Pruebas)
            WebpayOptions options = new WebpayOptions(
                "597055555532", 
                "579B532A7440BB0C9079DED94D31EA1615BACEB56610332264630D42D0A36B1C", 
                IntegrationType.TEST
            );
            
            WebpayPlus.Transaction tx = new WebpayPlus.Transaction(options);

            WebpayPlusTransactionCreateResponse response = tx.create(
                buyOrder, sessionId, amount, returnUrl
            );

            Map<String, Object> respuesta = new HashMap<>();
            respuesta.put("url", response.getUrl());
            respuesta.put("token", response.getToken());
            return respuesta;

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error al iniciar pago: " + e.getMessage());
        }
    }

   
    @RequestMapping(value = "/retorno-transbank", method = {RequestMethod.GET, RequestMethod.POST})
    public void procesarRetornoTransbank(@RequestParam(value = "token_ws", required = false) String token, 
                                         @RequestParam(value = "TBK_TOKEN", required = false) String tbkToken,
                                         HttpServletResponse response) throws IOException {
        
        if (token == null && tbkToken != null) {
             response.sendRedirect("http://localhost:5173/payment/result?status=aborted");
             return;
        }

        try {
            WebpayOptions options = new WebpayOptions(
                "597055555532", 
                "579B532A7440BB0C9079DED94D31EA1615BACEB56610332264630D42D0A36B1C", 
                IntegrationType.TEST
            );
            WebpayPlus.Transaction tx = new WebpayPlus.Transaction(options);

            WebpayPlusTransactionCommitResponse commitResponse = tx.commit(token);

            String status = String.valueOf(commitResponse.getStatus());

            if ("AUTHORIZED".equals(status) && commitResponse.getResponseCode() == 0) {
                response.sendRedirect("http://localhost:5173/payment/result?status=success");
            } else {
                response.sendRedirect("http://localhost:5173/payment/result?status=failure");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("http://localhost:5173/payment/result?status=error");
        }
    }
}