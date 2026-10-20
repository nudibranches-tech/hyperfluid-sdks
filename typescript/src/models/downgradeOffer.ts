// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** A lower tag than the running one, deployed only on an explicit request. */
export interface DowngradeOffer {
  /** The tag the app runs, no longer the highest match. */
  running: string;
  /** The highest tag that still matches. */
  tag: string;
}

/** Converts `DowngradeOffer` values from (`parse`) and to (`serialize`) their JSON form. */
export const DowngradeOfferSerializer = {
  parse(json: any, path = "$"): DowngradeOffer {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["running", "tag"]),
      running: decodeString(json["running"], path, "running"),
      tag: decodeString(json["tag"], path, "tag"),
    };
  },

  serialize(value: DowngradeOffer): any {
    return {
      ...extraProperties(value, ["running", "tag"]),
      running: value.running,
      tag: value.tag,
    };
  },
};
