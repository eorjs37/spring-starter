package hello.hello_spring.service;

import hello.hello_spring.domain.Member;
import hello.hello_spring.repository.MemoryMemberRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MemberService {
  private final MemoryMemberRepository memberRepository;

  public MemberService(MemoryMemberRepository memberRepository) {
    this.memberRepository = memberRepository;
  }

  /**
   *
   * @param member
   * @return
   */
  public Long join(Member member){
    validateDuplicateMember(member);

    memberRepository.save(member);
    return member.getId();
  }

  private void validateDuplicateMember(Member member) {
    memberRepository.findByName(member.getName()).ifPresent(m->{
      throw  new IllegalStateException("이미 존재하는 회원입니다");
    });
  };

  /**
   * 전체인원 조회
   */
  public List<Member> findMembers(){
    return  memberRepository.findAll();
  }

  public Optional<Member> findOne(Long memberId){
    return memberRepository.findById(memberId);
  }
}
