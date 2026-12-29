// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject } from "../decode.js";
/** Whether this agent has its conversation memory, as the POD reports it. */
export interface AiAgentMemoryResponse {
  /** Whether a conversation database was configured for this agent at all. */
  configured?: boolean | undefined;
  /**
   * Whether it is connected right now. `true` means this agent remembers the
   * conversation it is in.
   */
  connected?: boolean | undefined;
}

/** Converts `AiAgentMemoryResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentMemoryResponseSerializer = {
  parse(json: any, path = "$"): AiAgentMemoryResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["configured", "connected"]),
      configured:
        json["configured"] != null
          ? decodeBoolean(json["configured"], path, "configured")
          : undefined,
      connected:
        json["connected"] != null
          ? decodeBoolean(json["connected"], path, "connected")
          : undefined,
    };
  },

  serialize(value: AiAgentMemoryResponse): any {
    return {
      ...extraProperties(value, ["configured", "connected"]),
      configured: value.configured,
      connected: value.connected,
    };
  },
};
