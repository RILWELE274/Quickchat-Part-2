package com.mycompany.quickchat;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MessageTest {

    // ================= MESSAGE LENGTH =================

    @Test
    public void testMessageLengthSuccess() {

        Message message = new Message(
                0,
                "+2771869300",
                "Hi Mike, can you join us for dinner tonight"
        );

        assertEquals(
                "Message ready to send.",
                message.validateMessageLength()
        );
    }

    @Test
    public void testMessageLengthFail() {

        String longMessage = "a".repeat(260);

        Message message = new Message(
                0,
                "+2771869300",
                longMessage
        );

        assertTrue(message.validateMessageLength().contains("exceeds"));
    }

    // ================= RECIPIENT =================

    @Test
    public void testRecipientSuccess() {

        Message message = new Message(
                0,
                "+2771869300",
                "Hello"
        );

        assertEquals(
                "Cell phone number successfully captured.",
                message.checkRecipientCell()
        );
    }

    @Test
    public void testRecipientFail() {

        Message message = new Message(
                0,
                "08575975889",
                "Hello"
        );

        assertEquals(
                "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.",
                message.checkRecipientCell()
        );
    }

    // ================= MESSAGE HASH =================

    @Test
    public void testMessageHash() {

        Message message = new Message(
                0,
                "+2771869300",
                "Hi tonight"
        );

        String hash = message.getMessageHash();

        assertTrue(hash.contains("0:0:HI:TONIGHT") || hash.toUpperCase().contains("HITONIGHT"));
    }

    // ================= SEND MESSAGE =================

    @Test
    public void testSendMessage() {

        Message message = new Message(
                0,
                "+2771869300",
                "Hello"
        );

        assertEquals(
                "Message successfully sent.",
                message.sentMessage(1)
        );
    }

    @Test
    public void testDiscardMessage() {

        Message message = new Message(
                0,
                "+2771869300",
                "Hello"
        );

        assertEquals(
                "Press 0 to delete the message.",
                message.sentMessage(2)
        );
    }

    @Test
    public void testStoreMessage() {

        Message message = new Message(
                0,
                "+2771869300",
                "Hello"
        );

        assertEquals(
                "Message successfully stored.",
                message.sentMessage(3)
        );
    }

    // ================= TOTAL MESSAGES =================

    @Test
    public void testTotalMessages() {

        int before = Message.returnTotalMessages();

        Message message = new Message(
                0,
                "+2771869300",
                "Hello"
        );

        message.sentMessage(1);

        assertEquals(before + 1, Message.returnTotalMessages());
    }
}