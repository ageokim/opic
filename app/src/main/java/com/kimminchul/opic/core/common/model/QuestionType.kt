package com.kimminchul.opic.core.common.model

/**
 * OPIc 문제 유형. 오픽노잼 분류(묘사·습관·경험·비교 4 CATEGORY + 롤플레이 3종 + 돌발/IHU)에
 * 자기소개를 더한 9종. 자세한 전략은 docs/OpicNojam-Method.md 참고.
 */
enum class QuestionType(val labelKo: String) {
    SELF_INTRO("자기소개"),
    DESCRIPTION("묘사"),
    HABIT("습관"),
    EXPERIENCE("과거 경험"),
    COMPARISON("비교"),
    ROLEPLAY_INFO("롤플레이-정보요청"),
    ROLEPLAY_SITUATION("롤플레이-상황해결"),
    ROLEPLAY_EXPERIENCE("롤플레이-관련경험"),
    UNEXPECTED("돌발"),
}
