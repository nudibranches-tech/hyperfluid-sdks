// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface CreateObjectTypeRequest {
  apiName: string;
  backingCatalog?: string | null | undefined;
  backingSchema?: string | null | undefined;
  backingTable?: string | null | undefined;
  color?: string | null | undefined;
  dataDockId?: string | null | undefined;
  description?: string | null | undefined;
  displayName: string;
  icon?: string | null | undefined;
  pluralDisplayName?: string | null | undefined;
  primaryKeyColumn?: string | null | undefined;
}

/** Converts `CreateObjectTypeRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateObjectTypeRequestSerializer = {
  parse(json: any, path = "$"): CreateObjectTypeRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "api_name",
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
      apiName: decodeString(json["api_name"], path, "api_name"),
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
      displayName: decodeString(json["display_name"], path, "display_name"),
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

  serialize(value: CreateObjectTypeRequest): any {
    return {
      ...extraProperties(value, [
        "apiName",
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
      api_name: value.apiName,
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
