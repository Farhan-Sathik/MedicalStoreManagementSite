package com.MedicalStoreManagementSite.Repository;

import com.MedicalStoreManagementSite.Model.Medicine;
import com.MedicalStoreManagementSite.Model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface MedicineRepository extends JpaRepository<Medicine, Long> {

    Page<Medicine> findByUser(User user, Pageable pageable);

    @Query("SELECT m FROM Medicine m WHERE m.name LIKE %:name% AND m.user = :user")
    Page<Medicine> searchByNameAndUser(@Param("name") String name, @Param("user") User user, Pageable pageable);

    long countByUser(User user);
}
