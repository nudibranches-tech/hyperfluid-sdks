// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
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
  parse(json: any, path = "$"): ProposedObjectType {
    decodeObject(json, path);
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
      apiName: decodeString(json["api_name"], path, "api_name"),
      backingTable: decodeString(json["backing_table"], path, "backing_table"),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      displayName: decodeString(json["display_name"], path, "display_name"),
      pluralDisplayName:
        json["plural_display_name"] != null
          ? decodeString(json["plural_display_name"], path, "plural_display_name")
          : json["plural_display_name"],
      primaryKeyColumn: decodeString(
        json["primary_key_column"],
        path,
        "primary_key_column"
      ),
      properties: decodeList(
        json["properties"],
        path,
        "properties",
        (item: any, p: string, i: number) =>
          ProposedPropertySerializer.parse(item, decodePath(p, i))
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
