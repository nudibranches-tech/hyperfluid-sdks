// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type PermissionRequest,
  PermissionRequestSerializer,
} from "./permissionRequest.js";

export interface RequestPayloadPermissionVariant {
  kind: "permission";
  payload: PermissionRequest;
}

/** Converts `RequestPayloadPermissionVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const RequestPayloadPermissionVariantSerializer = {
  parse(json: any, path = "$"): RequestPayloadPermissionVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "payload"]),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "permission")
          : "permission",
      payload: PermissionRequestSerializer.parse(
        json["payload"],
        decodePath(path, "payload")
      ),
    };
  },

  serialize(value: RequestPayloadPermissionVariant): any {
    return {
      ...extraProperties(value, ["kind", "payload"]),
      kind: value.kind ?? "permission",
      payload: PermissionRequestSerializer.serialize(value.payload),
    };
  },
};
