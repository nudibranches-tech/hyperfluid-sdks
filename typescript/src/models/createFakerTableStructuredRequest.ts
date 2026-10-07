// this file is @generated
import { extraProperties } from "../json.js";
import { type FakerTableFields, FakerTableFieldsSerializer } from "./fakerTableFields.js";

export interface CreateFakerTableStructuredRequest {
  fields: FakerTableFields[];
  tableName: string;
}

/** Converts `CreateFakerTableStructuredRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateFakerTableStructuredRequestSerializer = {
  parse(json: any): CreateFakerTableStructuredRequest {
    return {
      ...extraProperties(json, ["fields", "table_name"]),
      fields: json["fields"].map((item: any) => FakerTableFieldsSerializer.parse(item)),
      tableName: json["table_name"],
    };
  },

  serialize(value: CreateFakerTableStructuredRequest): any {
    return {
      ...extraProperties(value, ["fields", "tableName"]),
      fields: value.fields.map((item: any) => FakerTableFieldsSerializer.serialize(item)),
      table_name: value.tableName,
    };
  },
};
