package com.senpaiclub.senpaiclub.entity.TiposEnum;

public enum TipoUsuario {
    USER("user"),
    ADMIN("admin");

    private String role;

    TipoUsuario(String role){
        this.role = role;
    }

    public String getRole(){
        return role;
    }

}
