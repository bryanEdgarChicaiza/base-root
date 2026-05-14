package ec.com.bc.usuarios.repository;

import ec.com.bc.usuarios.entity.UserEntity;
import ec.com.bc.usuarios.entity.QUserEntity;
import ec.com.bc.usuarios.vo.UserResponseVo;
import org.springframework.stereotype.Repository;
import org.springframework.context.annotation.Lazy;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import com.querydsl.jpa.impl.JPAQueryFactory;
import com.querydsl.jpa.JPQLQuery;
import com.querydsl.core.types.Projections;
import java.util.List;
import java.util.Date;

@Repository
@Lazy
public class UserRepository implements IUserRepository{

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<UserResponseVo> getUserByFirstName(String firstName) {
        JPAQueryFactory queryFactory = new JPAQueryFactory(entityManager);
        
        QUserEntity userEntity = QUserEntity.userEntity;
        
        UserResponseVo result = queryFactory
            .select(Projections.bean(UserResponseVo.class,
                userEntity.id.as("id"),
                userEntity.firstName.as("firstName"),
                userEntity.lastName.as("lastName"),
                userEntity.createdAt.as("createdAt")))
            .from(userEntity)
            .where(userEntity.firstName.eq(firstName))
            .fetchFirst();
            
        return result != null ? List.of(result) : List.of();
    }

    @Override
    public List<UserResponseVo> getAllUsers() {
        JPAQueryFactory queryFactory = new JPAQueryFactory(entityManager);
        
        QUserEntity userEntity = QUserEntity.userEntity;
        
        JPQLQuery<UserResponseVo> query = queryFactory
            .select(Projections.bean(UserResponseVo.class,
                userEntity.id.as("id"),
                userEntity.firstName.as("firstName"),
                userEntity.lastName.as("lastName"),
                userEntity.createdAt.as("createdAt")))
            .from(userEntity);
            
        return query.fetch();
    }
}
