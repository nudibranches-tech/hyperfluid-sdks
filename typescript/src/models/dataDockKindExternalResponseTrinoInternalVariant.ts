// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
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
  parse(json: any, path = "$"): DataDockKindExternalResponseTrinoInternalVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["content", "type"]),
      content: TrinoInternalConfigResponseSerializer.parse(
        json["content"],
        decodePath(path, "content")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "TrinoInternal")
          : "TrinoInternal",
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
