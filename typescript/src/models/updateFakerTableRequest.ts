// this file is @generated
import { extraProperties } from "../json.js";
import { type FakerTableFields, FakerTableFieldsSerializer } from "./fakerTableFields.js";

export interface UpdateFakerTableRequest {
  fields: FakerTableFields[];
}

/** Converts `UpdateFakerTableRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateFakerTableRequestSerializer = {
  parse(json: any): UpdateFakerTableRequest {
    return {
      ...extraProperties(json, ["fields"]),
      fields: json["fields"].map((item: any) => FakerTableFieldsSerializer.parse(item)),
    };
  },

  serialize(value: UpdateFakerTableRequest): any {
    return {
      ...extraProperties(value, ["fields"]),
      fields: value.fields.map((item: any) => FakerTableFieldsSerializer.serialize(item)),
    };
  },
};
