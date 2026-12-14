// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
/** How many proposals stand where. */
export interface DescribeCounts {
  dropped: number;
  /** Proposed, read from files (not the Assistant), and keepable: "Keep all from files (n)". */
  fromFiles: number;
  kept: number;
  proposed: number;
}

/** Converts `DescribeCounts` values from (`parse`) and to (`serialize`) their JSON form. */
export const DescribeCountsSerializer = {
  parse(json: any, path = "$"): DescribeCounts {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["dropped", "from_files", "kept", "proposed"]),
      dropped: decodeInteger(json["dropped"], path, "dropped"),
      fromFiles: decodeInteger(json["from_files"], path, "from_files"),
      kept: decodeInteger(json["kept"], path, "kept"),
      proposed: decodeInteger(json["proposed"], path, "proposed"),
    };
  },

  serialize(value: DescribeCounts): any {
    return {
      ...extraProperties(value, ["dropped", "fromFiles", "kept", "proposed"]),
      dropped: value.dropped,
      from_files: value.fromFiles,
      kept: value.kept,
      proposed: value.proposed,
    };
  },
};
