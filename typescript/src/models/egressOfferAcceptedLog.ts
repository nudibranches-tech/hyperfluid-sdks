// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * A reviewer accepted an offer of the platform: the platform rule is enabled
 * for the organization by reference.
 */
export interface EgressOfferAcceptedLog {
  platformRule: string;
}

/** Converts `EgressOfferAcceptedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const EgressOfferAcceptedLogSerializer = {
  parse(json: any, path = "$"): EgressOfferAcceptedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["platform_rule"]),
      platformRule: decodeString(json["platform_rule"], path, "platform_rule"),
    };
  },

  serialize(value: EgressOfferAcceptedLog): any {
    return {
      ...extraProperties(value, ["platformRule"]),
      platform_rule: value.platformRule,
    };
  },
};
