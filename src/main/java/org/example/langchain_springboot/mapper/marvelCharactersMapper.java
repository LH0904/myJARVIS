package org.example.langchain_springboot.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.example.langchain_springboot.pojo.marvelCharacters;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface marvelCharactersMapper extends BaseMapper<marvelCharacters> {

}
