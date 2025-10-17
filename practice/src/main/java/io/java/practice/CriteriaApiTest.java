package io.java.practice;

import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

import java.util.List;

public class CriteriaApiTest {

    private EntityManager entityManager;

    public List<Users> getUsers(String name) {
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();

        CriteriaQuery<Users> criteriaQuery = criteriaBuilder.createQuery(Users.class);
        Root<Users> usersRoot = criteriaQuery.from(Users.class);

        //if searching for string fields use like
        Predicate predicate = criteriaBuilder.like(usersRoot.get("name"), "paras");

        //if searching for numbers use gt
        Predicate numPredicate = criteriaBuilder.gt(usersRoot.get("phone"), 123);

        criteriaQuery.select(usersRoot).where(predicate);

        List<Users> usersList = entityManager.createQuery(criteriaQuery).getResultList();
        return usersList;
    }
}
