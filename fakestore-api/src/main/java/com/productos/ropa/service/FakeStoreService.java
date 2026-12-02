package com.productos.ropa.service;

import com.productos.ropa.dto.ProductoApiDTO;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Service
public class FakeStoreService {

    private static final String API_URL = "https://fakestoreapi.com/products";

    public List<ProductoApiDTO> obtenerProductosExternos() {
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.set("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) SpringBootFakeStoreClient/1.0");
        HttpEntity<Void> entity = new HttpEntity<>(headers);

        ResponseEntity<ProductoApiDTO[]> response = restTemplate.exchange(
                API_URL,
                HttpMethod.GET,
                entity,
                ProductoApiDTO[].class
        );

        ProductoApiDTO[] respuesta = response.getBody();
        if (respuesta != null) {
            return Arrays.asList(respuesta);
        }
        return Collections.emptyList();
    }

    public Double calcularTotalPrecios(List<ProductoApiDTO> productos) {
        return productos.stream()
                .mapToDouble(ProductoApiDTO::getPrice)
                .sum();
    }
}
