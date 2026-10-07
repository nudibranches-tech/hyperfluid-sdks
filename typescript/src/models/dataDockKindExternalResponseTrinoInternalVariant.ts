// this file is @generated
import { extraProperties } from "../json.js";
import {
  type TrinoInternalConfigResponse,
  TrinoInternalConfigResponseSerializer,
} from "./trinoInternalConfigResponse.js";

export interface DataDockKindExternalResponseTrinoInternalVariant {
  content: TrinoInternalConfigResponse;
  type: "TrinoInternal";
}

/** Converts `DataDockKindExternalResponseTrinoInternalVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const DataDockKindExternalResponseTrinoInternalVariantSerializer = {
  parse(json: any): DataDockKindExternalResponseTrinoInternalVariant {
    return {
      ...extraProperties(json, ["content", "type"]),
      content: TrinoInternalConfigResponseSerializer.parse(json["content"]),
      type: json["type"] ?? "TrinoInternal",
    };
  },

  serialize(value: DataDockKindExternalResponseTrinoInternalVariant): any {
    return {
      ...extraProperties(value, ["content", "type"]),
      content: TrinoInternalConfigResponseSerializer.serialize(value.content),
      type: value.type ?? "TrinoInternal",
    };
  },
};
