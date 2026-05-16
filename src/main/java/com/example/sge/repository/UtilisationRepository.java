package com.example.sge.repository;

import com.example.sge.model.Utilisateur;
import org.springframework.stereotype.Repository;

@Repository
public interface UtilisateurRepository
        extends JpaRepository <Utilisateur, Long> {

        Optional<Utilisateur> findByUsername (String username);
}
