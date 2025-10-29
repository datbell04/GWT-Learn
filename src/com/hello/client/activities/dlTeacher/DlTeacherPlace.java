package com.hello.client.activities.dlTeacher;

import com.google.gwt.place.shared.Place;
import com.google.gwt.place.shared.PlaceTokenizer;

public class DlTeacherPlace extends Place {
    private String token;

    public DlTeacherPlace(String token) {
        this.token = token;
    }

    public String getToken() {
        return token;
    }

    public static class Tokenizer implements PlaceTokenizer<DlTeacherPlace> {
        @Override
        public DlTeacherPlace getPlace(String token) {
            return new DlTeacherPlace(token);
        }

        @Override
        public String getToken(DlTeacherPlace place) {
            return place.getToken();
        }
    }
}