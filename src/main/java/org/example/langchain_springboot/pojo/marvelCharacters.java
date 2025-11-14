package org.example.langchain_springboot.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import dev.langchain4j.agent.tool.P;
import dev.langchain4j.model.output.structured.Description;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class marvelCharacters {
    @TableId(type = IdType.AUTO)
    @Description("角色ID")
    private int id;
    @Description("角色姓名")
    private String name;
    @Description("角色英文名或代号")
    private String alias;
    @Description("角色所属组织")
    private String affiliation;
    @Description("角色首次登场电影")
    private String first_appearance;
    @Description("角色核心能力或特点")
    private String abilities;
    @Description("角色当前状态（存活、牺牲、未知）")
    private String status;
}
