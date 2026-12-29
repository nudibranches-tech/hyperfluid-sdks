// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type InferenceRuleSource,
  InferenceRuleSourceSerializer,
} from "./inferenceRuleSource.js";
import { type SecurityPolicy, SecurityPolicySerializer } from "./securityPolicy.js";
import {
  type SecurityPolicyValue,
  SecurityPolicyValueSerializer,
} from "./securityPolicyValue.js";
/** One inference routing rule of the organization. */
export interface InferenceRuleView {
  defaultValue: SecurityPolicyValue;
  ownValue: SecurityPolicyValue;
  /** Set for every organization by the platform operator: the organization cannot change it. */
  platformScoped: boolean;
  policy: SecurityPolicy | (string & {});
  /** Rules that must be on for this one to apply. */
  requires: (SecurityPolicy | (string & {}))[];
  source: InferenceRuleSource | (string & {});
  /** When the organization's value was last set. */
  updatedAt?: Date | null | undefined;
  /** Who set the organization's value (an email, or a service account's client id). */
  updatedBy?: string | null | undefined;
  value: SecurityPolicyValue;
}

/** Converts `InferenceRuleView` values from (`parse`) and to (`serialize`) their JSON form. */
export const InferenceRuleViewSerializer = {
  parse(json: any, path = "$"): InferenceRuleView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "default_value",
        "own_value",
        "platform_scoped",
        "policy",
        "requires",
        "source",
        "updated_at",
        "updated_by",
        "value",
      ]),
      defaultValue: SecurityPolicyValueSerializer.parse(
        json["default_value"],
        decodePath(path, "default_value")
      ),
      ownValue: SecurityPolicyValueSerializer.parse(
        json["own_value"],
        decodePath(path, "own_value")
      ),
      platformScoped: decodeBoolean(json["platform_scoped"], path, "platform_scoped"),
      policy: SecurityPolicySerializer.parse(json["policy"], decodePath(path, "policy")),
      requires: decodeList(
        json["requires"],
        path,
        "requires",
        (item: any, p: string, i: number) =>
          SecurityPolicySerializer.parse(item, decodePath(p, i))
      ),
      source: InferenceRuleSourceSerializer.parse(
        json["source"],
        decodePath(path, "source")
      ),
      updatedAt:
        json["updated_at"] != null
          ? decodeDateTime(json["updated_at"], path, "updated_at")
          : json["updated_at"],
      updatedBy:
        json["updated_by"] != null
          ? decodeString(json["updated_by"], path, "updated_by")
          : json["updated_by"],
      value: SecurityPolicyValueSerializer.parse(
        json["value"],
        decodePath(path, "value")
      ),
    };
  },

  serialize(value: InferenceRuleView): any {
    return {
      ...extraProperties(value, [
        "defaultValue",
        "ownValue",
        "platformScoped",
        "policy",
        "requires",
        "source",
        "updatedAt",
        "updatedBy",
        "value",
      ]),
      default_value: SecurityPolicyValueSerializer.serialize(value.defaultValue),
      own_value: SecurityPolicyValueSerializer.serialize(value.ownValue),
      platform_scoped: value.platformScoped,
      policy: SecurityPolicySerializer.serialize(value.policy),
      requires: value.requires.map((item: any) =>
        SecurityPolicySerializer.serialize(item)
      ),
      source: InferenceRuleSourceSerializer.serialize(value.source),
      updated_at: value.updatedAt,
      updated_by: value.updatedBy,
      value: SecurityPolicyValueSerializer.serialize(value.value),
    };
  },
};
