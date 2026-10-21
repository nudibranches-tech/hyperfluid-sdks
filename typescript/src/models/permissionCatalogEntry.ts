// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** A row of the permission catalog, as exposed to the management UI. */
export interface PermissionCatalogEntry {
  action: string;
  description?: string | null | undefined;
  id: string;
  /** `<resource_type>:<action>`, e.g. `secret:create`. */
  key: string;
  resourceType: string;
}

/** Converts `PermissionCatalogEntry` values from (`parse`) and to (`serialize`) their JSON form. */
export const PermissionCatalogEntrySerializer = {
  parse(json: any, path = "$"): PermissionCatalogEntry {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["action", "description", "id", "key", "resource_type"]),
      action: decodeString(json["action"], path, "action"),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      id: decodeString(json["id"], path, "id"),
      key: decodeString(json["key"], path, "key"),
      resourceType: decodeString(json["resource_type"], path, "resource_type"),
    };
  },

  serialize(value: PermissionCatalogEntry): any {
    return {
      ...extraProperties(value, ["action", "description", "id", "key", "resourceType"]),
      action: value.action,
      description: value.description,
      id: value.id,
      key: value.key,
      resource_type: value.resourceType,
    };
  },
};
