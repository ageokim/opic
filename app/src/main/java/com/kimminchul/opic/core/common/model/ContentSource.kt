package com.kimminchul.opic.core.common.model

/** 콘텐츠 출처. 시드 머지 규칙(docs/Architecture.md §5.3)에서 USER 행은 절대 덮어쓰지 않는다. */
enum class ContentSource {
    SEED,
    USER,
}
