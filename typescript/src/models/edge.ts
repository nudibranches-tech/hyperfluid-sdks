// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type EdgeType, EdgeTypeSerializer } from "./edgeType.js";
/** A link from a part: it provides an Interface, uses one, or stores data in a Resource. */
export interface Edge {
  /** The node path of the part the edge starts from (`shop/web`). */
  from: string;
  /** `uses` only: the product that provides the Interface, when it is another one. */
  product?: string | null | undefined;
  /** `uses` only: the versions of the Interface the part accepts (a semver requirement). */
  range?: string | null | undefined;
  /** An interface key (`batches/v1`) or a resource id. */
  to: string;
  type: EdgeType | (string & {});
}

/** Converts `Edge` values from (`parse`) and to (`serialize`) their JSON form. */
export const EdgeSerializer = {
  parse(json: any, path = "$"): Edge {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["from", "product", "range", "to", "type"]),
      from: decodeString(json["from"], path, "from"),
      product:
        json["product"] != null
          ? decodeString(json["product"], path, "product")
          : json["product"],
      range:
        json["range"] != null
          ? decodeString(json["range"], path, "range")
          : json["range"],
      to: decodeString(json["to"], path, "to"),
      type: EdgeTypeSerializer.parse(json["type"], decodePath(path, "type")),
    };
  },

  serialize(value: Edge): any {
    return {
      ...extraProperties(value, ["from", "product", "range", "to", "type"]),
      from: value.from,
      product: value.product,
      range: value.range,
      to: value.to,
      type: EdgeTypeSerializer.serialize(value.type),
    };
  },
};
