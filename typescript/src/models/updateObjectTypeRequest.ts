// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * `api_name` is deliberately absent — see [`ObjectType::api_name`].
 *
 * PATCH semantics are COALESCE-based: a field that is absent (or `null`) in
 * the request body is left unchanged, and a nullable column can therefore
 * NOT be cleared back to `NULL` via PATCH — grounding
 * (`data_dock_id`/`backing_*`/`primary_key_column`) is effectively one-way
 * for now (ungrounding would be delete+recreate).
 */
export interface UpdateObjectTypeRequest {
  backingCatalog?: string | null | undefined;
  backingSchema?: string | null | undefined;
  backingTable?: string | null | undefined;
  color?: string | null | undefined;
  dataDockId?: string | null | undefined;
  description?: string | null | undefined;
  displayName?: string | null | undefined;
  icon?: string | null | undefined;
  pluralDisplayName?: string | null | undefined;
  primaryKeyColumn?: string | null | undefined;
}

/** Converts `UpdateObjectTypeRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateObjectTypeRequestSerializer = {
  parse(json: any, path = "$"): UpdateObjectTypeRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "backing_catalog",
        "backing_schema",
        "backing_table",
        "color",
        "data_dock_id",
        "description",
        "display_name",
        "icon",
        "plural_display_name",
        "primary_key_column",
      ]),
      backingCatalog:
        json["backing_catalog"] != null
          ? decodeString(json["backing_catalog"], path, "backing_catalog")
          : json["backing_catalog"],
      backingSchema:
        json["backing_schema"] != null
          ? decodeString(json["backing_schema"], path, "backing_schema")
          : json["backing_schema"],
      backingTable:
        json["backing_table"] != null
          ? decodeString(json["backing_table"], path, "backing_table")
          : json["backing_table"],
      color:
        json["color"] != null
          ? decodeString(json["color"], path, "color")
          : json["color"],
      dataDockId:
        json["data_dock_id"] != null
          ? decodeString(json["data_dock_id"], path, "data_dock_id")
          : json["data_dock_id"],
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      displayName:
        json["display_name"] != null
          ? decodeString(json["display_name"], path, "display_name")
          : json["display_name"],
      icon:
        json["icon"] != null ? decodeString(json["icon"], path, "icon") : json["icon"],
      pluralDisplayName:
        json["plural_display_name"] != null
          ? decodeString(json["plural_display_name"], path, "plural_display_name")
          : json["plural_display_name"],
      primaryKeyColumn:
        json["primary_key_column"] != null
          ? decodeString(json["primary_key_column"], path, "primary_key_column")
          : json["primary_key_column"],
    };
  },

  serialize(value: UpdateObjectTypeRequest): any {
    return {
      ...extraProperties(value, [
        "backingCatalog",
        "backingSchema",
        "backingTable",
        "color",
        "dataDockId",
        "description",
        "displayName",
        "icon",
        "pluralDisplayName",
        "primaryKeyColumn",
      ]),
      backing_catalog: value.backingCatalog,
      backing_schema: value.backingSchema,
      backing_table: value.backingTable,
      color: value.color,
      data_dock_id: value.dataDockId,
      description: value.description,
      display_name: value.displayName,
      icon: value.icon,
      plural_display_name: value.pluralDisplayName,
      primary_key_column: value.primaryKeyColumn,
    };
  },
};
