
package com.kafkademo.consumer.repository;
import com.kafkademo.consumer.entity.Ride;
import org.springframework.data.jpa.repository.JpaRepository;
public interface RideRepository extends JpaRepository<Ride, Long>{

}