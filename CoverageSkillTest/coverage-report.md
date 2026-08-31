# カバレッジレポート

## 概要
- 対象: `org.example.coverageskilltest.Calculator`
- 参照テスト: `src/test/kotlin/org/example/coverageskilltest/CalculatorTest.kt`
- 判定方法: テストコードを起動せず、ソースとテストの対応を机上で観点ベース判定

### 総合判定（推定）
- カバー済み観点: 4 / 5
- 推定カバレッジ率: 80%
- 備考: `divide(a, b)` の正常系はカバー済みだが、`b == 0` の異常系が未検証

## 観点一覧
| 観点 | 対象メソッド | 判定 | 根拠 |
|---|---|---:|---|
| 正常系の足し算 | `add(a, b)` | covered | `testAdd()` で `2 + 3 = 5` を検証 |
| 正常系の引き算 | `subtract(a, b)` | covered | `testSubtract()` で `4 - 3 = 1` を検証 |
| 正常系の掛け算 | `multiply(a, b)` | covered | `testMultiply()` で `3 * 4 = 12` を検証 |
| 正常系の割り算 | `divide(a, b)` | covered | `testDivide()` で `5 / 2 = 2.5` を検証 |
| 異常系のゼロ除算 | `divide(a, b)` | not covered | `require(b != 0)` の `b == 0` 分岐が未検証 |

## 未カバー項目
1. `divide(?, 0)` の例外系
   - 期待される挙動: `IllegalArgumentException` が投げられること
   - 理由: `require(b != 0)` により分岐が存在するが、現行テストに `assertThrows` がない

## 改善提案
- `testDivideByZero()` を追加し、`assertThrows<IllegalArgumentException>` で例外メッセージも確認する
- 追加テスト例:
  - `割り算のテスト_異常系_ゼロ除算で例外が返ること`
- 必要に応じて、負数や 0 を含む境界値テストも追加する
  - 例: `divide(0, 3)`, `divide(-6, 2)`, `subtract(0, 0)`

## 参考
- `build.gradle` では `jacoco` が有効化されており、`test` 実行後に `jacocoTestReport` が生成される設定
- 実ファイル出力の観点では、JaCoCo の HTML レポートは通常 `build/reports/jacoco/test/html/` に出力される
- 本レポートは机上判定のため、実測値ではなく推定値

