package edu.rutmiit.demo.demorest.model;

import java.time.LocalDate;

public class Medicament {
    private Long id;
    private String name;
    private String mnn; // МНН
    private String ptn; // ПТН
    private String batchSeries; // партия и серия
    private LocalDate expirationDate; // срок годности
    private Long manufacturerId;

    public Medicament() {}

    public Medicament(Long id, String name, String mnn, String ptn, String batchSeries,
                      LocalDate expirationDate, Long manufacturerId) {
        this.id = id;
        this.name = name;
        this.mnn = mnn;
        this.ptn = ptn;
        this.batchSeries = batchSeries;
        this.expirationDate = expirationDate;
        this.manufacturerId = manufacturerId;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getMnn() { return mnn; }
    public void setMnn(String mnn) { this.mnn = mnn; }

    public String getPtn() { return ptn; }
    public void setPtn(String ptn) { this.ptn = ptn; }

    public String getBatchSeries() { return batchSeries; }
    public void setBatchSeries(String batchSeries) { this.batchSeries = batchSeries; }

    public LocalDate getExpirationDate() { return expirationDate; }
    public void setExpirationDate(LocalDate expirationDate) { this.expirationDate = expirationDate; }

    public Long getManufacturerId() { return manufacturerId; }
    public void setManufacturerId(Long manufacturerId) { this.manufacturerId = manufacturerId; }
}