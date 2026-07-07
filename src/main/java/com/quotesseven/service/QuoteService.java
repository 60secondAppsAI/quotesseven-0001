package com.quotesseven.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.quotesseven.domain.Quote;
import com.quotesseven.dto.QuoteDTO;
import com.quotesseven.dto.QuoteSearchDTO;
import com.quotesseven.dto.QuotePageDTO;
import com.quotesseven.dto.QuoteConvertCriteriaDTO;
import com.quotesseven.service.GenericService;
import com.quotesseven.dto.common.RequestDTO;
import com.quotesseven.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface QuoteService extends GenericService<Quote, Integer> {

	List<Quote> findAll();

	ResultDTO addQuote(QuoteDTO quoteDTO, RequestDTO requestDTO);

	ResultDTO updateQuote(QuoteDTO quoteDTO, RequestDTO requestDTO);

    Page<Quote> getAllQuotes(Pageable pageable);

    Page<Quote> getAllQuotes(Specification<Quote> spec, Pageable pageable);

	ResponseEntity<QuotePageDTO> getQuotes(QuoteSearchDTO quoteSearchDTO);
	
	List<QuoteDTO> convertQuotesToQuoteDTOs(List<Quote> quotes, QuoteConvertCriteriaDTO convertCriteria);

	QuoteDTO getQuoteDTOById(Integer quoteId);



	
}
