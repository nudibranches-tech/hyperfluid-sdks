// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type DataOp, DataOpSerializer } from "./dataOp.js";
/** A change to the data a node stores. */
export interface DataChange {
  entity: string;
  field?: string | null | undefined;
  node: string;
  op: DataOp;
}

/** Converts `DataChange` values from (`parse`) and to (`serialize`) their JSON form. */
export const DataChangeSerializer = {
  parse(json: any, path = "$"): DataChange {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["entity", "field", "node", "op"]),
      entity: decodeString(json["entity"], path, "entity"),
      field:
        json["field"] != null
          ? decodeString(json["field"], path, "field")
          : json["field"],
      node: decodeString(json["node"], path, "node"),
      op: DataOpSerializer.parse(json["op"], decodePath(path, "op")),
    };
  },

  serialize(value: DataChange): any {
    return {
      ...extraProperties(value, ["entity", "field", "node", "op"]),
      entity: value.entity,
      field: value.field,
      node: value.node,
      op: DataOpSerializer.serialize(value.op),
    };
  },
};
