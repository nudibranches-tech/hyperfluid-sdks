// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/** One thing an invariant found. */
export interface InvariantFinding {
  message: string;
  /** The node path it concerns. */
  node: string;
  /** Item keys it is about. */
  refs: string[];
}

/** Converts `InvariantFinding` values from (`parse`) and to (`serialize`) their JSON form. */
export const InvariantFindingSerializer = {
  parse(json: any, path = "$"): InvariantFinding {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["message", "node", "refs"]),
      message: decodeString(json["message"], path, "message"),
      node: decodeString(json["node"], path, "node"),
      refs: decodeList(json["refs"], path, "refs", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
    };
  },

  serialize(value: InvariantFinding): any {
    return {
      ...extraProperties(value, ["message", "node", "refs"]),
      message: value.message,
      node: value.node,
      refs: value.refs,
    };
  },
};
