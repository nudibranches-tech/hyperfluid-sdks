// this file is @generated
import { extraProperties } from "../json.js";
import { type ProposedProperty, ProposedPropertySerializer } from "./proposedProperty.js";
/**
 * One proposed [`ObjectType`], ungrounded (no `id`/`organization_id` — those
 * only exist once `apply_proposal` persists it).
 */
export interface ProposedObjectType {
  apiName: string;
  backingTable: string;
  description?: string | null | undefined;
  displayName: string;
  pluralDisplayName?: string | null | undefined;
  primaryKeyColumn: string;
  properties: ProposedProperty[];
}

/** Converts `ProposedObjectType` values from (`parse`) and to (`serialize`) their JSON form. */
export const ProposedObjectTypeSerializer = {
  parse(json: any): ProposedObjectType {
    return {
      ...extraProperties(json, [
        "api_name",
        "backing_table",
        "description",
        "display_name",
        "plural_display_name",
        "primary_key_column",
        "properties",
      ]),
      apiName: json["api_name"],
      backingTable: json["backing_table"],
      description: json["description"],
      displayName: json["display_name"],
      pluralDisplayName: json["plural_display_name"],
      primaryKeyColumn: json["primary_key_column"],
      properties: json["properties"].map((item: any) =>
        ProposedPropertySerializer.parse(item)
      ),
    };
  },

  serialize(value: ProposedObjectType): any {
    return {
      ...extraProperties(value, [
        "apiName",
        "backingTable",
        "description",
        "displayName",
        "pluralDisplayName",
        "primaryKeyColumn",
        "properties",
      ]),
      api_name: value.apiName,
      backing_table: value.backingTable,
      description: value.description,
      display_name: value.displayName,
      plural_display_name: value.pluralDisplayName,
      primary_key_column: value.primaryKeyColumn,
      properties: value.properties.map((item: any) =>
        ProposedPropertySerializer.serialize(item)
      ),
    };
  },
};
