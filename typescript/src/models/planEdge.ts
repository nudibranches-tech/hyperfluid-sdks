// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type DeltaOp, DeltaOpSerializer } from "./deltaOp.js";
import { type EdgeType, EdgeTypeSerializer } from "./edgeType.js";
/** An edge the Change adds, removes or modifies. */
export interface PlanEdge {
  from: string;
  op: DeltaOp;
  product?: string | null | undefined;
  range?: string | null | undefined;
  to: string;
  type: EdgeType;
}

/** Converts `PlanEdge` values from (`parse`) and to (`serialize`) their JSON form. */
export const PlanEdgeSerializer = {
  parse(json: any, path = "$"): PlanEdge {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["from", "op", "product", "range", "to", "type"]),
      from: decodeString(json["from"], path, "from"),
      op: DeltaOpSerializer.parse(json["op"], decodePath(path, "op")),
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

  serialize(value: PlanEdge): any {
    return {
      ...extraProperties(value, ["from", "op", "product", "range", "to", "type"]),
      from: value.from,
      op: DeltaOpSerializer.serialize(value.op),
      product: value.product,
      range: value.range,
      to: value.to,
      type: EdgeTypeSerializer.serialize(value.type),
    };
  },
};
