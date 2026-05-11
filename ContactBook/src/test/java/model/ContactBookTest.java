package model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNull;

public class ContactBookTest {

    private ContactBook contactBook;

    void setupStage2(){
        contactBook = new ContactBook();

    }

    void setupStage3(){
        contactBook = new ContactBook();
        contactBook.add("name1", "email@gmail.com", "10");
    }

    @Test
    void testSearch1(){
        // arrange / init
        setupStage2();


        //act
        String email = "email@gmail.com";
        Contact contactResult = contactBook.search(email);



        //assert
        assertNull(contactResult);
    }

    @Test
    void testSearch2(){
        //arrange
        setupStage3();

        //act
        Contact contactResult = contactBook.search("email");

        //assert
        assertNull(contactResult);
    }

}
