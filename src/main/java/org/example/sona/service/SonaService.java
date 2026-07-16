package org.example.sona.service;

import org.aspectj.apache.bcel.classfile.Module;
import org.example.sona.dto.*;
import org.example.sona.entity.Marketing;
import org.example.sona.entity.Teacher;
import org.example.sona.entity.Users;
import org.example.sona.exception.InvalidUserProfile;
import org.example.sona.repository.MarketingRepository;
import org.example.sona.repository.TeacherRepository;
import org.example.sona.repository.UserRepository;
import org.example.sona.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SonaService {
    private final UserRepository user_repo;
    private final TeacherRepository teacher_repo;
    private final MarketingRepository mark_repo;
    private final PasswordEncoder password_Encoder;
    private final JwtUtil jwt_utill_file;

    public SonaService(JwtUtil jwt_utill_file,UserRepository user_repo,TeacherRepository teacher_repo,MarketingRepository mark_repo,PasswordEncoder password_Encoder){
        this.user_repo=user_repo;
        this.teacher_repo=teacher_repo;
        this.mark_repo=mark_repo;
        this.password_Encoder=password_Encoder;
        this.jwt_utill_file=jwt_utill_file;
    }

    public Users signup(UserRequest user_request) {
        if (user_request.getRole().equals("abc")) {
            throw new InvalidUserProfile("user role not be admin");
        }
        String encryptedpassword=password_Encoder.encode(user_request.getPassword());
        Users obj1=new Users(user_request.getUsername(),encryptedpassword,user_request.getRole());
        return user_repo.save(obj1);
    }


    /////////////////////////////////////////////////////////////////////////////
    public LoginResponse login(LogingRequest log_request)
    {
        Users user = user_repo
                .findByUsername(log_request.getUsername())
                .orElseThrow(() ->
                        new RuntimeException("Invalid username"));

        if (!password_Encoder.matches(
                log_request.getPassword(),
                user.getPassword()
        )) {
            throw new RuntimeException("Invalid password");
        }

        String token =
                jwt_utill_file.genarate_token(
                        user.getUsername());

        return new LoginResponse(
                token,
                user.getRole()
        );
    }
///////////////////////////////////////////////////////////////////////////////////
public Teacher createTeacherProfile(
        TeacherRequest teacherRequest,
        String username) {

    Users user = user_repo.findByUsername(username)
            .orElseThrow(() ->
                    new RuntimeException("User not found"));

    Teacher teacher = new Teacher(
            teacherRequest.getFullname(),
            teacherRequest.getEmail(),
            user
    );

    return teacher_repo.save(teacher);
}

////////////////////////////////////////////////////////////////////////////////////
public Marketing createMarketingProfile(
        MarketingRequest request,
        String username) {

    Users user = user_repo.findByUsername(username)
            .orElseThrow(() ->
                    new RuntimeException("User not found"));

    if (mark_repo.findByUser(user).isPresent()) {
        throw new RuntimeException(
                "Marketing profile already exists");
    }

    Marketing marketing = new Marketing(
            request.getFullname(),
            request.getEmail(),
            user
    );

    return mark_repo.save(marketing);
}
///////////////////////////////////////////////////////////////////////////////////////
public ProfileResponse getMarketingProfile(
        String username){

    Users user =
            user_repo.findByUsername(username)
                    .orElseThrow();

    Marketing marketing =
            mark_repo.findByUser(user)
                    .orElseThrow();

    return new ProfileResponse(
            marketing.getFullname(),
            marketing.getEmail(),
            user.getRole()
    );
}

//***********************************************************
public ProfileResponse getTeacherProfile(
        String username){

    Users user =
            user_repo.findByUsername(username)
                    .orElseThrow();

    Teacher teacher =
            teacher_repo.findByUser(user)
                    .orElseThrow();

    return new ProfileResponse(
            teacher.getFullname(),
            teacher.getEmail(),
            user.getRole()
    );
}
//********************************************************************
public ProfileResponse getAdminProfile(
        String username){

    Users user =
            user_repo.findByUsername(username)
                    .orElseThrow();

    return new ProfileResponse(
            user.getUsername(),
            user.getUsername(),
            user.getRole()
    );
}
////////////////////////////////////////////////////////////////////////////
//public List<Users> getAllUsers() {

  //  return user_repo.findAll();

//}

public List<UserResponse> getAllUsers() {

    return user_repo.findAll()
            .stream()
            .map(user ->
                    new UserResponse(
                            user.getId(),
                            user.getUsername(),
                            user.getRole()
                    ))
            .toList();
}

    public String deleteUser(int id) {

        Users user = user_repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        if(user.getRole().equalsIgnoreCase("ADMIN")){
            throw new RuntimeException(
                    "Admin cannot be deleted");
        }

        user_repo.delete(user);

        return "User deleted successfully";
    }


    }



