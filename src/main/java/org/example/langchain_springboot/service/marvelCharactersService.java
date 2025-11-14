package org.example.langchain_springboot.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.example.langchain_springboot.mapper.marvelCharactersMapper;
import org.example.langchain_springboot.pojo.marvelCharacters;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

public interface marvelCharactersService extends IService<marvelCharacters> {
    //1.添加新的角色信息
    public void insert(marvelCharacters marvelCharacters);
    //2.根据角色外号查询角色信息
    public marvelCharacters selectByAlias(String alias);
}
