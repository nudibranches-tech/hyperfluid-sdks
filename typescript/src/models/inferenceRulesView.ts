// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type InferenceRuleView,
  InferenceRuleViewSerializer,
} from "./inferenceRuleView.js";
import {
  type TagCertificationRequirement,
  TagCertificationRequirementSerializer,
} from "./tagCertificationRequirement.js";
/** The organization's inference routing rules, with what a new value must respect. */
export interface InferenceRulesView {
  /**
   * Whether federation is enabled on this installation. Off, the rules govern nothing and
   * cannot be set.
   */
  available: boolean;
  /**
   * The certifications an organization may require: those the platform asserts on a site or
   * names in a routing policy.
   */
  knownCertifications: string[];
  /**
   * Certifications the platform requires of every organization (the rule's platform default):
   * the organization's list keeps them.
   */
  platformCertifications: string[];
  /** The four rules, in dependency order. */
  rules: InferenceRuleView[];
  /** The platform tag vocabulary: which certifications each tag demands. */
  tagRequirements: TagCertificationRequirement[];
}

/** Converts `InferenceRulesView` values from (`parse`) and to (`serialize`) their JSON form. */
export const InferenceRulesViewSerializer = {
  parse(json: any, path = "$"): InferenceRulesView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "available",
        "known_certifications",
        "platform_certifications",
        "rules",
        "tag_requirements",
      ]),
      available: decodeBoolean(json["available"], path, "available"),
      knownCertifications: decodeList(
        json["known_certifications"],
        path,
        "known_certifications",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      platformCertifications: decodeList(
        json["platform_certifications"],
        path,
        "platform_certifications",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      rules: decodeList(json["rules"], path, "rules", (item: any, p: string, i: number) =>
        InferenceRuleViewSerializer.parse(item, decodePath(p, i))
      ),
      tagRequirements: decodeList(
        json["tag_requirements"],
        path,
        "tag_requirements",
        (item: any, p: string, i: number) =>
          TagCertificationRequirementSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: InferenceRulesView): any {
    return {
      ...extraProperties(value, [
        "available",
        "knownCertifications",
        "platformCertifications",
        "rules",
        "tagRequirements",
      ]),
      available: value.available,
      known_certifications: value.knownCertifications,
      platform_certifications: value.platformCertifications,
      rules: value.rules.map((item: any) => InferenceRuleViewSerializer.serialize(item)),
      tag_requirements: value.tagRequirements.map((item: any) =>
        TagCertificationRequirementSerializer.serialize(item)
      ),
    };
  },
};
