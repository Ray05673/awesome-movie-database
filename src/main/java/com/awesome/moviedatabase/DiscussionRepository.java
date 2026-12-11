package com.awesome.moviedatabase;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DiscussionRepository extends JpaRepository<Discussion, Integer> {

    // Find main discussions for a movie
    List<Discussion> findByMovieIdAndParentDiscussionIdIsNull(Integer movieId);

    // Find replies to a discussion
    List<Discussion> findByParentDiscussionId(Integer discussionId);

    // Find discussions created by a user
    List<Discussion> findByUserId(Integer userId);
}