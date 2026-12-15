// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type ChangeLine, ChangeLineSerializer } from "./changeLine.js";
import { type DeltaOp, DeltaOpSerializer } from "./deltaOp.js";
/**
 * One step of an item's history: the Spec version that added, rewrote or removed it, the Change
 * that made that version, who applied it and when (UX revision P1-2).
 */
export interface ItemStep {
  at: Date;
  by?: string | null | undefined;
  change?: ChangeLine | null | undefined;
  op: DeltaOp | (string & {});
  version: number;
}

/** Converts `ItemStep` values from (`parse`) and to (`serialize`) their JSON form. */
export const ItemStepSerializer = {
  parse(json: any, path = "$"): ItemStep {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["at", "by", "change", "op", "version"]),
      at: decodeDateTime(json["at"], path, "at"),
      by: json["by"] != null ? decodeString(json["by"], path, "by") : json["by"],
      change:
        json["change"] != null
          ? ChangeLineSerializer.parse(json["change"], decodePath(path, "change"))
          : json["change"],
      op: DeltaOpSerializer.parse(json["op"], decodePath(path, "op")),
      version: decodeInteger(json["version"], path, "version"),
    };
  },

  serialize(value: ItemStep): any {
    return {
      ...extraProperties(value, ["at", "by", "change", "op", "version"]),
      at: value.at,
      by: value.by,
      change:
        value.change != null
          ? ChangeLineSerializer.serialize(value.change)
          : value.change,
      op: DeltaOpSerializer.serialize(value.op),
      version: value.version,
    };
  },
};
