// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import { type Outcome, OutcomeSerializer } from "./outcome.js";
/** One step of a check as it ran: the request the console sent and what the app answered. */
export interface CheckStep {
  /** `GET`, `POST` or `PATCH`. */
  method: string;
  outcome: Outcome | (string & {});
  path: string;
  /** The JSON body sent, cut short; absent on a `GET`. */
  request?: string | null | undefined;
  /** The body the app answered, cut short, or why there was no answer. */
  response?: string | null | undefined;
  /** The HTTP status the app answered; absent when it did not answer. */
  status?: number | null | undefined;
}

/** Converts `CheckStep` values from (`parse`) and to (`serialize`) their JSON form. */
export const CheckStepSerializer = {
  parse(json: any, path = "$"): CheckStep {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "method",
        "outcome",
        "path",
        "request",
        "response",
        "status",
      ]),
      method: decodeString(json["method"], path, "method"),
      outcome: OutcomeSerializer.parse(json["outcome"], decodePath(path, "outcome")),
      path: decodeString(json["path"], path, "path"),
      request:
        json["request"] != null
          ? decodeString(json["request"], path, "request")
          : json["request"],
      response:
        json["response"] != null
          ? decodeString(json["response"], path, "response")
          : json["response"],
      status:
        json["status"] != null
          ? decodeInteger(json["status"], path, "status")
          : json["status"],
    };
  },

  serialize(value: CheckStep): any {
    return {
      ...extraProperties(value, [
        "method",
        "outcome",
        "path",
        "request",
        "response",
        "status",
      ]),
      method: value.method,
      outcome: OutcomeSerializer.serialize(value.outcome),
      path: value.path,
      request: value.request,
      response: value.response,
      status: value.status,
    };
  },
};
