package com.fulbo.backend.exceptions;

public class UserFoundException extends Exception{

    public UserFoundException () {
        super ("El usuario con ese username ya existe en la base de datos, intente nuevamente.");
    }

    public UserFoundException (String msj) {
        super (msj);
    }

}
