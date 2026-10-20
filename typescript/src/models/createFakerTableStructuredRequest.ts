// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type FakerTableFields, FakerTableFieldsSerializer } from "./fakerTableFields.js";

export interface CreateFakerTableStructuredRequest {
  fields: FakerTableFields[];
  tableName: string;
}

/** Converts `CreateFakerTableStructuredRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateFakerTableStructuredRequestSerializer = {
  parse(json: any, path = "$"): CreateFakerTableStructuredRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["fields", "table_name"]),
      fields: decodeList(
        json["fields"],
        path,
        "fields",
        (item: any, p: string, i: number) =>
          FakerTableFieldsSerializer.parse(item, decodePath(p, i))
      ),
      tableName: decodeString(json["table_name"], path, "table_name"),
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
