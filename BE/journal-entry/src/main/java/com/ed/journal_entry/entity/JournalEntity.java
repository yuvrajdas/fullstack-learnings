package com.ed.journal_entry.entity;
import java.time.LocalDateTime;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;
 

@Document(collection = "journal_entries")
@Data
public class JournalEntity {
    @Id
    ObjectId id;
    String title;
    String content;
    LocalDateTime datetime;
}
