import { Agent, callable } from "agents";

export type CounterState = { count: number };

/** C1-3: 저장되는 상태(state)와 저장되지 않는 필드를 나란히 센다. */
export class CounterAgent extends Agent<Env, CounterState> {
  // 이 이름의 Agent가 상태를 처음 읽을 때 한 번만 쓰인다.
  override initialState: CounterState = { count: 0 };

  // C1-2와 같은 일반 필드. 객체가 메모리에서 내려가면 사라진다.
  private countInMemory = 0;

  // 밖의 클라이언트가 부를 수 있는 메서드. 인자는 믿지 말고 검사한다.
  @callable()
  increment(by: number) {
    if (!Number.isInteger(by)) throw new Error("by는 정수여야 합니다");
    this.countInMemory += by;
    this.setState({ count: this.state.count + by });
    return this.snapshot();
  }

  // @callable이 없어서 클라이언트는 부를 수 없다.
  reset() {
    this.countInMemory = 0;
    this.setState({ count: 0 });
  }

  // 값을 바꾸지 않고 보여 주기만 한다: curl .../agents/counter-agent/alice
  override onRequest(): Response {
    return Response.json(this.snapshot());
  }

  private snapshot() {
    return {
      name: this.name,
      saved: this.state.count,
      inMemory: this.countInMemory,
    };
  }
}
