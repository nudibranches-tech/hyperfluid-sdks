// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import {
  type Sha256HashDedupingStrategy,
  Sha256HashDedupingStrategySerializer,
} from "./sha256HashDedupingStrategy.js";

export interface DedupingStrategy {
  suffix: Sha256HashDedupingStrategy;
}

/** Converts `DedupingStrategy` values from (`parse`) and to (`serialize`) their JSON form. */
export const DedupingStrategySerializer = {
  parse(json: any, path = "$"): DedupingStrategy {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["Suffix"]),
      suffix: Sha256HashDedupingStrategySerializer.parse(
        json["Suffix"],
        decodePath(path, "Suffix")
      ),
    };
  },

  serialize(value: DedupingStrategy): any {
    return {
      ...extraProperties(value, ["suffix"]),
      Suffix: Sha256HashDedupingStrategySerializer.serialize(value.suffix),
    };
  },
};
