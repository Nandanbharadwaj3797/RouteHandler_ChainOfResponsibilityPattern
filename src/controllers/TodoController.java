package controllers;

import DTO.Request;
import factory.RequestHandlerFactory;
import schema.Todo;

public class TodoController {

    private Todo createTodo(Request request){
        RequestHandlerFactory.getHandlersForCreateTodo().handle(request);
        // return a new todo
        return new Todo();
    }

}
