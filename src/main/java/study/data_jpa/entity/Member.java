package study.data_jpa.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@ToString(of = {"id", "userName", "age"})
@NamedQuery(  //실무에서 실제로 잘 사용하지 않지만 큰 장점이 하나 있음. 정적 쿼리이기 때문에 애플리케이션 실행시점에 오류를 잡아낼 수 있음.
        name = "Member.findByUsername",
        query = "select m from Member m where m.username = :username" //장점: 애플리케이션 실행시점에 얘를 한번 파싱을 해서 오류를 잡아낼 수 있음. 파라미터가 m.username이 m.fdjsakname이렇게 잘못 적어도 잡아줌.
)
@NamedEntityGraph(name = "Member.all", attributeNodes = @NamedAttributeNode("team"))
public class Member extends JpaBaseEntity {

    @Id
    @GeneratedValue
    @Column(name = "member_id")
    private Long id;
    private String username;
    private int age;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "team_id")
    private Team team;


    public Member(String username) {
        this.username = username;
    }

    public Member(String username, int age) {
        this.username = username;
        this.age = age;
    }

    public Member(String member, int age, Team team) {
        this.username = member;
        this.age = age;
        if (team != null) {
            changeTeam(team);
        }
    }

    public void changeTeam(Team team) {
        this.team = team;
        team.getMembers().add(this);
    }
}
