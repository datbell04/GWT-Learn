package com.hello.client.activities.download;

import com.google.gwt.place.shared.Place;
import com.google.gwt.place.shared.PlaceTokenizer;

public class DownloadPlace extends Place {
    private String token;

    public DownloadPlace(String token) {
        this.token = token;
    }

    public String getToken() {
        return token;
    }

    public static class Tokenizer implements PlaceTokenizer<DownloadPlace> {
        @Override
        public DownloadPlace getPlace(String token) {
            return new DownloadPlace(token);
        }

        @Override
        public String getToken(DownloadPlace place) {
            return place.getToken();
        }
    }
}