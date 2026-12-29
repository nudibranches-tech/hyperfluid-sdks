// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface BifrostTopRowDto {
  /**
   * The dimension's key. For `dimension=table` or `tier`, a blank or "unclassified" key means
   * that the table of these queries is not known.
   */
  key: string;
  queries: number;
  rows?: number | null | undefined;
}

/** Converts `BifrostTopRowDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const BifrostTopRowDtoSerializer = {
  parse(json: any, path = "$"): BifrostTopRowDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["key", "queries", "rows"]),
      key: decodeString(json["key"], path, "key"),
      queries: decodeInteger(json["queries"], path, "queries"),
      rows:
        json["rows"] != null ? decodeInteger(json["rows"], path, "rows") : json["rows"],
    };
  },

  serialize(value: BifrostTopRowDto): any {
    return {
      ...extraProperties(value, ["key", "queries", "rows"]),
      key: value.key,
      queries: value.queries,
      rows: value.rows,
    };
  },
};
