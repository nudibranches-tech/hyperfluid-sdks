// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodePath } from "../decode.js";
import { type ApprovalRuleKey, ApprovalRuleKeySerializer } from "./approvalRuleKey.js";
/** A rule as an organization sees it. */
export interface ApprovalRule {
  /** No row is stored for the key: the built-in count applies. */
  isDefault: boolean;
  key: ApprovalRuleKey | (string & {});
  /**
   * The count is the one the organization had before two approvers became
   * the default for sensitive access, and it never chose it.
   */
  legacyDefault: boolean;
  /**
   * The fewest approvers the platform team asks of every organization for
   * this key; absent when the key has no floor.
   */
  platformFloor?: number | null | undefined;
  /**
   * What applies: the organization's rule (or the built-in count), raised
   * to the platform floor when there is one.
   */
  requiredApprovals: number;
}

/** Converts `ApprovalRule` values from (`parse`) and to (`serialize`) their JSON form. */
export const ApprovalRuleSerializer = {
  parse(json: any, path = "$"): ApprovalRule {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "is_default",
        "key",
        "legacy_default",
        "platform_floor",
        "required_approvals",
      ]),
      isDefault: decodeBoolean(json["is_default"], path, "is_default"),
      key: ApprovalRuleKeySerializer.parse(json["key"], decodePath(path, "key")),
      legacyDefault: decodeBoolean(json["legacy_default"], path, "legacy_default"),
      platformFloor:
        json["platform_floor"] != null
          ? decodeInteger(json["platform_floor"], path, "platform_floor")
          : json["platform_floor"],
      requiredApprovals: decodeInteger(
        json["required_approvals"],
        path,
        "required_approvals"
      ),
    };
  },

  serialize(value: ApprovalRule): any {
    return {
      ...extraProperties(value, [
        "isDefault",
        "key",
        "legacyDefault",
        "platformFloor",
        "requiredApprovals",
      ]),
      is_default: value.isDefault,
      key: ApprovalRuleKeySerializer.serialize(value.key),
      legacy_default: value.legacyDefault,
      platform_floor: value.platformFloor,
      required_approvals: value.requiredApprovals,
    };
  },
};
