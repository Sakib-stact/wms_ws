package com.wms.setup.application.service;

import com.wms.setup.application.model.Row;
import com.wms.setup.application.port.in.RowUseCase;
import com.wms.setup.application.port.out.RowRepoPort;

import java.util.List;

public class RowService implements RowUseCase {
    private final RowRepoPort repositoryPort;

    public RowService(RowRepoPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public Row createRow(Row row) {
        return repositoryPort.save(row);
    }

    @Override
    public Row updateRow(Integer rowId, String rowCode, String rowName) {
        Row row = repositoryPort.findById(rowId)
                .orElseThrow(() -> new RuntimeException("Row not found"));

        row.update(rowCode, rowName);
        return repositoryPort.save(row);
    }

    @Override
    public void deleteRow(Integer rowId) {
        repositoryPort.delete(rowId);
    }

    @Override
    public Row getRow(Integer rowId) {
        return repositoryPort.findById(rowId)
                .orElseThrow(() -> new RuntimeException("Row not found"));
    }

    @Override
    public List<Row> getAllRows() {
        return repositoryPort.findAll();
    }
}
