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
  type EligibilitySource,
  EligibilitySourceSerializer,
} from "./eligibilitySource.js";
/** Why the viewer may decide. */
export interface EligibilityBasis {
  /** What the viewer must hold to decide this request. */
  keys: string[];
  /** The viewer holds all of it with no end. */
  permanent: boolean;
  via: EligibilitySource[];
}

/** Converts `EligibilityBasis` values from (`parse`) and to (`serialize`) their JSON form. */
export const EligibilityBasisSerializer = {
  parse(json: any, path = "$"): EligibilityBasis {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["keys", "permanent", "via"]),
      keys: decodeList(json["keys"], path, "keys", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
      permanent: decodeBoolean(json["permanent"], path, "permanent"),
      via: decodeList(json["via"], path, "via", (item: any, p: string, i: number) =>
        EligibilitySourceSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: EligibilityBasis): any {
    return {
      ...extraProperties(value, ["keys", "permanent", "via"]),
      keys: value.keys,
      permanent: value.permanent,
      via: value.via.map((item: any) => EligibilitySourceSerializer.serialize(item)),
    };
  },
};
