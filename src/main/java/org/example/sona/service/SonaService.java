package org.example.sona.service;

import org.aspectj.apache.bcel.classfile.Module;
import org.example.sona.dto.LogingRequest;
import org.example.sona.dto.MarketingRequest;
import org.example.sona.dto.TeacherRequest;
import org.example.sona.dto.UserRequest;
import org.example.sona.entity.Marketing;
import org.example.sona.entity.Teacher;
import org.example.sona.entity.Users;
import org.example.sona.exception.InvalidUserProfile;
import org.example.sona.repository.MarketingRepository;
import org.example.sona.repository.TeacherRepository;
import org.example.sona.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class SonaService {
    private final UserRepository user_repo;
    private final TeacherRepository teacher_repo;
    private final MarketingRepository mark_repo;
    private final PasswordEncoder password_Encoder;

    public SonaService(UserRepository user_repo,TeacherRepository teacher_repo,MarketingRepository mark_repo,PasswordEncoder password_Encoder){
        this.user_repo=user_repo;
        this.teacher_repo=teacher_repo;
        this.mark_repo=mark_repo;
        this.password_Encoder=password_Encoder;
    }

    public Users signup(UserRequest user_request) {
        if (user_request.getRole().equals("admin")) {
            throw new InvalidUserProfile("user role not be admin");
        }
        String encryptedpassword=password_Encoder.encode(user_request.getPassword());
        Users obj1=new Users(user_request.getUsername(),encryptedpassword,user_request.getRole());
        return user_repo.save(obj1);
    }
    /////////////////////////////////////////////////////////////////////////////
    public Users login(LogingRequest log_request)
    {
        Users obj2 = user_repo
                .findByUsername(log_request.getUsername())
                .orElseThrow(() ->
                        new RuntimeException("Invalid username"));

        if (password_Encoder.matches(
                log_request.getPassword(),
                obj2.getPassword()
        )) {
            return obj2;
        }

        throw new RuntimeException("Invalid password");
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
        MarketingRequest marketingRequest,
        String username) {

    Users user = user_repo.findByUsername(username)
            .orElseThrow(() ->
                    new RuntimeException("User not found"));

    Marketing marketing = new Marketing(
            marketingRequest.getFullname(),
            marketingRequest.getEmail(),
            user
    );

    return mark_repo.save(marketing);
}
///////////////////////////////////////////////////////////////////////////////////////

    }



