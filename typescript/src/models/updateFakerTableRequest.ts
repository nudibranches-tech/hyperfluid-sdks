// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type FakerTableFields, FakerTableFieldsSerializer } from "./fakerTableFields.js";

export interface UpdateFakerTableRequest {
  fields: FakerTableFields[];
}

/** Converts `UpdateFakerTableRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateFakerTableRequestSerializer = {
  parse(json: any, path = "$"): UpdateFakerTableRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["fields"]),
      fields: decodeList(
        json["fields"],
        path,
        "fields",
        (item: any, p: string, i: number) =>
          FakerTableFieldsSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: UpdateFakerTableRequest): any {
    return {
      ...extraProperties(value, ["fields"]),
      fields: value.fields.map((item: any) => FakerTableFieldsSerializer.serialize(item)),
    };
  },
};
