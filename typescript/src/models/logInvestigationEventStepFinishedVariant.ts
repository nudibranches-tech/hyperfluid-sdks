// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type MaskedCount, MaskedCountSerializer } from "./maskedCount.js";
import { type ToolErrorCode, ToolErrorCodeSerializer } from "./toolErrorCode.js";

export interface LogInvestigationEventStepFinishedVariant {
  errorCode?: (ToolErrorCode | (string & {})) | null | undefined;
  kind: "step_finished";
  masked: MaskedCount;
  ok: boolean;
  step: number;
  /** Written by the tool, for example `1,284 matches on 4 of 6 pods`. */
  summary: string;
}

/** Converts `LogInvestigationEventStepFinishedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const LogInvestigationEventStepFinishedVariantSerializer = {
  parse(json: any, path = "$"): LogInvestigationEventStepFinishedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["error_code", "kind", "masked", "ok", "step", "summary"]),
      errorCode:
        json["error_code"] != null
          ? ToolErrorCodeSerializer.parse(
              json["error_code"],
              decodePath(path, "error_code")
            )
          : json["error_code"],
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "step_finished")
          : "step_finished",
      masked: MaskedCountSerializer.parse(json["masked"], decodePath(path, "masked")),
      ok: decodeBoolean(json["ok"], path, "ok"),
      step: decodeInteger(json["step"], path, "step"),
      summary: decodeString(json["summary"], path, "summary"),
    };
  },

  serialize(value: LogInvestigationEventStepFinishedVariant): any {
    return {
      ...extraProperties(value, ["errorCode", "kind", "masked", "ok", "step", "summary"]),
      error_code:
        value.errorCode != null
          ? ToolErrorCodeSerializer.serialize(value.errorCode)
          : value.errorCode,
      kind: value.kind ?? "step_finished",
      masked: MaskedCountSerializer.serialize(value.masked),
      ok: value.ok,
      step: value.step,
      summary: value.summary,
    };
  },
};
