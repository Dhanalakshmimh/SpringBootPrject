package com.product.crud.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductDTO {

	private Long pid;
    private String pname;
    private String pdec;
    private String pimg;


    public ProductDTO(Long pid, String pname, String pdec, String pimg) {
        this.pid = pid;
        this.pname = pname;
        this.pdec = pdec;
        this.pimg = pimg;
    }

    public Long getPid() {
        return pid;
    }

    public void setPid(Long pid) {
        this.pid = pid;
    }

    public String getPname() {
        return pname;
    }

    public void setPname(String pname) {
        this.pname = pname;
    }

    public String getPdec() {
        return pdec;
    }

    public void setPdec(String pdec) {
        this.pdec = pdec;
    }

    public String getPimg() {
        return pimg;
    }

    public void setPimg(String pimg) {
        this.pimg = pimg;
    }
}