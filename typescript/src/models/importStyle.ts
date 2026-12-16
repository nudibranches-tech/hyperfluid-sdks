// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";

export interface ImportStyle {
  /** A DTCG document. */
  document: unknown;
  revision: number;
}

/** Converts `ImportStyle` values from (`parse`) and to (`serialize`) their JSON form. */
export const ImportStyleSerializer = {
  parse(json: any, path = "$"): ImportStyle {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["document", "revision"]),
      document: json["document"],
      revision: decodeInteger(json["revision"], path, "revision"),
    };
  },

  serialize(value: ImportStyle): any {
    return {
      ...extraProperties(value, ["document", "revision"]),
      document: value.document,
      revision: value.revision,
    };
  },
};
