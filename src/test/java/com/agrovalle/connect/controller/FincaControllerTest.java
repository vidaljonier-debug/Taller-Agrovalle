package com.agrovalle.connect.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.agrovalle.connect.model.Finca;
import com.agrovalle.connect.service.FincaService;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

/** Pruebas unitarias para FincaController (HU-04). */
class FincaControllerTest {

    @Test
    void buscarPorMunicipioRetornaListaDeFincas() {
        FincaService fincaService = mock(FincaService.class);
        when(fincaService.buscarPorMunicipio("Palmira")).thenReturn(List.of());

        FincaController controller = new FincaController(fincaService);
        ResponseEntity<List<Finca>> respuesta = controller.buscarPorMunicipio("Palmira");

        assertEquals(HttpStatus.OK, respuesta.getStatusCode());
        assertEquals(0, respuesta.getBody().size());
    }
}