// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): PermissionCatalogEntry {
    return {
      ...extraProperties(json, ["action", "description", "id", "key", "resource_type"]),
      action: json["action"],
      description: json["description"],
      id: json["id"],
      key: json["key"],
      resourceType: json["resource_type"],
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
