package com.ai.controller;

import com.ai.pojo.Case_Situation;
import com.ai.pojo.Casecontent;
import com.ai.pojo.Casedata;
import com.ai.service.CaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class CaseController {

    @Autowired
    private CaseService caseService;

    @PostMapping("/case")
    public ArrayList<Casedata> CaseController(@RequestBody Case_Situation situation) {
        //调用Service
        //System.out.println("case:"+caseService.GetCase(situation.getSituation()).size());
	//对文件的更改
    //对文件的更改
        return caseService.GetCase(situation.getSituation());
    }
}
