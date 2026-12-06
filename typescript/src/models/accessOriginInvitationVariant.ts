// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath, decodeString } from "../decode.js";
import { type PrincipalRef, PrincipalRefSerializer } from "./principalRef.js";
/** The role of an accepted invitation. */
export interface AccessOriginInvitationVariant {
  at?: Date | null | undefined;
  by?: PrincipalRef | null | undefined;
  kind: "invitation";
}

/** Converts `AccessOriginInvitationVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessOriginInvitationVariantSerializer = {
  parse(json: any, path = "$"): AccessOriginInvitationVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["at", "by", "kind"]),
      at: json["at"] != null ? decodeDateTime(json["at"], path, "at") : json["at"],
      by:
        json["by"] != null
          ? PrincipalRefSerializer.parse(json["by"], decodePath(path, "by"))
          : json["by"],
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "invitation")
          : "invitation",
    };
  },

  serialize(value: AccessOriginInvitationVariant): any {
    return {
      ...extraProperties(value, ["at", "by", "kind"]),
      at: value.at,
      by: value.by != null ? PrincipalRefSerializer.serialize(value.by) : value.by,
      kind: value.kind ?? "invitation",
    };
  },
};
