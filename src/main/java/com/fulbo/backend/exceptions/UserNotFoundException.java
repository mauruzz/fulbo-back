package com.fulbo.backend.exceptions;

public class UserNotFoundException extends Exception {

    public UserNotFoundException (){
        super ("El usuario con ese username no existe en la base de datos, intente nuevamente.");
    }

    public UserNotFoundException (String msj) {
        super (msj);
    }

}
