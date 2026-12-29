// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface EgressAttacherDto {
  kind: string;
  name: string;
}

/** Converts `EgressAttacherDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const EgressAttacherDtoSerializer = {
  parse(json: any, path = "$"): EgressAttacherDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "name"]),
      kind: decodeString(json["kind"], path, "kind"),
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: EgressAttacherDto): any {
    return {
      ...extraProperties(value, ["kind", "name"]),
      kind: value.kind,
      name: value.name,
    };
  },
};
