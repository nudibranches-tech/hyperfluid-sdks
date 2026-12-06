// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type LogInvestigationResultFoundVariant,
  LogInvestigationResultFoundVariantSerializer,
} from "./logInvestigationResultFoundVariant.js";
import {
  type LogInvestigationResultInconclusiveVariant,
  LogInvestigationResultInconclusiveVariantSerializer,
} from "./logInvestigationResultInconclusiveVariant.js";

export interface LogInvestigationResultFound extends LogInvestigationResultFoundVariant {
  outcome: "found";
}
export interface LogInvestigationResultInconclusive
  extends LogInvestigationResultInconclusiveVariant {
  outcome: "inconclusive";
}

/**
 * How a turn ends. An invalid terminal call goes back to the model as a tool
 * error and costs a step.
 */
export type LogInvestigationResult =
  | LogInvestigationResultFound
  | LogInvestigationResultInconclusive;

/** Converts `LogInvestigationResult` values from (`parse`) and to (`serialize`) their JSON form. */
export const LogInvestigationResultSerializer = {
  parse(json: any, path = "$"): LogInvestigationResult {
    decodeObject(json, path);
    switch (json["outcome"]) {
      case "found":
        return {
          ...LogInvestigationResultFoundVariantSerializer.parse(json, path),
          outcome: "found",
        };
      case "inconclusive":
        return {
          ...LogInvestigationResultInconclusiveVariantSerializer.parse(json, path),
          outcome: "inconclusive",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: LogInvestigationResult): any {
    switch (value.outcome) {
      case "found":
        return {
          ...LogInvestigationResultFoundVariantSerializer.serialize(value),
          outcome: "found",
        };
      case "inconclusive":
        return {
          ...LogInvestigationResultInconclusiveVariantSerializer.serialize(value),
          outcome: "inconclusive",
        };
      default:
        return value;
    }
  },
};
