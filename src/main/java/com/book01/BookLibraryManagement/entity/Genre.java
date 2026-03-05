package com.book01.BookLibraryManagement.entity;

import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

@Getter
public enum Genre {
    
    FICTION("Fiction"){
        @Override
        public int getDefaultLoanPeriodDays()  {
            return 14;
        }
    },
    SCIENCE_FICTION("Science Fiction"){
        @Override
        public int getDefaultLoanPeriodDays()  {
            return 21;
        }
    },
    NON_FICTION("Non-Fiction"){
        @Override
        public int getDefaultLoanPeriodDays()  {
            return 10;
        }
    },
    FANTASY("Fantasy"){
        @Override
        public int getDefaultLoanPeriodDays()  {
            return 30;
        }
    };


    private final String displayName;
    
    Genre(String displayName) {
        this.displayName = displayName;
    }
    
    /**
     * INSTRUCTION FOR POSTMAN:
     * Please use the 'displayName' value when sending requests.
     * Example: "genre": "Science Fiction" (Correct)
     * NOT: "genre": "SCIENCE_FICTION" (Incorrect)
     */
    @JsonValue
    public String getDisplayName() {
        return displayName;
    }
    
    public abstract int getDefaultLoanPeriodDays();
}
