package com.agrovalle.connect.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.agrovalle.connect.model.Agricultor;
import com.agrovalle.connect.repository.AgricultorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Pruebas unitarias para AgricultorService (HU-01). */
class AgricultorServiceTest {

    private AgricultorRepository repository;
    private AgricultorService service;

    @BeforeEach
    void setUp() {
        repository = mock(AgricultorRepository.class);
        service = new AgricultorService(repository);
    }

    @Test
    void registrarAgricultorValidoGuardaCorrectamente() {
        Agricultor entrada = new Agricultor("Carlos Gómez", "Palmira", "111222333");
        when(repository.save(any(Agricultor.class))).thenReturn(entrada);

        Agricultor resultado = service.registrar(entrada);

        assertEquals("Carlos Gómez", resultado.getNombre());
        assertEquals("Palmira", resultado.getMunicipio());
        assertEquals("111222333", resultado.getCedula());
    }

    @Test
    void registrarAgricultorNuloOIncompletoLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> service.registrar(null));
        assertThrows(IllegalArgumentException.class,
                () -> service.registrar(new Agricultor("", "Palmira", "123")));
        assertThrows(IllegalArgumentException.class,
                () -> service.registrar(new Agricultor("Carlos", " ", "123")));
        assertThrows(IllegalArgumentException.class,
                () -> service.registrar(new Agricultor("Carlos", "Palmira", null)));
    }
}