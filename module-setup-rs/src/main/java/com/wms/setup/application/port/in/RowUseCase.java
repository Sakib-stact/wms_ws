package com.wms.setup.application.port.in;


import com.wms.setup.application.model.Row;

import java.util.List;

public interface RowUseCase {

    Row createRow(Row row);

    Row updateRow(Integer rowId, String rowCode, String rowName);

    void deleteRow(Integer rowId);

    Row getRow(Integer rowId);

    List<Row> getAllRows();
}
