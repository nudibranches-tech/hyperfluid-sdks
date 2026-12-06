// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type WidenWindowRequest,
  WidenWindowRequestSerializer,
} from "./widenWindowRequest.js";
/** A question after the result, or the resume of a paused run (no message). */
export interface FollowUpLogInvestigationRequest {
  /** 1 to 2000 characters. Empty on a paused run resumes it. */
  message?: string | undefined;
  widenWindow?: WidenWindowRequest | null | undefined;
}

/** Converts `FollowUpLogInvestigationRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const FollowUpLogInvestigationRequestSerializer = {
  parse(json: any, path = "$"): FollowUpLogInvestigationRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["message", "widen_window"]),
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : undefined,
      widenWindow:
        json["widen_window"] != null
          ? WidenWindowRequestSerializer.parse(
              json["widen_window"],
              decodePath(path, "widen_window")
            )
          : json["widen_window"],
    };
  },

  serialize(value: FollowUpLogInvestigationRequest): any {
    return {
      ...extraProperties(value, ["message", "widenWindow"]),
      message: value.message,
      widen_window:
        value.widenWindow != null
          ? WidenWindowRequestSerializer.serialize(value.widenWindow)
          : value.widenWindow,
    };
  },
};
