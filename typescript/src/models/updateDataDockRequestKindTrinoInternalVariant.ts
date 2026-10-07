// this file is @generated
import { extraProperties } from "../json.js";
import {
  type TrinoInternalConfig,
  TrinoInternalConfigSerializer,
} from "./trinoInternalConfig.js";

export interface UpdateDataDockRequestKindTrinoInternalVariant {
  content: TrinoInternalConfig;
  type: "TrinoInternal";
}

/** Converts `UpdateDataDockRequestKindTrinoInternalVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateDataDockRequestKindTrinoInternalVariantSerializer = {
  parse(json: any): UpdateDataDockRequestKindTrinoInternalVariant {
    return {
      ...extraProperties(json, ["content", "type"]),
      content: TrinoInternalConfigSerializer.parse(json["content"]),
      type: json["type"] ?? "TrinoInternal",
    };
  },

  serialize(value: UpdateDataDockRequestKindTrinoInternalVariant): any {
    return {
      ...extraProperties(value, ["content", "type"]),
      content: TrinoInternalConfigSerializer.serialize(value.content),
      type: value.type ?? "TrinoInternal",
    };
  },
};
