package study.data_jpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import study.data_jpa.entity.Member;

import java.util.List;

public interface MemberRepository extends JpaRepository<Member, Long> {

    List<Member> findByUsernameAndAgeGreaterThan(String username, int age);

    List<Member> findTop3HelloBy();

//    @Query(name = "Member.findByUsername")
    List<Member> findByUsername(@Param("username") String username);

    /*
    복잡한 JPQL을 바로 넣을 수 있기 때문에 실무에서 자주 사용. 오타가 있으면 애플리케이션 실행시점에 파싱해서 잡아줌.
    결론: 정적 쿼리 -> 간단한거는  스프링데이터JPA에서 이름을 선언하는 식으로
                     복잡한거는 아래 쿼리메소드 방식으로
         동적 쿼리 -> QueryDsl
     */
    @Query("select m from Member m where m.username = :username and m.age = :age")
    List<Member> findUser(@Param("username") String username, @Param("age") int age);
}
