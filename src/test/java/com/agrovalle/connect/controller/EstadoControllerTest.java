package com.agrovalle.connect.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.agrovalle.connect.controller.EstadoController.EstadoResponse;
import java.sql.Connection;
import java.sql.SQLException;
import javax.sql.DataSource;
import org.junit.jupiter.api.Test;

/** Pruebas unitarias para EstadoController. */
class EstadoControllerTest {

    @Test
    void verificarEstadoConConexionActivaRetornaConnected() throws SQLException {
        DataSource dataSource = mock(DataSource.class);
        Connection connection = mock(Connection.class);
        when(dataSource.getConnection()).thenReturn(connection);
        when(connection.isValid(2)).thenReturn(true);

        EstadoController controller = new EstadoController(dataSource, "staging");
        EstadoResponse response = controller.verificarEstado();

        assertEquals("AgroValle Connect", response.aplicacion());
        assertEquals("OK", response.estado());
        assertEquals("staging", response.perfil());
        assertEquals("PostgreSQL Connected", response.baseDatos());
        assertNotNull(response.timestamp());
    }

    @Test
    void verificarEstadoSinDataSourceOConErrorRetornaDisconnected() throws SQLException {
        EstadoController sinBd = new EstadoController(null, "test");
        assertEquals("PostgreSQL Disconnected", sinBd.verificarEstado().baseDatos());

        DataSource dataSourceError = mock(DataSource.class);
        when(dataSourceError.getConnection()).thenThrow(new SQLException("Error de red"));
        EstadoController conError = new EstadoController(dataSourceError, "test");
        assertEquals("PostgreSQL Disconnected", conError.verificarEstado().baseDatos());
    }
}