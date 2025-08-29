package net.javaguide.demo.Excection;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class ResourceNotFoundexcecption extends RuntimeException{

    public ResourceNotFoundexcecption(String massege){
        super(massege);
    }
}
