// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type RoleChangeRequest,
  RoleChangeRequestSerializer,
} from "./roleChangeRequest.js";

export interface RequestPayloadRoleChangeVariant {
  kind: "role_change";
  payload: RoleChangeRequest;
}

/** Converts `RequestPayloadRoleChangeVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const RequestPayloadRoleChangeVariantSerializer = {
  parse(json: any, path = "$"): RequestPayloadRoleChangeVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "payload"]),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "role_change")
          : "role_change",
      payload: RoleChangeRequestSerializer.parse(
        json["payload"],
        decodePath(path, "payload")
      ),
    };
  },

  serialize(value: RequestPayloadRoleChangeVariant): any {
    return {
      ...extraProperties(value, ["kind", "payload"]),
      kind: value.kind ?? "role_change",
      payload: RoleChangeRequestSerializer.serialize(value.payload),
    };
  },
};
