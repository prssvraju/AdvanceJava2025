package com.srkr.ex;
import javax.servlet.jsp.tagext.*;
import java.io.IOException;
import javax.servlet.jsp.*;

public class HelloTag extends SimpleTagSupport{
	@Override
	public void doTag() throws JspException, IOException {
		// TODO Auto-generated method stub
		super.doTag();
		
		JspWriter out = getJspContext().getOut();
		out.println("Hello Srkr");
	}
}
