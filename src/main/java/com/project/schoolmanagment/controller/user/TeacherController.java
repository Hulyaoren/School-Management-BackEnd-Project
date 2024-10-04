package com.project.schoolmanagment.controller.user;

import com.project.schoolmanagment.payload.request.business.AddLessonProgram;
import com.project.schoolmanagment.payload.request.user.TeacherRequest;
import com.project.schoolmanagment.payload.response.business.ResponseMessage;
import com.project.schoolmanagment.payload.response.user.StudentResponse;
import com.project.schoolmanagment.payload.response.user.UserResponse;
import com.project.schoolmanagment.service.user.TeacherService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/teacher")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherService teacherService;

    @PreAuthorize("hasAnyAuthority('Admin')")
    @PostMapping("/save")
    public ResponseMessage<UserResponse>saveTeacher(@RequestBody @Valid TeacherRequest teacherRequest){
        return teacherService.save(teacherRequest);
    }

    @PreAuthorize("hasAnyAuthority('Admin','Dean','ViceDean')")
    @PutMapping("/update/{userId}")
    public ResponseMessage<UserResponse>updateTeacher(
            @RequestBody @Valid TeacherRequest teacherRequest,
            @PathVariable Long userId){
        return teacherService.updateTeacher(teacherRequest,userId);
    }

    @PreAuthorize("hasAnyAuthority('Teacher')")
    @GetMapping("/getAllstudentsByAdvisorTeacher")
    public List<StudentResponse>getAllstudentsByAdvisorTeacher(
            HttpServletRequest httpServletRequest){
        return teacherService.getAllstudentsByAdvisorTeacher(httpServletRequest);
    }




    @PreAuthorize("hasAnyAuthority('Admin','Dean','ViceDean')")
    @PostMapping("/addLessonProgram")
    public ResponseMessage<UserResponse>addLessonProgram(
            @RequestBody @Valid AddLessonProgram lessonProgram){
        return teacherService.addLessonProgram(lessonProgram);

    }

    @PreAuthorize("hasAnyAuthority('Admin','Dean','ViceDean')")
    @DeleteMapping("/deleteTeacherById/{id}")
    public ResponseMessage<UserResponse>deleteById(@PathVariable Long id){

        return teacherService.deleteById(id);
    }

    @PreAuthorize("hasAnyAuthority('Admin','Dean','ViceDean')")
    @GetMapping ("/getAllTeacher")
    public List<UserResponse>getAllTeacher(){
        return teacherService.getAllTeacher();
    }
    @PreAuthorize("hasAnyAuthority('Admin','Dean','ViceDean')")
    @GetMapping ("/getTeachersByPage")
    public Page<UserResponse> getTeachersByPage (
            @RequestParam(value = "page",defaultValue = "0") int page,
            @RequestParam(value = "size",defaultValue = "10") int size,
            @RequestParam(value = "sort",defaultValue = "lessonName") String sort,
            @RequestParam(value = "type",defaultValue = "desc") String type){
        return teacherService.getTeacherByPAge(page,size,sort,type);
    }



}
