package com.connectx.connectx_api.repository;

import com.connectx.connectx_api.dto.ConversationListDTO;
import com.connectx.connectx_api.model.Conversation;
import com.connectx.connectx_api.model.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ConversationRepository extends JpaRepository<Conversation, Long>, JpaSpecificationExecutor<Conversation> {

    @Query(value = """
        SELECT 
            
            c.id AS id,
            
            CASE 
                WHEN c.user1_id = :userId THEN c.user2_id
                ELSE c.user1_id
            END AS contactId,

            CASE 
                WHEN c.user1_id = :userId THEN u2.name
                ELSE u1.name
            END AS contactName,

            COALESCE(SUM(
                CASE 
                    WHEN m.is_read = 0 AND m.sender_id <> :userId THEN 1
                    ELSE 0
                END
                ),0
            ) AS unreadMessages,

            lm.message AS lastMessage,
            lm.date_message AS lastMessageDate

        FROM conversation c

        LEFT JOIN message m 
            ON m.conversation_id = c.id

        LEFT JOIN message lm 
            ON lm.id = (
                SELECT m2.id
                FROM message m2
                WHERE m2.conversation_id = c.id
                ORDER BY m2.date_message DESC
                LIMIT 1
            )

        LEFT JOIN user u1 ON u1.id = c.user1_id
        LEFT JOIN user u2 ON u2.id = c.user2_id

        WHERE c.user1_id = :userId OR c.user2_id = :userId

        GROUP BY 
            c.id, u1.name, u2.name, lm.message, lm.date_message

        ORDER BY lm.date_message DESC
    """, nativeQuery = true)
    List<ConversationListDTO> findConversationsWithUnreadMessages(
            @Param("userId") Long userId
    );

}
