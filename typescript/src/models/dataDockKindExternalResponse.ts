// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type DataDockKindExternalResponseTrinoInternalVariant,
  DataDockKindExternalResponseTrinoInternalVariantSerializer,
} from "./dataDockKindExternalResponseTrinoInternalVariant.js";

export interface DataDockKindExternalResponseTrinoInternal
  extends DataDockKindExternalResponseTrinoInternalVariant {
  type: "TrinoInternal";
}

export type DataDockKindExternalResponse = DataDockKindExternalResponseTrinoInternal;

/** Converts `DataDockKindExternalResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const DataDockKindExternalResponseSerializer = {
  parse(json: any, path = "$"): DataDockKindExternalResponse {
    decodeObject(json, path);
    switch (json["type"]) {
      case "TrinoInternal":
        return {
          ...DataDockKindExternalResponseTrinoInternalVariantSerializer.parse(json, path),
          type: "TrinoInternal",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: DataDockKindExternalResponse): any {
    switch (value.type) {
      case "TrinoInternal":
        return {
          ...DataDockKindExternalResponseTrinoInternalVariantSerializer.serialize(value),
          type: "TrinoInternal",
        };
      default:
        return value;
    }
  },
};
