// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * One choice of "How do you plan to use the trial?". Stored, offered publicly
 * and read by the cockpit in this one shape.
 */
export interface SignupIntendedUseOption {
  /** Stored on the request as `intended_use`; stable across renames. */
  key: string;
  /** 1 to 60 characters. */
  label: string;
}

/** Converts `SignupIntendedUseOption` values from (`parse`) and to (`serialize`) their JSON form. */
export const SignupIntendedUseOptionSerializer = {
  parse(json: any, path = "$"): SignupIntendedUseOption {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["key", "label"]),
      key: decodeString(json["key"], path, "key"),
      label: decodeString(json["label"], path, "label"),
    };
  },

  serialize(value: SignupIntendedUseOption): any {
    return {
      ...extraProperties(value, ["key", "label"]),
      key: value.key,
      label: value.label,
    };
  },
};
