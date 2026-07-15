package com.shop.service;

import com.shop.model.MemberVO;

public interface MemberService {

	/* 로그인 */
	public MemberVO memberLogin(MemberVO member) throws Exception;
	
	// 주문자 정보
	public MemberVO getMemberInfo(String memberId);
}
