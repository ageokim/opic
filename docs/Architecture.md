# OPIc 영어 학습 앱 — Architecture

> 이 문서는 앱을 설계하면서 계속 수정해 나가는 살아있는 문서입니다.
> 화면 예상 목업: [docs/mockups.html](mockups.html) (브라우저로 열기)
> **답변 방법론 기준: [docs/OpicNojam-Method.md](OpicNojam-Method.md)** — 채점 루브릭·연습 UX는 오픽노잼 방법론을 따른다 (웹 리서치 교차 검증본)

## 1. 개요

- **목표**: OPIc(영어 말하기 시험) 대비 + 영화 대본 기반 영어 말하기 훈련을 위한 개인용 Android 앱
- **사용자**: 본인 1명 (서버·계정·동기화 없음, 로컬 우선)
- **핵심 가치**: ① 실전과 같은 말하기 연습 ② AI 채점·교정으로 빠른 피드백 루프 ③ 참고서 지식·나만의 스크립트·영화 대본을 한 곳에 축적

### OPIc 시험 요약 (설계 근거)

- 컴퓨터 기반 영어 말하기 시험, 약 40분, 아바타 "Ava"가 12~15문항 출제
- Background Survey에서 고른 주제(집, 직장/학교, 여가, 취미, 운동, 여행)로 문제가 구성됨
- 문제 유형: 자기소개(1번 고정), 묘사, 습관/루틴, 과거 경험, 비교, 롤플레이(정보 요청/상황 해결/관련 경험), 돌발주제
- 등급: NL~NH, IL, IM1~3, IH, AL — 학습자 대부분 IM2~IH/AL 목표
- 정석 공부법: 주제별 스크립트 만들기 + 핵심 표현 암기 + 콤보 세트(묘사→경험→비교) 연습

## 2. 기능 구성

[핵심] = 필수, [추천] = 추가 제안 (승인되면 로드맵에 포함)

### A. 표현 학습 (feature/expression)
- [핵심] 주요 표현 브라우징: 주제별/유형별 필터 + 검색, 예문·뉘앙스 해설
- [핵심] 표현 추가/수정 (참고서에서 뽑은 표현 직접 입력)
- [추천] **SRS 플래시카드 복습** (간이 SM-2): 오늘 복습할 표현 자동 선별, "알았다/몰랐다" 2버튼
- [추천] Claude로 예문 3개 생성 (내 서베이 주제 맥락으로)

### B. 실전 문제 연습 (feature/practice)
- [핵심] 문제 선택: 전체 랜덤 / 유형별(오픽노잼 분류: 묘사·습관·경험·비교·RP11/12/13·IHU돌발) / 주제별
- [핵심] **말하기 연습**: 문제 표시 → 녹음 + 실시간 전사(STT) → 전사본 확인·수정 → AI 채점(오픽노잼 루브릭)
- [핵심] **문장 만들기 연습**: 타이핑으로 답변 작성 → AI 채점 (말하기와 동일 파이프라인, 입력만 다름)
- [핵심] **MP 스피드 드릴**: 자주 나오는 질문 10개 연속 → MP 한 문장만 말하고 즉시 다음 (오픽노잼 공식 훈련법)
- [추천] **콤보 세트 연습**: 한 주제로 묘사→경험→비교 3연속 (실제 출제 패턴)
- [추천] 오프닝 다양화 트래킹: 최근 답변들의 첫 문장이 반복되면 "스크립트 냄새" 경고

### C. 모의고사 (feature/mocktest) — [추천이지만 핵심에 준함]
- 12~15문항 풀세트, 문항별 준비/답변 타이머, Q1 자기소개 고정, 서베이 주제 기반 자동 구성
- 종료 후 세션 리포트: 문항별 전사+채점, 종합 예상 등급

### D. 나만의 스크립트 → **아이디어·표현 뱅크** (feature/scripts)
오픽노잼은 문장 통암기에 반대하므로, "외울 완성문"이 아니라 **재구성 재료**를 관리하는 기능으로 설계한다.
- [핵심] 주제×유형별로 **MP 한 문장 + 키워드 + 핵심 표현**을 저장 (완성 예시문은 참고용으로 접어둠)
- [핵심] **Claude 아웃라인 생성**: 내 아이디어 입력 → MP + 키워드 + 쓸 만한 표현 + 참고 예시문 생성 (스트리밍 표시)
- [핵심] **키워드 리텔링 모드**: 키워드 힌트만 보고 매번 다르게 말해보기 → 원문 대조 (통암기가 아닌 재구성 훈련 — 노잼 철학 부합)

### E. 지식 노트 (feature/knowledge)
- [핵심] 참고서에서 뽑은 팁/전략/템플릿을 마크다운 노트로 저장
- [핵심] 태그·출처(책 이름)·검색, 시드 노트(앱 내장) + 사용자 노트 공존

### F. 기록·통계 (feature/history)
- [추천] 연습 아카이브: 녹음 재생, 전사본, 채점 결과 다시 보기
- [추천] 통계: 일별 연습량, 유형별 점수 추이, 예상 등급 변화 (Compose Canvas로 직접 그림 — 차트 라이브러리 불필요)

### G. 영화 대본 학습 (feature/movie)
- [핵심] **영화 대본 팩**: 대본 사진 → Claude Code가 구조화(장면/화자/라인) → 앱에 영화가 추가됨 (§8 인제스트 파이프라인)
- [핵심] **대본 뷰어**: 장면 목록 → 라인 뷰 (화자 배지, 영/한 토글, 라인 길게 눌러 표현 은행에 추가 → SRS 연동)
- [핵심] **역할 연습(Role Play)**: 배역 선택(예: ELSA) → 상대 배역 라인은 TTS 재생+텍스트 표시 → 내 차례에 자동 멈춤 → 말하기(녹음+STT) → 원문과 단어 일치율 diff 표시 → 다음 라인
- [핵심] **쉐도잉 모드**: 라인 단위 TTS 듣기 → 따라 말하기 → 일치율 확인 → 반복 (속도 0.7~1.2x, 같은 라인 N회 반복)
- [추천] **듣기 모드**: 장면 전체 TTS 연속 재생 (화자별 피치 다르게 — 오디오북처럼)
- [추천] 장면 단위 AI 피드백: "이 장면의 내 대사 전체를 채점해줘" (라인별 일치율은 로컬 계산이라 무료·즉시, AI는 선택)

### 범위 제외 (솔로 개발 과잉 방지)
계정/동기화, 백엔드 서버, 음소 단위 발음 평가, TTS 아바타, 홈 위젯, CI, 멀티모듈, 영화 원본 오디오/영상 재생(저작권·수급 문제 — TTS로 대체), 백그라운드 재생.

## 3. 화면 맵

단일 Activity + Navigation Compose (kotlinx-serialization 기반 type-safe 라우트). 하단 탭 5개 + 상세 화면 스택.
**대본 탭**은 상단 세그먼트로 "내 스크립트 / 영화 대본"을 전환.

```
BottomBar: 홈 | 연습 | 대본 | 노트 | 더보기

home                     대시보드: 오늘의 SRS 복습 n개, 최근 연습, 바로가기(모의고사/랜덤 1문제)
expressions              표현 목록 (필터/검색)
 ├ expression/{id}       표현 상세 (예문, AI 예문 생성)
 └ srsReview             SRS 플래시카드 세션
practiceHub              연습 허브 (유형/주제/콤보 선택, 말하기 vs 작문 선택)
 ├ practiceSession       문제 표시 → 녹음/전사 or 타이핑
 ├ practiceResult/{id}   전사 확인·수정 → 채점 요청 → 피드백 표시
 └ mpDrill               MP 스피드 드릴 — 질문 10연속, MP 한 문장만 녹음
mockTestSetup            문항 수/타이머 설정
 ├ mockTestSession/{id}  Ava식 순차 진행 + 타이머
 └ mockTestResult/{id}   종합 리포트
scripts                  대본 탭 — 세그먼트: 내 스크립트 | 영화 대본
 ├ scriptEdit/{id?}      (아이디어 뱅크) MP·키워드·표현 작성 + "Claude 아웃라인 생성" (스트리밍)
 ├ scriptRetell/{id}     (아이디어 뱅크) 키워드 리텔링 모드 — 힌트만 보고 매번 다르게 말하기
 ├ movieDetail/{id}      (영화) 장면 목록 + 등장인물 + 모드 선택 + 진행률
 ├ movieScript/{sceneId} (영화) 대본 뷰어 (읽기, 영/한 토글)
 ├ movieRolePlay/{sceneId}   (영화) 역할 연습 — 배역 선택 후 진행
 └ movieShadowing/{sceneId}  (영화) 쉐도잉 — 라인 반복
knowledge                노트 목록 (태그/검색)
 ├ noteDetail/{id}       마크다운 렌더 보기
 └ noteEdit/{id?}        편집
history                  연습 기록 목록
 └ attemptDetail/{id}    녹음 재생 + 채점 결과
stats                    통계
settings                 API 키 입력/검증, 모델 선택, 서베이 주제 선택, 데이터 내보내기
```

## 4. 아키텍처 패턴

- **MVVM + 단방향 데이터 흐름(UDF)**: Composable → ViewModel(`StateFlow<UiState>` + 이벤트 함수) → Repository → Room / LlmClient / AudioRecorder
- **DI: 수동 DI (AppContainer)** — Hilt 미채택
  - 근거: 단일 모듈 + Repository 5~7개 규모라 Hilt의 이점(스코프 관리, 대규모 그래프)이 발휘되지 않음. KSP 플러그인·버전 매트릭스(AGP/Kotlin/KSP/Hilt) 관리 부담만 추가됨 (VS Code 단독 개발 환경에서 빌드 문제 디버깅 비용 큼)
  - `OpicApplication`이 `AppContainer`(lazy로 db, repository, llmClient 보유) 소유, ViewModel은 `viewModelFactory {}`로 주입
  - 규모가 커지면 Hilt 도입은 기계적 치환으로 가능 (업그레이드 용이성 유지)

### 패키지 구조 (package-by-feature)

```
com.kimminchul.opic/
├── OpicApplication.kt          # AppContainer 보유
├── MainActivity.kt
├── navigation/                 # NavHost, Route 정의(serializable), BottomBar
├── core/
│   ├── data/
│   │   ├── db/                 # OpicDatabase, DAO, Converters
│   │   ├── entity/             # Room 엔티티
│   │   ├── seed/               # SeedImporter, 시드 JSON 모델, 머지 로직
│   │   └── settings/           # SettingsRepository(DataStore), KeystoreCrypto
│   ├── ai/                     # LlmClient 인터페이스, ClaudeClient, 프롬프트, DTO
│   ├── audio/                  # AnswerRecorder, SttEngine, AudioPlayer, TtsEngine
│   ├── designsystem/           # 공용 컴포넌트(GradeBadge, TimerBar...), theme
│   └── common/                 # Result 래퍼, enum(QuestionType, Topic, Grade), TextSimilarity
└── feature/
    ├── home/                   # 각 feature = XxxScreen.kt + XxxViewModel.kt
    ├── expression/
    ├── practice/
    ├── mocktest/
    ├── scripts/                # 내 스크립트
    ├── movie/                  # 영화 대본 (뷰어/역할 연습/쉐도잉/듣기)
    ├── knowledge/
    ├── history/                # 기록 + 통계
    └── settings/
```

규칙: feature 간 직접 참조 금지 (core 경유) — 기능 추가가 다른 feature를 건드리지 않게.

## 5. 데이터 모델

### 5.1 Room 엔티티 (9개)

공통 필드 규약: `source: ContentSource(SEED|USER)`, `seedId: String?`(시드 매칭 키), `isEdited: Boolean`(사용자가 시드 행을 수정했는지), `createdAt/updatedAt: Long`.

| 엔티티 | 핵심 필드 | 비고 |
|---|---|---|
| `Question` | type(자기소개/묘사/습관/경험/비교/롤플레이×3/돌발), topic, text(영어), textKo, difficulty(1~5), comboGroup | comboGroup 동일 = 콤보 세트 |
| `Expression` | english, korean, topic, note, exampleSentences(JSON), **SRS 상태**(srsDueAt, srsIntervalDays, srsEase, srsRepetition, srsLapses) | SRS를 내장 — 별도 테이블은 과잉. 영화 라인에서 추가 시 topic=영화 제목 |
| `KnowledgeNote` | title, bodyMarkdown, tags(JSON), sourceBook | 참고서 지식 공간 |
| `UserScript` | topic, questionType, title, **mp(한 문장), keywords(JSON), expressions(JSON)**, bodyExample(참고용 완성 예시), generatedByAi, version | 오픽노잼 반영: 통암기용 본문이 아니라 MP·키워드·표현이 1급 필드. 수정 시 version+1 |
| `PracticeAttempt` | questionId?, questionTextSnapshot, mode(SPEAKING/WRITING/**MOVIE_ROLEPLAY/MOVIE_SHADOWING**), mockTestSessionId?, scriptLineId?, audioPath, durationMs, transcript, answerText, **aiFeedbackJson(원본 보관)**, estimatedGrade, overallScore, similarity?, modelUsed | 문제 삭제돼도 기록 유지 (스냅샷). 영화 모드는 similarity(일치율) 기록 |
| `MockTestSession` | startedAt, completedAt, questionCount, configJson, overallGrade, summaryJson | |
| `MovieScript` | title("Frozen"), titleKo("겨울왕국"), characters(JSON 배열), note | 영화 1편 = 대본 팩 1개 |
| `MovieScene` | movieId(FK), orderIdx, title, location? | 장면/챕터 단위 |
| `ScriptLine` | sceneId(FK), orderIdx, character("ELSA"), textEn, textKo?, note? | 대사 1줄. 역할 연습·쉐도잉의 기본 단위 |

- DAO: QuestionDao, ExpressionDao, KnowledgeNoteDao, UserScriptDao, AttemptDao, MovieDao
- `exportSchema = true` — 스키마 JSON을 `app/schemas/`에 커밋, `@AutoMigration` 기반 마이그레이션

### 5.2 설정 저장

- 일반 설정(모델 선택, 서베이 주제, 목표 등급, appliedSeedVersion, 타이머, TTS 속도): **Preferences DataStore**
- **API 키**: `EncryptedSharedPreferences`는 공식 deprecated(alpha 고정)라 미채택. **Android Keystore에 AES/GCM 키 생성 → API 키를 암호화해 DataStore에 저장**하는 `KeystoreCrypto` 헬퍼(~40줄)로 처리
  - 근거: 유지보수되는 API만 사용, 저장소를 DataStore 하나로 통일, 기기 밖 유출 시 복호화 불가

### 5.3 시드 콘텐츠 JSON + 머지 규칙 (업그레이드 핵심)

`app/src/main/assets/seed/seed.json` (문제/표현/노트) + `app/src/main/assets/seed/movies/*.json` (영화별 1파일):

```json
// seed/seed.json
{
  "seedVersion": 1,
  "questions":  [{ "seedId": "q.desc.home.001", "type": "DESCRIPTION", "topic": "집",
                   "text": "I would like to know where you live...", "textKo": "...",
                   "difficulty": 3, "comboGroup": "home-1" }],
  "expressions":[{ "seedId": "e.home.001", "english": "cozy and well-lit",
                   "korean": "아늑하고 채광이 좋은", "topic": "집", "examples": ["..."] }],
  "knowledgeNotes": [{ "seedId": "n.strategy.001", "title": "묘사 답변 템플릿",
                       "bodyMarkdown": "...", "tags": ["전략","묘사"], "sourceBook": "..." }]
}

// seed/movies/frozen.json — Claude Code 인제스트 산출물 (§8)
{
  "seedId": "m.frozen",
  "title": "Frozen", "titleKo": "겨울왕국",
  "characters": ["ELSA", "ANNA", "OLAF", "KRISTOFF"],
  "scenes": [
    { "seedId": "m.frozen.s01", "order": 1, "title": "Do You Want to Build a Snowman?",
      "lines": [
        { "seedId": "m.frozen.s01.l001", "order": 1, "character": "ANNA",
          "textEn": "Elsa? Do you want to build a snowman?", "textKo": "엘사? 우리 눈사람 만들래?" }
      ] }
  ]
}
```

`SeedImporter` 동작 (앱 시작 시, DataStore의 `appliedSeedVersion`과 비교, 단일 트랜잭션):

1. `seedVersion <= appliedSeedVersion` → 스킵
2. 각 항목을 `seedId`로 조회 (영화는 movie/scene/line 3계층 모두 seedId 보유):
   - 없음 → INSERT (`source=SEED, isEdited=false`)
   - 있음 + `isEdited=false` → 시드 신버전으로 UPDATE (콘텐츠 개선 반영)
   - 있음 + `isEdited=true` → **건드리지 않음** (사용자 수정 보존)
   - `source=USER` 행은 머지 대상 아님 — 절대 안전
3. 시드에서 사라진 seedId → 삭제하지 않음 (학습 기록 연결 보호)
4. 완료 후 `appliedSeedVersion` 갱신

## 6. AI 연동 (core/ai)

### 6.1 LlmClient 추상화

```kotlin
interface LlmClient {
    suspend fun gradeAnswer(req: GradeRequest): GradeResult          // 구조화 출력
    fun generateScript(req: ScriptRequest): Flow<ScriptChunk>        // 스트리밍
    suspend fun generateExamples(english: String, korean: String, topic: String?): List<String>
    suspend fun verifyApiKey(): Result<Unit>                         // 설정 화면 키 검증
}
```

`ClaudeClient : LlmClient`가 유일 구현. 모델 ID·API 키는 SettingsRepository에서 읽음. 모든 호출은 `Dispatchers.IO`, Repository가 감싸 ViewModel에는 도메인 타입만 노출.
영화 장면 단위 피드백은 `gradeAnswer`를 재사용 (요청 타입에 `MOVIE_SCENE` 컨텍스트 추가 — 원문 대사와 내 발화를 함께 전달해 자연스러움/발화 정확도 피드백).

### 6.2 Anthropic Java SDK

- 의존성: `com.anthropic:anthropic-java:2.34.0` (Kotlin은 Java SDK 사용)
- 클라이언트: `AnthropicOkHttpClient.builder().apiKey(key).build()` — OkHttp 기반, Android 동작. minSdk 26이라 desugaring 불필요
- **기본 모델: `claude-opus-4-8`** (설정에서 변경 가능). 요금(1M 토큰 입력/출력): opus-4-8 $5/$25, sonnet-4-6 $3/$15, haiku-4-5 $1/$5
- **채점**: 클래스 기반 구조화 출력 — `.outputConfig(GradeResultDto::class.java)` (스키마 자동 생성 + 타입드 파싱)
- **스크립트 생성**: `client.messages().createStreaming(params)` → `Flow<ScriptChunk>`로 감싸 타자기 효과 표시
- **프롬프트 캐싱**: 루브릭 system 프롬프트에 `cache_control` 1개. 주의 — opus-4-8 최소 캐시 프리픽스 **4096 토큰**, 미달 시 조용히 미적용 (루브릭+등급 기술+few-shot을 합쳐 4K 이상으로 작성하거나 캐싱 포기)
- **주의**: opus-4-8은 `temperature`/`top_p` 전달 시 400 — 샘플링 파라미터를 넣지 않음. thinking은 채점에 불필요하므로 기본 생략
- **에러 처리** (타입드 예외): `UnauthorizedException` → 설정 유도, `RateLimitException`/5xx → SDK 자동 재시도 후 안내, `AnthropicIoException`(오프라인) → **채점 없이 기록 저장 후 기록 화면에서 "다시 채점" 버튼**
- **오프라인 우선 원칙**: 녹음·전사·기록 저장·영화 연습(일치율 포함)은 네트워크 없이 완결. AI 채점은 지연 가능한 부가 단계

### 6.3 채점 결과 스키마 (GradeResultDto) — 오픽노잼 루브릭 기반

채점 기준의 원천은 [OpicNojam-Method.md](OpicNojam-Method.md) §8.1. 5축 점수에 **노잼 체크리스트**를 더한다.

```json
{
  "estimatedGrade": "IL|IM1|IM2|IM3|IH|AL",
  "scores": { "taskCompletion": 1-5, "fluency": 1-5, "grammar": 1-5,
              "vocabulary": 1-5, "coherence": 1-5 },
  "nojamChecks": {
    "mpPresent": true,            // 첫 1~2문장에 MP가 있는가
    "mpTypeFit": true,            // 유형별 MP 규칙 (습관=행동 MP, 경험=클라이맥스 선행, 시간비교=현재 집중)
    "oneTopicFocus": true,        // 원픽 — 한 소재 집중 (다 답하려 하면 감점)
    "hasConclusion": false,       // 결론 마커 마무리 ("That's all" 단독 금지)
    "scriptSmell": false,         // 암기 티 (오프닝 반복·부자연스러운 완벽문 연속)
    "fillerThenSilence": false,   // 필러 뒤 침묵 — 감점
    "andChaining": false,         // 묘사·감정 단어 and 나열
    "selfCorrectionSeen": true,   // 자기수정 발화 — 감점 금지, 가점
    "directQuestionToAva": false, // 채점관 역질문 — 감점
    "emotionPresent": true        // 감정 표현 포함 (묘사·경험·RP)
  },
  "strengths": ["..."],
  "corrections": [{ "original": "...", "corrected": "...", "explanationKo": "..." }],
  "improvedAnswer": "MP → 감정 기반 전개 → 결론 구조로 재작성한 답변 (짧고 깔끔하게)",
  "tipsKo": ["다음에 시도할 것 1~3개 — 노잼 체크 실패 항목 우선"]
}
```

시스템 프롬프트(캐시 대상) 구성: OPIc/ACTFL 등급 기준 + **오픽노잼 방법론 요약**(MP 구조, 유형별 MP 규칙, 필러 용법, 원픽, 답변 길이 교리 — Method 문서 §2~§4 압축) + 유형별 채점 관점 + 출력 언어 규칙(설명은 한국어, 교정문은 영어) + few-shot 1~2개. **주의**: 답변 길이를 가점 요소로 삼지 말 것(짧고 깔끔 우선), 자기수정을 감점하지 말 것. 방법론 요약을 포함하면 4096토큰 캐시 최소치 충족이 자연스러움.

### 6.4 비용 추정

채점 1회 ≈ 입력 ~1.5K + 출력 ~1K 토큰 → opus-4-8 약 $0.03, sonnet 약 $0.02, haiku 약 $0.007.
하루 10문제 채점 + 스크립트 2개 생성 ≈ opus 기준 월 $10~15. 토큰 사용량은 `response.usage()`로 attempt에 기록, 설정에 모델별 비용 안내 표시.
영화 라인 연습은 로컬 일치율만 쓰므로 **비용 0** — AI는 장면 단위 피드백 요청 시에만 호출.

## 7. 오디오 파이프라인 (core/audio)

- **녹음**: MediaRecorder — MPEG_4/AAC(m4a, 모노 64kbps). 저장: `filesDir/recordings/{id}.m4a` (내부 저장소 — 권한 불필요, 앱 삭제 시 함께 삭제)
- **STT**: SpeechRecognizer — **`EXTRA_LANGUAGE = "en-US"` 필수** (미지정 시 기기 로케일 ko-KR로 인식되는 함정), `EXTRA_PARTIAL_RESULTS=true`로 실시간 자막, 침묵 조기 종료 대비 침묵 허용 시간 연장 + onResults 후 자동 재listen으로 세그먼트 이어붙이기
- **TTS (`TtsEngine`)**: Android `TextToSpeech` (Locale.US) — 영화 대본의 상대 배역 재생·쉐도잉·듣기 모드용. 화자별 `setPitch` 차등(예: 배역 목록 순서로 0.8/1.0/1.2 배정), `setSpeechRate` 0.7~1.2x, `UtteranceProgressListener`로 라인 완료 → 다음 라인/내 차례 전환. 프레임워크 API라 의존성 추가 없음. 품질은 기기 TTS 엔진(Google TTS) 의존 — 목소리 어색함은 한계로 명시
- **일치율 계산 (`TextSimilarity`, core/common)**: 정규화(소문자·문장부호 제거) 후 단어 단위 매칭률 + 라인 diff 하이라이트. 로컬 계산 — 무료·즉시·오프라인
- **권한**: RECORD_AUDIO 런타임 요청 (INTERNET은 일반 권한)
- **⚠ 알려진 리스크**: MediaRecorder와 SpeechRecognizer가 **마이크를 동시 점유하지 못하는 기기가 있음**. P2 첫 작업으로 실기기+에뮬레이터 스파이크 테스트. 폴백 3모드 (설정에서 선택):
  1. 동시 모드 (가능한 기기): 녹음 + 실시간 전사
  2. 전사 우선 (기본 폴백): STT만 실행, 녹음 없음 → 채점·일치율은 가능
  3. 녹음 우선: 녹음만, 전사는 직접 타이핑 (또는 셀프 리뷰)
- **재생**: MediaPlayer (의존성 추가 없음), seek bar + 배속(1.0/1.5x)
- **정리 정책**: 기록 삭제 시 파일 동반 삭제. 보관 기간 설정(무제한/90일/30일) + 사용량 표시. 고아 파일은 앱 시작 시 청소

## 8. 영화 대본 학습 (feature/movie)

### 8.1 인제스트 파이프라인 — "사진 넣고 추가해달라고 하면 영화가 생긴다"

콘텐츠 제작은 앱 밖에서 **Claude Code가 수행**한다. 앱에는 OCR·사진 처리 코드가 없다 (단순함 유지).

```
1. 사용자: 대본(책) 사진을 폴더에 저장
     content/movie-scripts/겨울왕국/  p001.jpg, p002.jpg, ...
2. 사용자 → Claude Code: "겨울왕국 대본 추가해줘"
3. Claude Code:
   - 사진을 읽어(비전) 장면/화자/라인 구조로 전사
   - textKo(한국어 해석)가 사진에 없으면 함께 생성
   - assets/seed/movies/frozen.json 생성 + seedVersion 증가
   - 빌드 → 설치
4. 앱: SeedImporter가 머지 → "대본 > 영화 대본" 탭에 겨울왕국 등장
```

- 사진 원본은 git에 커밋하지 않음 (`content/`는 .gitignore — 용량·저작권). **결과 JSON만 커밋** — JSON이 곧 콘텐츠 원본이 됨
- 전사 검수: 인제스트 직후 Claude Code가 "장면 수/라인 수/등장인물 요약"을 보고하고, 사용자는 앱 대본 뷰어에서 오탈자를 직접 수정 가능 (`isEdited=true`가 되어 이후 시드 갱신에도 보존)
- 저작권: 개인 학습용 사적 이용. 앱·대본 콘텐츠를 외부 배포하지 않음 (문서에 명시적 제약으로 기록)

### 8.2 학습 모드 3종

| 모드 | 흐름 | 판정 |
|---|---|---|
| **역할 연습** | 배역 선택 → 상대 라인 TTS+텍스트 → 내 차례 자동 멈춤 → 말하기(녹음+STT) → diff 표시 → 다음 라인 | 로컬 일치율(%) + 단어별 하이라이트 |
| **쉐도잉** | 라인 1개 TTS 듣기 → 따라 말하기 → 일치율 → 같은 라인 반복 or 다음 | 로컬 일치율. 속도 0.7~1.2x |
| **듣기** | 장면 전체 TTS 연속 재생 (화자별 피치 차등) | 판정 없음 — 통근길 청취용 |

- 옵션: 내 라인 힌트 수준(전체 표시/키워드만/완전 가림), 영·한 자막 토글, TTS 끄고 텍스트만(도서관 모드)
- 진행률: 영화별 "연습한 라인 수 / 전체 라인 수" — PracticeAttempt(mode=MOVIE_*)에서 집계
- 표현 수집: 대본 뷰어·연습 중 라인 길게 누르면 Expression으로 저장(topic=영화 제목) → SRS 복습 큐에 합류
- OPIc과의 연결: 영화에서 수집한 표현이 SRS·통계에 통합됨 — 별도 사일로가 아니라 같은 학습 루프의 입력원

## 9. 업그레이드 용이성

| 장치 | 내용 |
|---|---|
| 시드 버저닝 | §5.3 — 앱 업데이트로 콘텐츠(영화 포함)만 추가해도 사용자 데이터 무손실 |
| 인제스트 분리 | 콘텐츠 제작(OCR·번역)은 Claude Code가 앱 밖에서 — 앱 코드는 단순 유지 |
| LlmClient 추상화 | 모델 교체 = 설정값, 프로바이더 교체 = 구현체 1개 추가 |
| Room 마이그레이션 | `exportSchema=true` + 스키마 커밋, 컬럼 추가는 `@AutoMigration`, `fallbackToDestructiveMigration` 금지 |
| aiFeedbackJson 원본 보관 | 채점 스키마가 진화해도 과거 기록은 원본 JSON 표시로 폴백 |
| 버전 카탈로그 | libs.versions.toml 단일 관리 (적용됨) |
| package-by-feature | 기능 추가(예: movie)가 기존 feature를 건드리지 않음 |
| 문서 프로세스 | 이 문서 + §11 ADR 표에 결정 누적 |
| 비도입 결정 | CI/멀티모듈/Hilt 당분간 미도입 (ADR에 명시) |

## 10. 구현 로드맵 (각 Phase 단독 출시 가능)

### P0 — 완료
스캐폴드, 테마, 빌드 환경 (2026-07-24).

### P1 — 데이터 기반 + 콘텐츠 열람
- 의존성 추가 (구현 반영): room 2.7.2, **ksp 2.1.10-1.0.31** (Kotlin 2.1.10 대응), navigationCompose 2.8.9, datastore 1.1.7, kotlinxSerializationJson 1.8.0, coroutines 1.10.2, lifecycleViewmodelCompose 2.8.7, material-icons-extended(BOM)
- 범위: 엔티티/DAO/DB (영화 3개 엔티티 포함), SeedImporter + 초기 시드(문제 30·표현 50·**오픽노잼 전략 노트 ~10** — Method 문서 §2~§7을 노트 단위로 분할), Navigation 골격 + 하단 탭, 표현/연습허브(목록)/노트/설정(서베이 주제) 화면, AppContainer
- 완료 기준: 시드가 목록에 보이고 추가/수정 가능, seedVersion 올려 재실행해도 사용자 수정 보존

### P2 — 말하기 연습 (녹음+STT)
- 범위: 권한 플로우, AnswerRecorder/SttEngine/AudioPlayer, practiceSession/practiceResult, **MP 스피드 드릴**(질문 10연속·MP만 녹음 — AI 불필요), PracticeAttempt 저장, 기록 목록+재생. **첫 작업: 마이크 동시 점유 스파이크**
- 완료 기준: 문제 뽑아 말하면 전사본+녹음이 기록에 남고 재생됨, MP 드릴 완주 가능 (AI 없이도 유용)

### P3 — Claude 연동 (채점+생성)
- 의존성 추가: anthropic-java 2.34.0
- 범위: KeystoreCrypto + API 키 입력/검증/모델 선택, LlmClient/ClaudeClient, **오픽노잼 루브릭 프롬프트(§6.3)**, 채점 표시(노잼 체크리스트 UI 포함), WRITING 모드, 아이디어 뱅크 아웃라인 스트리밍 생성, 표현 예문 생성, 오프라인/에러 처리
- 완료 기준: 전사본 → 구조화된 채점(등급/노잼 체크/교정/개선 답변) 표시, 아웃라인 스트리밍 생성

### P4 — 영화 대본 학습
- 범위: TtsEngine, TextSimilarity, 영화 목록/상세/대본 뷰어, 역할 연습·쉐도잉·듣기 모드, 첫 영화 인제스트(겨울왕국 — §8.1 파이프라인 실행), 라인→표현 수집
- P2의 녹음/STT 파이프라인과 P1의 시드 머지를 재사용하므로 P3와 순서 교체 가능 (AI 없이 완결되는 기능)
- 완료 기준: 사진 → JSON 인제스트로 영화가 앱에 나타나고, 배역 골라 역할 연습·쉐도잉이 되고 일치율이 보임

### P5 — 모의고사
- 범위: 문항 세트 구성 로직(서베이 주제 + Q1 고정 + 콤보 + 돌발 비율), 타이머, 순차 진행 UI, 종료 후 문항별 순차 채점 리포트
- 완료 기준: 12문항 완주 → 종합 리포트

### P6 — SRS + 통계
- 범위: SM-2 lite 스케줄러, 플래시카드 UI, 홈 대시보드 복습 큐, 통계 화면(Canvas 차트), 스크립트 암기 모드
- 완료 기준: 매일 복습 큐 갱신, 등급 추이 그래프

### P7 — 지식 노트 완성 + 폴리시
- 범위: 마크다운 렌더링, 태그 검색, 데이터 백업(JSON 내보내기/가져오기, SAF), 녹음 보관 정책 UI, 앱 아이콘
- 완료 기준: 참고서 내용 축적·검색, 전체 데이터 내보내기

## 11. 결정 기록 (ADR)

| 날짜 | 결정 | 이유 |
|---|---|---|
| 2026-07-24 | Kotlin + Jetpack Compose 단일 모듈로 시작 | 학습용 개인 앱, 초기엔 단순하게 |
| 2026-07-24 | AI = Claude API (Anthropic Java SDK), LlmClient로 추상화 | 고품질 채점·생성, 모델/프로바이더 교체 가능 |
| 2026-07-24 | 말하기 = 녹음 + SpeechRecognizer STT + AI 피드백 | OPIc은 말하기 시험 — 핵심 기능 |
| 2026-07-24 | 콘텐츠 = 시드 JSON + Room + 앱 내 편집, seedId 머지 | 업그레이드 시 사용자 수정 보존 |
| 2026-07-24 | DI = 수동 AppContainer (Hilt 미도입) | 규모 대비 과잉, 빌드 복잡도 회피 |
| 2026-07-24 | API 키 = Keystore AES/GCM + DataStore | EncryptedSharedPreferences deprecated |
| 2026-07-24 | CI/멀티모듈 당분간 미도입 | 솔로 개발, 필요 시 재검토 |
| 2026-07-24 | 영화 대본 추가 — 인제스트는 Claude Code(사진→JSON), 앱은 OCR 없음 | 앱 단순 유지, 콘텐츠 제작은 개발 루프에서 |
| 2026-07-24 | 영화 재생 = Android TTS (원본 오디오 미사용), 라인 판정 = 로컬 일치율 | 저작권·수급 회피, 오프라인·무료 판정 |
| 2026-07-25 | **답변 방법론·채점 루브릭 = 오픽노잼 기준** (OpicNojam-Method.md, 웹 리서치 교차 검증) | 사용자 학습 기준 채널. MP 구조·원픽·필러 규칙을 채점 체크리스트화 |
| 2026-07-25 | 스크립트 기능을 "아이디어·표현 뱅크 + 키워드 리텔링"으로 재정의 | 오픽노잼의 통암기 반대 철학 — 완성문 암기가 아닌 재구성 훈련 |
| 2026-07-25 | MP 스피드 드릴을 핵심 연습 모드로 추가 (P2) | 오픽노잼 공식 훈련법, AI 없이 완결되어 P2에 배치 |

## 12. 사용자 확인 질문 (답하면 설계에 반영)

1. ~~스크립트 생성 입력 방식~~ → **방법론으로 해소**: 입력은 아이디어(한국어든 영어든), 출력은 MP+키워드+표현 아웃라인 (완성문 통암기 지양 — §2.D). 이견 있으면 말씀 주세요.
2. **시드 콘텐츠 제작**: 초기 문제/표현을 (a) 참고서에서 직접 입력 (b) Claude로 생성 후 검수 (c) 혼합 — 어느 방식? (전략 노트는 오픽노잼 리서치 문서에서 자동 생성됨)
3. **목표 등급**: IM2 / IH / AL 중 목표는? → 채점 루브릭 눈높이, 개선 답변 수준, 모의고사 난이도에 반영
4. **연습 기본 모드**: 말하기(녹음+전사) 중심 vs 문장 만들기(타이핑) 병행 비중은?
5. **모의고사 형태**: 12~15문항 풀세트만? 아니면 3문항 미니 콤보 세트도 자주 쓸 것 같은지?
6. **영화 대본 우선순위**: 현재 P4(Claude 연동 직후)에 배치했는데, AI 없이도 완결되는 기능이라 P3보다 앞당길 수도 있음. OPIc 채점과 영화 연습 중 어느 쪽을 먼저 쓰고 싶은지?
