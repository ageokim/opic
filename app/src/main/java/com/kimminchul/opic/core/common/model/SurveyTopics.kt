package com.kimminchul.opic.core.common.model

/**
 * OPIc Background Survey 주제. 설정 화면에서 사용자가 선택하고, 문제/표현 필터의 기준이 된다.
 * 세부 소재(영화보기, 카페가기 등)는 콘텐츠의 topic 문자열로 자유롭게 쓰되, 큰 분류는 이 목록을 따른다.
 */
object SurveyTopics {
    const val HOME = "집"
    const val WORK_SCHOOL = "직장·학교"
    const val LEISURE = "여가"
    const val HOBBY = "취미"
    const val SPORTS = "운동"
    const val TRAVEL = "여행"

    val ALL: List<String> = listOf(HOME, WORK_SCHOOL, LEISURE, HOBBY, SPORTS, TRAVEL)
}
