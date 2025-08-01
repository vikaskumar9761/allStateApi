package com.example.state_api.services;

import java.util.ArrayList;
import java.util.List;

import com.example.state_api.models.StateModel;

public class ServiceApi {
    private static List<StateModel> statesList= new ArrayList<StateModel>();

    static {
        statesList.add(new StateModel(1,"Andhra Pradesh"));
        statesList.add(new StateModel(2,"Arunachal Pradesh"));
        statesList.add(new StateModel(3,"Assam"));
        statesList.add(new StateModel(4,"Bihar"));
        statesList.add(new StateModel(5,"Chhattisgarh"));
        statesList.add(new StateModel(6,"Goa"));
        statesList.add(new StateModel(7,"Gujarat"));
        statesList.add(new StateModel(8,"Haryana"));
        statesList.add(new StateModel(9,"Himachal Pradesh"));
        
        statesList.add(new StateModel(10,"Jharkhand"));
        statesList.add(new StateModel(11,"Karnataka"));
        statesList.add(new StateModel(12,"Kerala"));
        statesList.add(new StateModel(13,"Madhya Pradesh"));
        statesList.add(new StateModel(14,"Maharashtra"));
        statesList.add(new StateModel(15,"Manipur"));
        statesList.add(new StateModel(16,"Meghalaya"));
        statesList.add(new StateModel(17,"Mizoram"));
        statesList.add(new StateModel(18,"Nagaland"));
        statesList.add(new StateModel(19,"Odisha"));
        statesList.add(new StateModel(20,"Punjab"));
        statesList.add(new StateModel(21,"Rajasthan"));
        statesList.add(new StateModel(22,"Sikkim"));
        statesList.add(new StateModel(23,"Tamil Nadu"));
        statesList.add(new StateModel(24,"Telangana"));
        statesList.add(new StateModel(25,"Tripura"));
        statesList.add(new StateModel(26,"Uttar Pradesh"));
        statesList.add(new StateModel(27,"Uttarakhand"));
        statesList.add(new StateModel(28,"West Bengal"));
    }

    public List<StateModel> getStateModel(){
    return statesList;
}

public StateModel getStateModel(String name){
    StateModel state=null;
    state=statesList.stream().filter(s->s.getName().equals(name)).findFirst().get();
    return state;

}
}


