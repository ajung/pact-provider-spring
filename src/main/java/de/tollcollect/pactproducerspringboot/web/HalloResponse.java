package de.tollcollect.pactproducerspringboot.web;

public class HalloResponse {
    private String status;
    private String message;
    private String einsminuseins;
    private String name;

    public HalloResponse() {
    }

    public HalloResponse(String status, String message) {
        this.status = status;
        this.message = message;
    }

    public HalloResponse(String status, String message, String einsminuseins, String name) {
        this.status = status;
        this.message = message;
        this.einsminuseins = einsminuseins;
        this.name = name;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getEinsminuseins() {
        return einsminuseins;
    }

    public void setEinsminuseins(String einsminuseins) {
        this.einsminuseins = einsminuseins;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
