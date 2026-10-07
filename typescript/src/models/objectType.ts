// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
/**
 * A class of business entity (Customer, Invoice, Flight...), optionally
 * grounded to one Iceberg table (`backing_*`, all nullable — a type can be
 * authored as a pure concept first).
 */
export interface ObjectType {
  /**
   * Stable machine name, unique per org — the identity consumers/SDKs bind
   * to. Immutable after creation (mirrors why `Label.key`/`value` are
   * mutable but an Object Type's `api_name` is not: renaming it would
   * break every Link Type and external SDK reference to it).
   */
  apiName: string;
  backingCatalog?: string | null | undefined;
  backingSchema?: string | null | undefined;
  backingTable?: string | null | undefined;
  color?: string | null | undefined;
  createdAt: Date;
  creatorId: string;
  dataDockId?: string | null | undefined;
  description?: string | null | undefined;
  displayName: string;
  icon?: string | null | undefined;
  id: string;
  organizationId: string;
  pluralDisplayName?: string | null | undefined;
  primaryKeyColumn?: string | null | undefined;
  updatedAt: Date;
}

/** Converts `ObjectType` values from (`parse`) and to (`serialize`) their JSON form. */
export const ObjectTypeSerializer = {
  parse(json: any): ObjectType {
    return {
      ...extraProperties(json, [
        "api_name",
        "backing_catalog",
        "backing_schema",
        "backing_table",
        "color",
        "created_at",
        "creator_id",
        "data_dock_id",
        "description",
        "display_name",
        "icon",
        "id",
        "organization_id",
        "plural_display_name",
        "primary_key_column",
        "updated_at",
      ]),
      apiName: json["api_name"],
      backingCatalog: json["backing_catalog"],
      backingSchema: json["backing_schema"],
      backingTable: json["backing_table"],
      color: json["color"],
      createdAt: parseDateTime(json["created_at"]),
      creatorId: json["creator_id"],
      dataDockId: json["data_dock_id"],
      description: json["description"],
      displayName: json["display_name"],
      icon: json["icon"],
      id: json["id"],
      organizationId: json["organization_id"],
      pluralDisplayName: json["plural_display_name"],
      primaryKeyColumn: json["primary_key_column"],
      updatedAt: parseDateTime(json["updated_at"]),
    };
  },

  serialize(value: ObjectType): any {
    return {
      ...extraProperties(value, [
        "apiName",
        "backingCatalog",
        "backingSchema",
        "backingTable",
        "color",
        "createdAt",
        "creatorId",
        "dataDockId",
        "description",
        "displayName",
        "icon",
        "id",
        "organizationId",
        "pluralDisplayName",
        "primaryKeyColumn",
        "updatedAt",
      ]),
      api_name: value.apiName,
      backing_catalog: value.backingCatalog,
      backing_schema: value.backingSchema,
      backing_table: value.backingTable,
      color: value.color,
      created_at: value.createdAt,
      creator_id: value.creatorId,
      data_dock_id: value.dataDockId,
      description: value.description,
      display_name: value.displayName,
      icon: value.icon,
      id: value.id,
      organization_id: value.organizationId,
      plural_display_name: value.pluralDisplayName,
      primary_key_column: value.primaryKeyColumn,
      updated_at: value.updatedAt,
    };
  },
};
