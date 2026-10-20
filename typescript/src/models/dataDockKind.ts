// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type DataDockKindTrinoInternalVariant,
  DataDockKindTrinoInternalVariantSerializer,
} from "./dataDockKindTrinoInternalVariant.js";

export interface DataDockKindTrinoInternal extends DataDockKindTrinoInternalVariant {
  type: "TrinoInternal";
}

export type DataDockKind = DataDockKindTrinoInternal;

/** Converts `DataDockKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const DataDockKindSerializer = {
  parse(json: any, path = "$"): DataDockKind {
    decodeObject(json, path);
    switch (json["type"]) {
      case "TrinoInternal":
        return {
          ...DataDockKindTrinoInternalVariantSerializer.parse(json, path),
          type: "TrinoInternal",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: DataDockKind): any {
    switch (value.type) {
      case "TrinoInternal":
        return {
          ...DataDockKindTrinoInternalVariantSerializer.serialize(value),
          type: "TrinoInternal",
        };
      default:
        return value;
    }
  },
};
