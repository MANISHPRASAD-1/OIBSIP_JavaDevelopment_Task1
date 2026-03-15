
package com.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.library.model.IssueBook;

public interface IssueRepository extends JpaRepository<IssueBook, Long> {

}
