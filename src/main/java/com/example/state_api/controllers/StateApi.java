package com.example.state_api.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.state_api.models.StateModel;
import com.example.state_api.services.ServiceApi;

@RestController
public class StateApi {
    
    private ServiceApi serviceApi = new ServiceApi();
    @GetMapping("/India")
    public List<StateModel> getStateModels(){
        return this.serviceApi.getStateModel();
    }

    @GetMapping("/India/{name}")
    public StateModel getStateModel(@PathVariable() String name){
        return this.serviceApi.getStateModel(name);
    }
}
