// this file is @generated
import { extraProperties } from "../json.js";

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
  parse(json: any): CreateObjectTypeRequest {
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
      apiName: json["api_name"],
      backingCatalog: json["backing_catalog"],
      backingSchema: json["backing_schema"],
      backingTable: json["backing_table"],
      color: json["color"],
      dataDockId: json["data_dock_id"],
      description: json["description"],
      displayName: json["display_name"],
      icon: json["icon"],
      pluralDisplayName: json["plural_display_name"],
      primaryKeyColumn: json["primary_key_column"],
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
