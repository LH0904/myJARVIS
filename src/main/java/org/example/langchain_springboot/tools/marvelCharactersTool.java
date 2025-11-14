package org.example.langchain_springboot.tools;

import dev.langchain4j.agent.tool.Tool;
import org.example.langchain_springboot.pojo.marvelCharacters;
import org.example.langchain_springboot.service.marvelCharactersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class marvelCharactersTool {
    @Autowired
    private  marvelCharactersService marvelCharactersService;

    //1.添加新的角色信息
    @Tool("添加新的角色信息")
    public void addCharacter(String name, String alias, String affiliation, String first_appearance, String abilities, String status){
        marvelCharacters marvelCharacters = new marvelCharacters()
                .setName(name)
                .setAlias(alias)
                .setAffiliation(affiliation)
                .setFirst_appearance(first_appearance)
                .setAbilities(abilities)
                .setStatus(status);
        marvelCharactersService.insert(marvelCharacters);
    }
    //2.根据角色外号查询角色信息
    @Tool("根据角色英文名或代号查询角色信息")
    public marvelCharacters getCharacterByAlias(String alias){
        return marvelCharactersService.selectByAlias(alias);
    }
}
