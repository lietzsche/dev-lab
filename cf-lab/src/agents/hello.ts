import { Agent } from "agents";

/** C1-2: 거의 빈 Agent. 이름과 메모리에만 있는 숫자를 돌려준다. */
export class HelloAgent extends Agent<Env> {
  // 저장하지 않은 일반 필드라서 객체가 메모리에서 내려가면 사라진다.
  private callsInMemory = 0;

  override onRequest(): Response {
    this.callsInMemory += 1;
    return Response.json({
      agent: "HelloAgent",
      name: this.name,
      callsInMemory: this.callsInMemory,
    });
  }
}
