// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type CvePlatformPolicy,
  CvePlatformPolicySerializer,
} from "./cvePlatformPolicy.js";
import { type CveRule, CveRuleSerializer } from "./cveRule.js";
/** An organization's view: what applies to it, and its own rules. */
export interface OrgCvePolicyView {
  /** The organization's own rules (it can only add to the platform's). */
  organizationRules: CveRule[];
  platform: CvePlatformPolicy;
  /** Preset + platform custom rules (read-only for the organization). */
  platformRules: CveRule[];
}

/** Converts `OrgCvePolicyView` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrgCvePolicyViewSerializer = {
  parse(json: any, path = "$"): OrgCvePolicyView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["organization_rules", "platform", "platform_rules"]),
      organizationRules: decodeList(
        json["organization_rules"],
        path,
        "organization_rules",
        (item: any, p: string, i: number) =>
          CveRuleSerializer.parse(item, decodePath(p, i))
      ),
      platform: CvePlatformPolicySerializer.parse(
        json["platform"],
        decodePath(path, "platform")
      ),
      platformRules: decodeList(
        json["platform_rules"],
        path,
        "platform_rules",
        (item: any, p: string, i: number) =>
          CveRuleSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: OrgCvePolicyView): any {
    return {
      ...extraProperties(value, ["organizationRules", "platform", "platformRules"]),
      organization_rules: value.organizationRules.map((item: any) =>
        CveRuleSerializer.serialize(item)
      ),
      platform: CvePlatformPolicySerializer.serialize(value.platform),
      platform_rules: value.platformRules.map((item: any) =>
        CveRuleSerializer.serialize(item)
      ),
    };
  },
};
