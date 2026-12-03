// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";
/**
 * One choice of "You are signing up as". Stored, offered publicly and read by
 * the cockpit in this one shape.
 */
export interface SignupRequesterKindOption {
  /** Whether picking this option makes the organization name required. */
  asksOrgName: boolean;
  /** Stored on the request as `requester_kind`; stable across renames. */
  key: string;
  /** 1 to 60 characters. */
  label: string;
}

/** Converts `SignupRequesterKindOption` values from (`parse`) and to (`serialize`) their JSON form. */
export const SignupRequesterKindOptionSerializer = {
  parse(json: any, path = "$"): SignupRequesterKindOption {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["asks_org_name", "key", "label"]),
      asksOrgName: decodeBoolean(json["asks_org_name"], path, "asks_org_name"),
      key: decodeString(json["key"], path, "key"),
      label: decodeString(json["label"], path, "label"),
    };
  },

  serialize(value: SignupRequesterKindOption): any {
    return {
      ...extraProperties(value, ["asksOrgName", "key", "label"]),
      asks_org_name: value.asksOrgName,
      key: value.key,
      label: value.label,
    };
  },
};
