// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type PermissionRequest,
  PermissionRequestSerializer,
} from "./permissionRequest.js";

export interface RejectAccessRequestBody {
  /**
   * The `impact_hash` of the impact you read for this request
   * (`GET .../impact`). The decision is refused with `IMPACT_CHANGED` when
   * the request, or what approving it would do, is no longer what it was.
   * Optional: rejecting is safe on a changed request, but a digest that is
   * sent is checked.
   */
  impactHash?: string | null | undefined;
  /** Why it is rejected, 1 to 2000 characters. Shown to the requester. */
  reason: string;
  suggestion?: PermissionRequest | null | undefined;
}

/** Converts `RejectAccessRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const RejectAccessRequestBodySerializer = {
  parse(json: any, path = "$"): RejectAccessRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["impact_hash", "reason", "suggestion"]),
      impactHash:
        json["impact_hash"] != null
          ? decodeString(json["impact_hash"], path, "impact_hash")
          : json["impact_hash"],
      reason: decodeString(json["reason"], path, "reason"),
      suggestion:
        json["suggestion"] != null
          ? PermissionRequestSerializer.parse(
              json["suggestion"],
              decodePath(path, "suggestion")
            )
          : json["suggestion"],
    };
  },

  serialize(value: RejectAccessRequestBody): any {
    return {
      ...extraProperties(value, ["impactHash", "reason", "suggestion"]),
      impact_hash: value.impactHash,
      reason: value.reason,
      suggestion:
        value.suggestion != null
          ? PermissionRequestSerializer.serialize(value.suggestion)
          : value.suggestion,
    };
  },
};
