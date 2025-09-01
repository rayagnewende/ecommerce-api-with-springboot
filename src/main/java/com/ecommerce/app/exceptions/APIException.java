package com.ecommerce.app.exceptions;

import org.w3c.dom.css.CSSUnknownRule;

public class APIException extends RuntimeException{
    private static final long serialVersionUID = 1L;

    public APIException() {
    }

    public APIException(String message) {
        super(message);
    }
}
