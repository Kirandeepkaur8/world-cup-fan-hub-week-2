package com.cpan228.World.Cup.Event.Hub.repository;

import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface WatchEventRepository extends JpaRepository<WatchEvent, Long> {

}