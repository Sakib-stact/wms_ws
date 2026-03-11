package com.wms.setup.application.port.out;


import com.wms.setup.application.model.Row;

import java.util.List;
import java.util.Optional;

public interface RowRepoPort {
    Row save(Row row);

    Optional<Row> findById(Integer id);

    List<Row> findAll();

    void delete(Integer id);
}
