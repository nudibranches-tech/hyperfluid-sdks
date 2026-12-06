// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type PermissionRequest,
  PermissionRequestSerializer,
} from "./permissionRequest.js";

export interface NarrowAccessRequestBody {
  /**
   * Why it is approved for less, 1 to 2000 characters. Kept with the
   * approval and shown to the requester.
   */
  comment: string;
  /**
   * The `impact_hash` of the impact you read for this request
   * (`GET .../impact`). The decision is refused with `IMPACT_CHANGED` when
   * the request, or what approving it would do, is no longer what it was.
   * The impact of the request as it stands, not of the narrower value.
   */
  impactHash?: string | null | undefined;
  payload: PermissionRequest;
}

/** Converts `NarrowAccessRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const NarrowAccessRequestBodySerializer = {
  parse(json: any, path = "$"): NarrowAccessRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["comment", "impact_hash", "payload"]),
      comment: decodeString(json["comment"], path, "comment"),
      impactHash:
        json["impact_hash"] != null
          ? decodeString(json["impact_hash"], path, "impact_hash")
          : json["impact_hash"],
      payload: PermissionRequestSerializer.parse(
        json["payload"],
        decodePath(path, "payload")
      ),
    };
  },

  serialize(value: NarrowAccessRequestBody): any {
    return {
      ...extraProperties(value, ["comment", "impactHash", "payload"]),
      comment: value.comment,
      impact_hash: value.impactHash,
      payload: PermissionRequestSerializer.serialize(value.payload),
    };
  },
};
