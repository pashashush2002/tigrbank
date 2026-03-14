package com.example.tigrbank;

public abstract class TemplateExportAndImport {
    protected void prepareAll() {
    }
    protected abstract void exportData();
    protected abstract void importData();
    protected void saveAll() {
    }
    public void Export() {
        prepareAll();
        exportData();
    }
    public void Import() {
        importData();
        saveAll();
    }
}
