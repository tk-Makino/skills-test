# 出力フォーマット

以下の Markdown 形式で出力すること。

## Coverage Report

### 1. サマリ
- Target: `<ClassName#methodName>`
- Estimated Coverage: `<xx%>`
- Total Points: `<n>`
- Covered Points: `<m>`
- Uncovered Points: `<n-m>`

### 2. 観点別結果
| ID | 観点 | 判定 | 証拠(テスト) | 理由 |
|---|---|---|---|---|
| P1 | ... | covered/not covered | testXxx | ... |

### 3. 未カバー観点
- [P?] 未カバー観点の説明
- 影響度: High/Medium/Low

### 4. 推奨追加テストケース
- `should_<振る舞い>_when_<条件>`
  - 目的: ...
  - 入力: ...
  - 期待結果: ...

### 5. Notes
- 推定ベースであり、実測カバレッジ (JaCoCo 等) とは差異があり得る。
