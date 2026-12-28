import java.util.List;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.AllArgsConstructor;

@Getter
@Setter
@ToString
@AllArgsConstructor

public class Employee {

    private int id;
    private String name;
    private String email;
    private Department department;
    private List<String> skills;

}