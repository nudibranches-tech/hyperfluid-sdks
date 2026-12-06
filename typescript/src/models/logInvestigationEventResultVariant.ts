// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type LogInvestigationResult,
  LogInvestigationResultSerializer,
} from "./logInvestigationResult.js";

export interface LogInvestigationEventResultVariant {
  kind: "result";
  result: LogInvestigationResult;
}

/** Converts `LogInvestigationEventResultVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const LogInvestigationEventResultVariantSerializer = {
  parse(json: any, path = "$"): LogInvestigationEventResultVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "result"]),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "result")
          : "result",
      result: LogInvestigationResultSerializer.parse(
        json["result"],
        decodePath(path, "result")
      ),
    };
  },

  serialize(value: LogInvestigationEventResultVariant): any {
    return {
      ...extraProperties(value, ["kind", "result"]),
      kind: value.kind ?? "result",
      result: LogInvestigationResultSerializer.serialize(value.result),
    };
  },
};
