// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type DataDockKindRequestTrinoInternalVariant,
  DataDockKindRequestTrinoInternalVariantSerializer,
} from "./dataDockKindRequestTrinoInternalVariant.js";

export interface DataDockKindRequestTrinoInternal
  extends DataDockKindRequestTrinoInternalVariant {
  type: "TrinoInternal";
}

export type DataDockKindRequest = DataDockKindRequestTrinoInternal;

/** Converts `DataDockKindRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const DataDockKindRequestSerializer = {
  parse(json: any, path = "$"): DataDockKindRequest {
    decodeObject(json, path);
    switch (json["type"]) {
      case "TrinoInternal":
        return {
          ...DataDockKindRequestTrinoInternalVariantSerializer.parse(json, path),
          type: "TrinoInternal",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: DataDockKindRequest): any {
    switch (value.type) {
      case "TrinoInternal":
        return {
          ...DataDockKindRequestTrinoInternalVariantSerializer.serialize(value),
          type: "TrinoInternal",
        };
      default:
        return value;
    }
  },
};
