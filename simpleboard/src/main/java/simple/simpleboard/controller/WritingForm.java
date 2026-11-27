package simple.simpleboard.controller;

/**
 * WritingForm
 */
public class WritingForm {

    private String name;
    private String title;
    private String text;
    private Long code;


    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }


    public String getTitle(){
        return title;
    }
    public void setTitle(String title){
        this.title = title;
    }
    
    public String getText(){
        return text;
    }
    public void setText(String text){
        this.text = text;
    }

    public Long getCode(){
        return code;
    }
    public void setCode(Long code){
        this.code = code;
    }
}
