// this file is @generated
import { extraProperties } from "../json.js";

export interface Sha256HashDedupingStrategy {
  /** Whether to flatten directory structure (true) or preserve it (false) */
  flatten: boolean;
  /** Number of characters from SHA256 hash to use as suffix */
  length: number;
}

/** Converts `Sha256HashDedupingStrategy` values from (`parse`) and to (`serialize`) their JSON form. */
export const Sha256HashDedupingStrategySerializer = {
  parse(json: any): Sha256HashDedupingStrategy {
    return {
      ...extraProperties(json, ["flatten", "length"]),
      flatten: json["flatten"],
      length: json["length"],
    };
  },

  serialize(value: Sha256HashDedupingStrategy): any {
    return {
      ...extraProperties(value, ["flatten", "length"]),
      flatten: value.flatten,
      length: value.length,
    };
  },
};
