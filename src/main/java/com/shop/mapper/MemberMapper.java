package com.shop.mapper;

import com.shop.model.MemberVO;

public interface MemberMapper {
	
	/* 로그인 */
	public MemberVO memberLogin(MemberVO member);
	
	// 주문자 주소 정보
	public MemberVO getMemberInfo(String memberId);

}
