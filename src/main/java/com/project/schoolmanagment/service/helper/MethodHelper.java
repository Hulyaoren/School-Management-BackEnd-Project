package com.project.schoolmanagment.service.helper;

import com.project.schoolmanagment.entity.concretes.business.Meeting;
import com.project.schoolmanagment.entity.concretes.user.User;
import com.project.schoolmanagment.entity.enums.RoleType;
import com.project.schoolmanagment.exception.BadRequestException;
import com.project.schoolmanagment.exception.ConflictException;
import com.project.schoolmanagment.exception.ResourceNotFoundException;
import com.project.schoolmanagment.payload.messages.ErrorMessages;
import com.project.schoolmanagment.repository.business.MeetingRepository;
import com.project.schoolmanagment.repository.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@Component
@RequiredArgsConstructor
public class MethodHelper {

    private final UserRepository userRepository;
    private final MeetingRepository meetingRepository;
    private final MethodHelper methodHelper;

    public User isUserExist(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(()->
                        new ResourceNotFoundException(String.format(ErrorMessages.NOT_FOUND_USER_MESSAGE,userId)));
    }

    public void checkBuildIn(User user){
        if(user.getBuiltIn()){
            throw new BadRequestException(ErrorMessages.NOT_PERMITTED_METHOD_MESSAGE);
        }
    }

    public User loadByUsername(String username){

        User user = userRepository.findByUsername(username);
        if (user==null){
            throw new ResourceNotFoundException(String.format(ErrorMessages.NOT_FOUND_USER_MESSAGE,username));
        }
        return user;
    }

    public void checkIsAdvisor(User user){
        if (!user.getIsAdvisor()){
            throw new BadRequestException(String.format(ErrorMessages.NOT_FOUND_USER_MESSAGE,user.getId()));
        }
    }

    public void checkRole(User user, RoleType roleType){
        if (!user.getUserRole().getRoleType().equals(roleType)){
            throw new ConflictException(ErrorMessages.NOT_HAVE_EXPECTED_ROLE_USER);
        }
    }
public List<User>getUserList(List<Long>idList){
        return userRepository.findByIdList(idList);

}

    public Meeting isMeetingExistById(Long id){
        return meetingRepository.findById(id)
                .orElseThrow(
                        ()->new ResourceNotFoundException(String.format(ErrorMessages.MEET_NOT_FOUND_MESSAGE,id)));
    }

    public void isMeetingMatchedWithTeacher(Meeting meeting, HttpServletRequest servletRequest){
        String username = (String) servletRequest.getAttribute("username");
        User teacher = methodHelper.loadByUsername(username);
        methodHelper.checkIsAdvisor(teacher);
        if(!meeting.getAdvisoryTeacher().getId().equals(teacher.getId())){
            throw new BadRequestException(ErrorMessages.NOT_PERMITTED_METHOD_MESSAGE);
        }
    }


}
