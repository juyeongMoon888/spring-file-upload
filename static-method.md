왜 호출이 안 되냐?

record 안에서
```
public StartUploadResult from(...)
```
이건 인스턴스 메서드야.
즉, 호출하려면 이미 StartUploadResult 객체가 있어야 해:
```
StartUploadResult r = ...;
r.from(session, maxChunkSize); // 이런 식
```
근데 from은 보통 정적 팩토리로 쓰고 싶잖아?
그래서 static이어야 한다.

또 하나: record는 불변이라 “builder”를 쓰는 것도 가능은 하지만, 보통은 그냥 new StartUploadResult(...)로 더 간단히 만들어.
인스턴스 메서드: 객체가 있어야 호출 가능
```
result.from(...)
```

정적 메서드(static): 객체 없이 클래스에서 바로 호출 가능
```
StartUploadResult.from(...)
```