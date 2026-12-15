// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject } from "../decode.js";
/** Who may reach what the environment runs, against what the Spec's Access items ask. */
export interface AccessFacts {
  /** A sign-in stands in front of the app. The only template has none: false until it does. */
  signIn: boolean;
  /**
   * The Access items of the Spec version the pinned release is made of: none is enforced while
   * there is no sign-in.
   */
  specAccess: number;
}

/** Converts `AccessFacts` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessFactsSerializer = {
  parse(json: any, path = "$"): AccessFacts {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["sign_in", "spec_access"]),
      signIn: decodeBoolean(json["sign_in"], path, "sign_in"),
      specAccess: decodeInteger(json["spec_access"], path, "spec_access"),
    };
  },

  serialize(value: AccessFacts): any {
    return {
      ...extraProperties(value, ["signIn", "specAccess"]),
      sign_in: value.signIn,
      spec_access: value.specAccess,
    };
  },
};
