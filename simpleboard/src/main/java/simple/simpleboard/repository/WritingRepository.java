package simple.simpleboard.repository;

import java.util.List;
import java.util.Optional;

import simple.simpleboard.domain.Writing;

public interface WritingRepository {

    Writing save(Writing writing); //저장
    List<Writing> findAll(); //모든 계시물 다 보여주기
    Optional<Writing> findById(Long id); // 글의 id로 찾기
    List<Writing> findByName(String name); // 작성자 이름 검색
    List<Writing> findByTitle(String title); // 작성자 이름 검색
    void  removeWriting(Writing writing); // 글 지우기

}
