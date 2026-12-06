// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import { type PrincipalRef, PrincipalRefSerializer } from "./principalRef.js";
/** An approved access request. */
export interface AccessOriginRequestVariant {
  decidedBy?: PrincipalRef | null | undefined;
  decidedByPlatform: boolean;
  kind: "request";
  requestId: string;
}

/** Converts `AccessOriginRequestVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessOriginRequestVariantSerializer = {
  parse(json: any, path = "$"): AccessOriginRequestVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "decided_by",
        "decided_by_platform",
        "kind",
        "request_id",
      ]),
      decidedBy:
        json["decided_by"] != null
          ? PrincipalRefSerializer.parse(
              json["decided_by"],
              decodePath(path, "decided_by")
            )
          : json["decided_by"],
      decidedByPlatform: decodeBoolean(
        json["decided_by_platform"],
        path,
        "decided_by_platform"
      ),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "request")
          : "request",
      requestId: decodeString(json["request_id"], path, "request_id"),
    };
  },

  serialize(value: AccessOriginRequestVariant): any {
    return {
      ...extraProperties(value, ["decidedBy", "decidedByPlatform", "kind", "requestId"]),
      decided_by:
        value.decidedBy != null
          ? PrincipalRefSerializer.serialize(value.decidedBy)
          : value.decidedBy,
      decided_by_platform: value.decidedByPlatform,
      kind: value.kind ?? "request",
      request_id: value.requestId,
    };
  },
};
