// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath, decodeString } from "../decode.js";
import { type ApprovalRuleKey, ApprovalRuleKeySerializer } from "./approvalRuleKey.js";
import { type PrincipalRef, PrincipalRefSerializer } from "./principalRef.js";
/** Written by a member or a service account without a request. */
export interface AccessOriginDirectVariant {
  at?: Date | null | undefined;
  by?: PrincipalRef | null | undefined;
  bypassedRule?: (ApprovalRuleKey | (string & {})) | null | undefined;
  kind: "direct";
}

/** Converts `AccessOriginDirectVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessOriginDirectVariantSerializer = {
  parse(json: any, path = "$"): AccessOriginDirectVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["at", "by", "bypassed_rule", "kind"]),
      at: json["at"] != null ? decodeDateTime(json["at"], path, "at") : json["at"],
      by:
        json["by"] != null
          ? PrincipalRefSerializer.parse(json["by"], decodePath(path, "by"))
          : json["by"],
      bypassedRule:
        json["bypassed_rule"] != null
          ? ApprovalRuleKeySerializer.parse(
              json["bypassed_rule"],
              decodePath(path, "bypassed_rule")
            )
          : json["bypassed_rule"],
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "direct")
          : "direct",
    };
  },

  serialize(value: AccessOriginDirectVariant): any {
    return {
      ...extraProperties(value, ["at", "by", "bypassedRule", "kind"]),
      at: value.at,
      by: value.by != null ? PrincipalRefSerializer.serialize(value.by) : value.by,
      bypassed_rule:
        value.bypassedRule != null
          ? ApprovalRuleKeySerializer.serialize(value.bypassedRule)
          : value.bypassedRule,
      kind: value.kind ?? "direct",
    };
  },
};
