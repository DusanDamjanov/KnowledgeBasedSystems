package com.ftn.winerec.dto;

public class CollectionBottleDto {
    private Long id;
    private String wineName;
    private String purchaseDate; // YYYY-MM-DD
    private String optimalFrom;  // YYYY-MM-DD
    private String optimalTo;    // YYYY-MM-DD
    private boolean opened;

    public Long getId()               { return id; }
    public void setId(Long v)         { this.id = v; }
    public String getWineName()       { return wineName; }
    public void setWineName(String v) { this.wineName = v; }
    public String getPurchaseDate()   { return purchaseDate; }
    public void setPurchaseDate(String v) { this.purchaseDate = v; }
    public String getOptimalFrom()    { return optimalFrom; }
    public void setOptimalFrom(String v)  { this.optimalFrom = v; }
    public String getOptimalTo()      { return optimalTo; }
    public void setOptimalTo(String v)    { this.optimalTo = v; }
    public boolean isOpened()         { return opened; }
    public void setOpened(boolean v)  { this.opened = v; }
}
