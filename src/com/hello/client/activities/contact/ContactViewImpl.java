package com.hello.client.activities.home;

import java.util.List;
//import java.util.Random;
import com.google.gwt.core.client.GWT;
import com.google.gwt.uibinder.client.UiBinder;
import com.google.gwt.uibinder.client.UiField;
import com.google.gwt.user.client.ui.FlowPanel;
import com.google.gwt.user.client.ui.Image;
import com.google.gwt.user.client.ui.Label;
import com.google.gwt.user.client.ui.Widget;
import com.hello.client.activities.basic.BasicViewImpl;
import com.hello.client.activities.home.ContactView;
import com.hello.shared.model.Course;

public class ContactViewImpl extends BasicViewImpl implements ContactView  {

    private static ContactViewImplUiBinder uiBinder = GWT.create(ContactViewImplUiBinder.class);

    interface ContactViewImplUiBinder extends UiBinder<Widget, ContactViewImpl> {}

    @UiField
    FlowPanel courseListPanel;

//    private static final String[] IMAGE_LIST = {
//        "image1.png",
//        "image2.png",
//        "image3.png",
//        "image4.png"
//    };
//    private static final Random RANDOM = new Random();
//
//    private String getRandomImageUrl() {
//        return IMAGE_LIST[RANDOM.nextInt(IMAGE_LIST.length)];
//    }


    public ContactViewImpl() {
        this.layout.getContainerPanel().add(uiBinder.createAndBindUi(this));
    }

    @Override
    public void setCourses(List<Course> courses) {
        courseListPanel.clear();
        for (Course course : courses) {
        	FlowPanel card = new FlowPanel();
        	card.addStyleName("courseCard");



        	Image img = new Image(course.getImageUrl());
        	img.addStyleName("courseImg");

            card.add(img);

            
            		
            		
            Label title = new Label(course.getTitle());
            title.addStyleName("courseTitle");
            card.add(title);

            Label price = new Label(course.getPrice()+" VND");
            price.addStyleName("coursePrice");
            card.add(price);
            
            


            courseListPanel.add(card);
        }
    }
}