package com.abhishkT.blogrestapi.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(
        name = "posts",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {"title"}
                )
        }

)
public class Post {


    @Id
    @GeneratedValue(
            strategy = GenerationType.IDENTITY
    )

    private Long id;
    @NotEmpty
    @Size(min=2,message = "Post title Should be at 2")
    @Column(name = "title",nullable = false)
    private String title;

    @NotEmpty
    @Size(min=10,message = "Post description Should be at least 10")
    @Column(name = "description",nullable = false)

    private String description;

    @NotEmpty
    @Column(name = "content",nullable = false)
    private String content;
    @OneToMany(
            mappedBy = "post",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private Set<Comment> comments= new HashSet();
}
