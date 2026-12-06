// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import { type PauseReason, PauseReasonSerializer } from "./pauseReason.js";
import { type RunOutcome, RunOutcomeSerializer } from "./runOutcome.js";
import { type RunStatus, RunStatusSerializer } from "./runStatus.js";

export interface LogInvestigationEventRunStatusVariant {
  elapsedMs: number;
  kind: "run_status";
  outcome?: (RunOutcome | (string & {})) | null | undefined;
  pauseReason?: (PauseReason | (string & {})) | null | undefined;
  status: RunStatus | (string & {});
  step: number;
  stepsMax: number;
  tokensMax: number;
  tokensUsed: number;
  turn: number;
}

/** Converts `LogInvestigationEventRunStatusVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const LogInvestigationEventRunStatusVariantSerializer = {
  parse(json: any, path = "$"): LogInvestigationEventRunStatusVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "elapsed_ms",
        "kind",
        "outcome",
        "pause_reason",
        "status",
        "step",
        "steps_max",
        "tokens_max",
        "tokens_used",
        "turn",
      ]),
      elapsedMs: decodeInteger(json["elapsed_ms"], path, "elapsed_ms"),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "run_status")
          : "run_status",
      outcome:
        json["outcome"] != null
          ? RunOutcomeSerializer.parse(json["outcome"], decodePath(path, "outcome"))
          : json["outcome"],
      pauseReason:
        json["pause_reason"] != null
          ? PauseReasonSerializer.parse(
              json["pause_reason"],
              decodePath(path, "pause_reason")
            )
          : json["pause_reason"],
      status: RunStatusSerializer.parse(json["status"], decodePath(path, "status")),
      step: decodeInteger(json["step"], path, "step"),
      stepsMax: decodeInteger(json["steps_max"], path, "steps_max"),
      tokensMax: decodeInteger(json["tokens_max"], path, "tokens_max"),
      tokensUsed: decodeInteger(json["tokens_used"], path, "tokens_used"),
      turn: decodeInteger(json["turn"], path, "turn"),
    };
  },

  serialize(value: LogInvestigationEventRunStatusVariant): any {
    return {
      ...extraProperties(value, [
        "elapsedMs",
        "kind",
        "outcome",
        "pauseReason",
        "status",
        "step",
        "stepsMax",
        "tokensMax",
        "tokensUsed",
        "turn",
      ]),
      elapsed_ms: value.elapsedMs,
      kind: value.kind ?? "run_status",
      outcome:
        value.outcome != null
          ? RunOutcomeSerializer.serialize(value.outcome)
          : value.outcome,
      pause_reason:
        value.pauseReason != null
          ? PauseReasonSerializer.serialize(value.pauseReason)
          : value.pauseReason,
      status: RunStatusSerializer.serialize(value.status),
      step: value.step,
      steps_max: value.stepsMax,
      tokens_max: value.tokensMax,
      tokens_used: value.tokensUsed,
      turn: value.turn,
    };
  },
};
