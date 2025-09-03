package com.isabella.WebService_Uppgifter_Lektion_6;

import com.isabella.WebService_Uppgifter_Lektion_6.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.awt.*;

public interface UserRepository extends JpaRepository <User, Long> {

}
