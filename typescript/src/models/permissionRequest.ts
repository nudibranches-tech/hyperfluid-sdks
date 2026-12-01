// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import { type PermissionTarget, PermissionTargetSerializer } from "./permissionTarget.js";

export interface PermissionRequest {
  /**
   * Hours the access lasts once applied, 1 to 720; absent means it does not
   * expire. An organization-wide role cannot expire.
   */
  durationHours?: number | null | undefined;
  resourceType?: string | null | undefined;
  /** Pins the access to one resource, as the Access view of that resource does. */
  resourceUuid?: string | null | undefined;
  /**
   * Resource-tree path the access is limited to; absent means the whole
   * organization.
   */
  scopePath?: string | null | undefined;
  target: PermissionTarget;
}

/** Converts `PermissionRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const PermissionRequestSerializer = {
  parse(json: any, path = "$"): PermissionRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "duration_hours",
        "resource_type",
        "resource_uuid",
        "scope_path",
        "target",
      ]),
      durationHours:
        json["duration_hours"] != null
          ? decodeInteger(json["duration_hours"], path, "duration_hours")
          : json["duration_hours"],
      resourceType:
        json["resource_type"] != null
          ? decodeString(json["resource_type"], path, "resource_type")
          : json["resource_type"],
      resourceUuid:
        json["resource_uuid"] != null
          ? decodeString(json["resource_uuid"], path, "resource_uuid")
          : json["resource_uuid"],
      scopePath:
        json["scope_path"] != null
          ? decodeString(json["scope_path"], path, "scope_path")
          : json["scope_path"],
      target: PermissionTargetSerializer.parse(
        json["target"],
        decodePath(path, "target")
      ),
    };
  },

  serialize(value: PermissionRequest): any {
    return {
      ...extraProperties(value, [
        "durationHours",
        "resourceType",
        "resourceUuid",
        "scopePath",
        "target",
      ]),
      duration_hours: value.durationHours,
      resource_type: value.resourceType,
      resource_uuid: value.resourceUuid,
      scope_path: value.scopePath,
      target: PermissionTargetSerializer.serialize(value.target),
    };
  },
};
