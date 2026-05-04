package com.riwi.talent.model;

import java.util.List;

public interface EmpleadoDAO {
    void create(EmpleadoRecord empleado);
    List<EmpleadoRecord> readAll();
    void update(EmpleadoRecord empleado);
    void delete(int id);
}
