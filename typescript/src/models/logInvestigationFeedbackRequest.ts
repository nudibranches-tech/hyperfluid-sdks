// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject } from "../decode.js";

export interface LogInvestigationFeedbackRequest {
  useful: boolean;
}

/** Converts `LogInvestigationFeedbackRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const LogInvestigationFeedbackRequestSerializer = {
  parse(json: any, path = "$"): LogInvestigationFeedbackRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["useful"]),
      useful: decodeBoolean(json["useful"], path, "useful"),
    };
  },

  serialize(value: LogInvestigationFeedbackRequest): any {
    return {
      ...extraProperties(value, ["useful"]),
      useful: value.useful,
    };
  },
};
