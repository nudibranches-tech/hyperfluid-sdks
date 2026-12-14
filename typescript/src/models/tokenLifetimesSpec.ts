// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";

export interface TokenLifetimesSpec {
  accessTokenSeconds?: number | null | undefined;
  /** A session ends after this much inactivity. */
  sessionIdleSeconds?: number | null | undefined;
  /** A session ends after this long, active or not. */
  sessionMaxSeconds?: number | null | undefined;
}

/** Converts `TokenLifetimesSpec` values from (`parse`) and to (`serialize`) their JSON form. */
export const TokenLifetimesSpecSerializer = {
  parse(json: any, path = "$"): TokenLifetimesSpec {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "accessTokenSeconds",
        "sessionIdleSeconds",
        "sessionMaxSeconds",
      ]),
      accessTokenSeconds:
        json["accessTokenSeconds"] != null
          ? decodeInteger(json["accessTokenSeconds"], path, "accessTokenSeconds")
          : json["accessTokenSeconds"],
      sessionIdleSeconds:
        json["sessionIdleSeconds"] != null
          ? decodeInteger(json["sessionIdleSeconds"], path, "sessionIdleSeconds")
          : json["sessionIdleSeconds"],
      sessionMaxSeconds:
        json["sessionMaxSeconds"] != null
          ? decodeInteger(json["sessionMaxSeconds"], path, "sessionMaxSeconds")
          : json["sessionMaxSeconds"],
    };
  },

  serialize(value: TokenLifetimesSpec): any {
    return {
      ...extraProperties(value, [
        "accessTokenSeconds",
        "sessionIdleSeconds",
        "sessionMaxSeconds",
      ]),
      accessTokenSeconds: value.accessTokenSeconds,
      sessionIdleSeconds: value.sessionIdleSeconds,
      sessionMaxSeconds: value.sessionMaxSeconds,
    };
  },
};
