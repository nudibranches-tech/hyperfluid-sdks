// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type UpdateDataDockRequestKind,
  UpdateDataDockRequestKindSerializer,
} from "./updateDataDockRequestKind.js";

export interface UpdateDataDockRequest {
  description?: string | null | undefined;
  kind?: UpdateDataDockRequestKind | null | undefined;
  refreshInterval?: number | null | undefined;
}

/** Converts `UpdateDataDockRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateDataDockRequestSerializer = {
  parse(json: any, path = "$"): UpdateDataDockRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["description", "kind", "refresh_interval"]),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      kind:
        json["kind"] != null
          ? UpdateDataDockRequestKindSerializer.parse(
              json["kind"],
              decodePath(path, "kind")
            )
          : json["kind"],
      refreshInterval:
        json["refresh_interval"] != null
          ? decodeInteger(json["refresh_interval"], path, "refresh_interval")
          : json["refresh_interval"],
    };
  },

  serialize(value: UpdateDataDockRequest): any {
    return {
      ...extraProperties(value, ["description", "kind", "refreshInterval"]),
      description: value.description,
      kind:
        value.kind != null
          ? UpdateDataDockRequestKindSerializer.serialize(value.kind)
          : value.kind,
      refresh_interval: value.refreshInterval,
    };
  },
};
