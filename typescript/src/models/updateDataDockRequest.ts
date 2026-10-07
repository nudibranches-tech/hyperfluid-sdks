// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): UpdateDataDockRequest {
    return {
      ...extraProperties(json, ["description", "kind", "refresh_interval"]),
      description: json["description"],
      kind:
        json["kind"] != null
          ? UpdateDataDockRequestKindSerializer.parse(json["kind"])
          : json["kind"],
      refreshInterval: json["refresh_interval"],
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
