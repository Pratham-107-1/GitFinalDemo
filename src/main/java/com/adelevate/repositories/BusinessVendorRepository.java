package com.adelevate.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.adelevate.entities.BusinessVendor;

public interface BusinessVendorRepository extends JpaRepository<BusinessVendor, Long> {
}
