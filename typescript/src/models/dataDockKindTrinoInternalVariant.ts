// this file is @generated
import { extraProperties } from "../json.js";
import {
  type TrinoInternalConfig,
  TrinoInternalConfigSerializer,
} from "./trinoInternalConfig.js";

export interface DataDockKindTrinoInternalVariant {
  content: TrinoInternalConfig;
  type: "TrinoInternal";
}

/** Converts `DataDockKindTrinoInternalVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const DataDockKindTrinoInternalVariantSerializer = {
  parse(json: any): DataDockKindTrinoInternalVariant {
    return {
      ...extraProperties(json, ["content", "type"]),
      content: TrinoInternalConfigSerializer.parse(json["content"]),
      type: json["type"] ?? "TrinoInternal",
    };
  },

  serialize(value: DataDockKindTrinoInternalVariant): any {
    return {
      ...extraProperties(value, ["content", "type"]),
      content: TrinoInternalConfigSerializer.serialize(value.content),
      type: value.type ?? "TrinoInternal",
    };
  },
};
