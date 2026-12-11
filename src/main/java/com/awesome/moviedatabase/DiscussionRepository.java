
package com.awesome.moviedatabase;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DiscussionRepository
        extends JpaRepository<Discussion, Integer> {

    // Find all discussions about a specific movie
    List<Discussion> findByMovie_IdAndParentDiscussionIsNull(int movieId);

    // Find all replies to a discussion
    List<Discussion> findByParentDiscussion_Id(int discussionId);

    // Find all discussions created by a user
    List<Discussion> findByUser_Id(int userId);
}
