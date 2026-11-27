package simple.simpleboard.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity 
public class Writing {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; //작성 계시물 id
    private String name; //작성 계시자 이름
    private String text; // 계시물 본문
    private String title; // 계시물 타이틀
    private Long code;



    public Long getId() {
        return id;
    }
    public Long setId(long id) {
        this.id = id;
        return id;
    }

    public String getName() {
        return name;
    }
    public String setName(String name){
        this.name = name;
        return name;
    }

        public String getText() {
        return text;
    }
    public String setText(String text) {
        this.text = text;
        return text;
    }

        public String getTitle() {
        return title;
    }
    public String setTitle(String title) {
        this.title = title;
        return title;
    }

    public Long getCode() {
        return code;
    }
    public Long setCode(long code) {
        this.code = code;
        return code;
    }
}
