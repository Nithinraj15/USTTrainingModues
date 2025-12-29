package one.com.security.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import one.com.security.model.Address;
@Repository
public interface AddressRepository extends JpaRepository<Address, Long>{

    
}
