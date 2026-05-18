package com.fullstackproject.crudfullstack.Repository;

import com.fullstackproject.crudfullstack.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {


}
