// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type McpCallReason, McpCallReasonSerializer } from "./mcpCallReason.js";
import { type McpCallState, McpCallStateSerializer } from "./mcpCallState.js";
import { type McpCaller, McpCallerSerializer } from "./mcpCaller.js";

export interface McpServerCall {
  at: Date;
  callId: string;
  caller: McpCaller;
  durationMs?: number | null | undefined;
  reason?: (McpCallReason | (string & {})) | null | undefined;
  /** Identical refusals this line stands for; 1 otherwise. */
  repeated: number;
  state: McpCallState | (string & {});
  /** As the caller wrote it: on a refused call it may name no tool that exists. */
  tool?: string | null | undefined;
  /** HTTP status of the server's answer. */
  upstreamStatus?: number | null | undefined;
}

/** Converts `McpServerCall` values from (`parse`) and to (`serialize`) their JSON form. */
export const McpServerCallSerializer = {
  parse(json: any, path = "$"): McpServerCall {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "at",
        "call_id",
        "caller",
        "duration_ms",
        "reason",
        "repeated",
        "state",
        "tool",
        "upstream_status",
      ]),
      at: decodeDateTime(json["at"], path, "at"),
      callId: decodeString(json["call_id"], path, "call_id"),
      caller: McpCallerSerializer.parse(json["caller"], decodePath(path, "caller")),
      durationMs:
        json["duration_ms"] != null
          ? decodeInteger(json["duration_ms"], path, "duration_ms")
          : json["duration_ms"],
      reason:
        json["reason"] != null
          ? McpCallReasonSerializer.parse(json["reason"], decodePath(path, "reason"))
          : json["reason"],
      repeated: decodeInteger(json["repeated"], path, "repeated"),
      state: McpCallStateSerializer.parse(json["state"], decodePath(path, "state")),
      tool:
        json["tool"] != null ? decodeString(json["tool"], path, "tool") : json["tool"],
      upstreamStatus:
        json["upstream_status"] != null
          ? decodeInteger(json["upstream_status"], path, "upstream_status")
          : json["upstream_status"],
    };
  },

  serialize(value: McpServerCall): any {
    return {
      ...extraProperties(value, [
        "at",
        "callId",
        "caller",
        "durationMs",
        "reason",
        "repeated",
        "state",
        "tool",
        "upstreamStatus",
      ]),
      at: value.at,
      call_id: value.callId,
      caller: McpCallerSerializer.serialize(value.caller),
      duration_ms: value.durationMs,
      reason:
        value.reason != null
          ? McpCallReasonSerializer.serialize(value.reason)
          : value.reason,
      repeated: value.repeated,
      state: McpCallStateSerializer.serialize(value.state),
      tool: value.tool,
      upstream_status: value.upstreamStatus,
    };
  },
};
