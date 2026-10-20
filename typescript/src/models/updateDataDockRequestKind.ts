// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type UpdateDataDockRequestKindTrinoInternalVariant,
  UpdateDataDockRequestKindTrinoInternalVariantSerializer,
} from "./updateDataDockRequestKindTrinoInternalVariant.js";

export interface UpdateDataDockRequestKindTrinoInternal
  extends UpdateDataDockRequestKindTrinoInternalVariant {
  type: "TrinoInternal";
}

export type UpdateDataDockRequestKind = UpdateDataDockRequestKindTrinoInternal;

/** Converts `UpdateDataDockRequestKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateDataDockRequestKindSerializer = {
  parse(json: any, path = "$"): UpdateDataDockRequestKind {
    decodeObject(json, path);
    switch (json["type"]) {
      case "TrinoInternal":
        return {
          ...UpdateDataDockRequestKindTrinoInternalVariantSerializer.parse(json, path),
          type: "TrinoInternal",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: UpdateDataDockRequestKind): any {
    switch (value.type) {
      case "TrinoInternal":
        return {
          ...UpdateDataDockRequestKindTrinoInternalVariantSerializer.serialize(value),
          type: "TrinoInternal",
        };
      default:
        return value;
    }
  },
};
