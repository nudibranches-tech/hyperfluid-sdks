// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type FlinkSavepointFormatDto,
  FlinkSavepointFormatDtoSerializer,
} from "./flinkSavepointFormatDto.js";

export interface TriggerFlinkHfSavepointRequest {
  format?: FlinkSavepointFormatDto | null | undefined;
  /** A label for the savepoint, at most 63 characters. */
  name?: string | null | undefined;
}

/** Converts `TriggerFlinkHfSavepointRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const TriggerFlinkHfSavepointRequestSerializer = {
  parse(json: any, path = "$"): TriggerFlinkHfSavepointRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["format", "name"]),
      format:
        json["format"] != null
          ? FlinkSavepointFormatDtoSerializer.parse(
              json["format"],
              decodePath(path, "format")
            )
          : json["format"],
      name:
        json["name"] != null ? decodeString(json["name"], path, "name") : json["name"],
    };
  },

  serialize(value: TriggerFlinkHfSavepointRequest): any {
    return {
      ...extraProperties(value, ["format", "name"]),
      format:
        value.format != null
          ? FlinkSavepointFormatDtoSerializer.serialize(value.format)
          : value.format,
      name: value.name,
    };
  },
};
