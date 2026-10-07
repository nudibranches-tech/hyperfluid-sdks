// this file is @generated
import { extraProperties } from "../json.js";

export interface CreatePropertyDefinitionRequest {
  apiName: string;
  dataType: string;
  description?: string | null | undefined;
  displayName: string;
  isPrimaryKey?: boolean | undefined;
  isTitle?: boolean | undefined;
  sourceColumn?: string | null | undefined;
}

/** Converts `CreatePropertyDefinitionRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreatePropertyDefinitionRequestSerializer = {
  parse(json: any): CreatePropertyDefinitionRequest {
    return {
      ...extraProperties(json, [
        "api_name",
        "data_type",
        "description",
        "display_name",
        "is_primary_key",
        "is_title",
        "source_column",
      ]),
      apiName: json["api_name"],
      dataType: json["data_type"],
      description: json["description"],
      displayName: json["display_name"],
      isPrimaryKey: json["is_primary_key"],
      isTitle: json["is_title"],
      sourceColumn: json["source_column"],
    };
  },

  serialize(value: CreatePropertyDefinitionRequest): any {
    return {
      ...extraProperties(value, [
        "apiName",
        "dataType",
        "description",
        "displayName",
        "isPrimaryKey",
        "isTitle",
        "sourceColumn",
      ]),
      api_name: value.apiName,
      data_type: value.dataType,
      description: value.description,
      display_name: value.displayName,
      is_primary_key: value.isPrimaryKey,
      is_title: value.isTitle,
      source_column: value.sourceColumn,
    };
  },
};
