// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import { type ToolName, ToolNameSerializer } from "./toolName.js";

export interface LogInvestigationEventStepStartedVariant {
  /**
   * Rendered by the server from the typed arguments, for example
   * `search_logs("timed out", 1h)`.
   */
  call: string;
  kind: "step_started";
  /** Model-written, at most 120 characters, plain text. */
  purpose: string;
  step: number;
  tool: ToolName | (string & {});
  turn: number;
}

/** Converts `LogInvestigationEventStepStartedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const LogInvestigationEventStepStartedVariantSerializer = {
  parse(json: any, path = "$"): LogInvestigationEventStepStartedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["call", "kind", "purpose", "step", "tool", "turn"]),
      call: decodeString(json["call"], path, "call"),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "step_started")
          : "step_started",
      purpose: decodeString(json["purpose"], path, "purpose"),
      step: decodeInteger(json["step"], path, "step"),
      tool: ToolNameSerializer.parse(json["tool"], decodePath(path, "tool")),
      turn: decodeInteger(json["turn"], path, "turn"),
    };
  },

  serialize(value: LogInvestigationEventStepStartedVariant): any {
    return {
      ...extraProperties(value, ["call", "kind", "purpose", "step", "tool", "turn"]),
      call: value.call,
      kind: value.kind ?? "step_started",
      purpose: value.purpose,
      step: value.step,
      tool: ToolNameSerializer.serialize(value.tool),
      turn: value.turn,
    };
  },
};
