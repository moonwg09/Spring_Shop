package com.shop.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shop.mapper.AdminMapper;
import com.shop.model.AttachImageVO;
import com.shop.model.BookVO;
import com.shop.model.CateVO;
import com.shop.model.Criteria;
import com.shop.model.OrderDTO;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class AdminServiceImpl implements AdminService {
	
	@Autowired
	private AdminMapper adminMapper;
	
	// 상품 등록
	@Override
	public void bookEnroll(BookVO book) {
		
		log.info("(service)bookEnroll......");
		
		adminMapper.bookEnroll(book);
		
		if(book.getImageList() == null || book.getImageList().size() <= 0) {
			return;
		}
		
		book.getImageList().forEach(attach ->{
			attach.setBookId(book.getBookId());
			adminMapper.imageEnroll(attach);
		});
	}
	
	// 카테고리 리스트
	@Override
	public List<CateVO> cateList() {
			
		log.info("(service)cateList......");
			
		return adminMapper.cateList();
	}
	
	// 상품 리스트
	@Override
	public List<BookVO> goodsGetList(Criteria cri){
		log.info("goodsGetTotalList()......");
		return adminMapper.goodsGetList(cri);
	}
	
	// 상품 총 개수
	@Override
	public int goodsGetTotal(Criteria cri) {
		log.info("goodsGetTotal()......");
		return adminMapper.goodsGetTotal(cri);
	}
	
	/* 지정 상품 이미지 정보 얻기 */
	@Override
	public List<AttachImageVO> getAttachInfo(int bookId) {
		
		log.info("getAttachInfo........");
		
		return adminMapper.getAttachInfo(bookId);
	}
	
	// 주문 상품 리스트
	@Override
	public List<OrderDTO> getOrderList(Criteria cri) {
		return adminMapper.getOrderList(cri);
	}
	
	/* 주문 총 갯수 */
	@Override
	public int getOrderTotal(Criteria cri) {
		return adminMapper.getOrderTotal(cri);
	}

}
