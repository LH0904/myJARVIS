package org.example.langchain_springboot.service.Impl;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.langchain_springboot.mapper.marvelCharactersMapper;
import org.example.langchain_springboot.pojo.marvelCharacters;
import org.example.langchain_springboot.service.marvelCharactersService;
import org.springframework.stereotype.Service;
@Service
public class marvelCharactersServiceImpl extends ServiceImpl<marvelCharactersMapper, marvelCharacters> implements marvelCharactersService {


    @Override
    public void insert(marvelCharacters marvelCharacters) {
        this.save(marvelCharacters);
    }

    @Override
    public marvelCharacters selectByAlias(String alias) {
        return this.getOne(new LambdaQueryWrapper<marvelCharacters>().eq(marvelCharacters::getAlias, alias));
    }
}
