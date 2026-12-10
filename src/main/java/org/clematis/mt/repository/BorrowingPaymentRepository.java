package org.clematis.mt.repository;

import org.clematis.mt.model.BorrowingPayment;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

/**
 * Repository for BorrowingPayment data access.
 */
@RepositoryRestResource(path = "borrowingPayments")
public interface BorrowingPaymentRepository
    extends PagingAndSortingRepository<BorrowingPayment, Integer>, CrudRepository<BorrowingPayment, Integer> {

}
