// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** A message to the agent while it works. */
export interface SteerLogInvestigationRequest {
  /** 1 to 1000 characters; at most 10 per turn. */
  message: string;
}

/** Converts `SteerLogInvestigationRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const SteerLogInvestigationRequestSerializer = {
  parse(json: any, path = "$"): SteerLogInvestigationRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["message"]),
      message: decodeString(json["message"], path, "message"),
    };
  },

  serialize(value: SteerLogInvestigationRequest): any {
    return {
      ...extraProperties(value, ["message"]),
      message: value.message,
    };
  },
};
