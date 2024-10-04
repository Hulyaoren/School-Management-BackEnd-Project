package com.project.schoolmanagment.controller.business;


import com.project.schoolmanagment.payload.request.business.LessonProgramRequest;
import com.project.schoolmanagment.payload.response.business.LessonProgramResponse;
import com.project.schoolmanagment.payload.response.business.ResponseMessage;
import com.project.schoolmanagment.service.business.LessonProgramService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/lessonPrograms")
@RequiredArgsConstructor
public class LessonProgramController {

    private final LessonProgramService lessonProgramService;


    @PreAuthorize("hasAnyAuthority('Admin','Dean','ViceDean')")
    @PostMapping("/save")
    public ResponseMessage<LessonProgramResponse> saveLessonProgram(
            @RequestBody @Valid LessonProgramRequest lessonProgramRequest) {
        return lessonProgramService.saveLessonProgram(lessonProgramRequest);
    }
    //TODO
    //HULYA get all lesson programs
    @PreAuthorize("hasAnyAuthority('Admin','Dean','ViceDean','Teacher','Student')")
    @GetMapping("/getAll")
    public List<LessonProgramResponse> getAllLessonPrograms(){
        return lessonProgramService.getAllLessonPrograms();
    }



    //TODO
    //RUMEYSA get by Id

    //TODO
    //URANUS delete by Id

    @PreAuthorize("hasAnyAuthority('Admin','Dean','ViceDean','Student','Teacher')")
    @GetMapping("/getAllUnassigned")
    public List<LessonProgramResponse>getAllUnassigned(){
        return lessonProgramService.getAllUnassigned();
    }
    @PreAuthorize("hasAnyAuthority('Admin','Dean','ViceDean','Student','Teacher')")
    @GetMapping("/getAllAssigned")
    public List<LessonProgramResponse>getAllAssigned(){
        return lessonProgramService.getAllAssigned();
    }


}
