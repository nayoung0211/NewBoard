package com.example.newboard.service;


import com.example.newboard.dto.BoardDTO;
import com.example.newboard.entity.BoardEntity;
import com.example.newboard.repository.BoardRepository;
import jakarta.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

@Service
@RequiredArgsConstructor
public class BoardService {
    private final BoardRepository boardRepository;

    public void save(BoardDTO boardDTO) {
    boardRepository.save(BoardEntity.toSaveEntity(boardDTO));

    }

    public List<BoardDTO> findAll(Model model) {
        List<BoardEntity> boardEntityList = boardRepository.findAll();
        List<BoardDTO> boardDTOList = new ArrayList<>();

        for (BoardEntity boardEntity : boardEntityList) {
            boardDTOList.add(BoardDTO.toBoardDTO(boardEntity));
        }
        return boardDTOList;
    }

    @Transactional
    public void updateHits(Long id) {
        boardRepository.updateHits(id);
    }

    public BoardDTO findById(Long id) {
        Optional<BoardEntity> byId = boardRepository.findById(id);
        if (byId.isPresent()) {
            return BoardDTO.toBoardDTO(byId.get());
        }else {
            return null;
        }
    }

    public void delete(Long id) {
        boardRepository.deleteById(id);
    }

    @Transactional
    public void update(BoardDTO boardDTO) {
      BoardEntity boardEntity = boardRepository.findById(boardDTO.getId()).orElseThrow(() ->
            new IllegalArgumentException("해당 게시글을 찾을 수 없습니다."));
      if(boardEntity.getBoardPass().equals(boardDTO.getBoardPass())) {
          boardEntity.update(boardDTO);
      }else{
          throw  new IllegalArgumentException("비밀번호가 일치하지 않습니다.");
      }
    }
}
