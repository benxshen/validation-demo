# Bean Validation (Jakarta) 示例

# 檔案導覽（精華）
- `RegisterRequest`：放上常見的 Bean Validation 註解
- `RegistrationController`：示範 `@Valid @RequestBody` 觸發校驗
- `GlobalExceptionHandler`：將欄位錯誤收斂為 `{ errors: { field: message } }`
- 測試：

    - `RegisterRequestValidatorTest`：用 `Validator` 驗證 DTO（單元測試）
    - `RegistrationControllerTest`：`MockMvc` 送入錯誤/正確 JSON，驗證 HTTP 回應（整合測試）

# 結構
- `RegisterRequest`：含 `@NotBlank`, `@Size`, `@Email`, `@Min`, `@Max`。
- `RegistrationController`：使用 `@Valid @RequestBody`。
- `GlobalExceptionHandler`：將 `MethodArgumentNotValidException` 轉為一致的錯誤格式。
- `RegisterRequestValidatorTest`：直接呼叫 `jakarta.validation.Validator` 進行 DTO 驗證測試。
- `RegistrationControllerTest`：用 `MockMvc` 驗證 REST 端點的 400/201 行為。

# 執行測試
```bash
./mvnw -q test
```

```
# 或直接啟動服務
./mvnw spring-boot:run
# 然後測試端點
curl -i -H "Content-Type: application/json" -d '{ "name":"", "email":"nope", "age":10 }' \
  http://localhost:8080/api/register
```
