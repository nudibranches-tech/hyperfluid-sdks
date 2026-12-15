// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type Field, FieldSerializer } from "./field.js";

export interface Entity {
  fields: Field[];
  id: string;
  label: string;
}

/** Converts `Entity` values from (`parse`) and to (`serialize`) their JSON form. */
export const EntitySerializer = {
  parse(json: any, path = "$"): Entity {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["fields", "id", "label"]),
      fields: decodeList(
        json["fields"],
        path,
        "fields",
        (item: any, p: string, i: number) => FieldSerializer.parse(item, decodePath(p, i))
      ),
      id: decodeString(json["id"], path, "id"),
      label: decodeString(json["label"], path, "label"),
    };
  },

  serialize(value: Entity): any {
    return {
      ...extraProperties(value, ["fields", "id", "label"]),
      fields: value.fields.map((item: any) => FieldSerializer.serialize(item)),
      id: value.id,
      label: value.label,
    };
  },
};
