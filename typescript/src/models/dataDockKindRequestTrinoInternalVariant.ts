// this file is @generated
import { extraProperties } from "../json.js";
import {
  type TrinoInternalConfig,
  TrinoInternalConfigSerializer,
} from "./trinoInternalConfig.js";

export interface DataDockKindRequestTrinoInternalVariant {
  content: TrinoInternalConfig;
  type: "TrinoInternal";
}

/** Converts `DataDockKindRequestTrinoInternalVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const DataDockKindRequestTrinoInternalVariantSerializer = {
  parse(json: any): DataDockKindRequestTrinoInternalVariant {
    return {
      ...extraProperties(json, ["content", "type"]),
      content: TrinoInternalConfigSerializer.parse(json["content"]),
      type: json["type"] ?? "TrinoInternal",
    };
  },

  serialize(value: DataDockKindRequestTrinoInternalVariant): any {
    return {
      ...extraProperties(value, ["content", "type"]),
      content: TrinoInternalConfigSerializer.serialize(value.content),
      type: value.type ?? "TrinoInternal",
    };
  },
};
