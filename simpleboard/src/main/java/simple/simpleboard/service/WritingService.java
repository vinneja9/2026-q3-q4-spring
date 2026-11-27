package simple.simpleboard.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import simple.simpleboard.domain.Writing;
import simple.simpleboard.repository.WritingRepository;

@Service
@Transactional  
public class WritingService {
    private final WritingRepository writingRepository;
    
    public WritingService(WritingRepository writingRepository){
        this.writingRepository = writingRepository;
    }
    
    //글작성
    public Writing makeWriting (Writing writing){
        writingRepository.save(writing);
        return writing;
    }
    //모든 글 보여주기
    public List<Writing> showAllWriting(){
        return writingRepository.findAll();
    }
    //id로 검색(이걸로 계시글도 보자, 모든글을 제목으로 보여주고 클릭하면 id 검색으로 날리기.)
    public Optional<Writing> showWritingById(Long id){
        return writingRepository.findById(id);
    }
    //제목으로 검색
    public List<Writing> showWritingByTitle(String title){
        return writingRepository.findByTitle(title);
    }
    //작성자로 검색
    public List<Writing> showWritingByName(String name){
        return writingRepository.findByName(name);
    }

    //글 지우기
    public void removeWriting(Writing writing){
        writingRepository.removeWriting(writing);
    }

}
