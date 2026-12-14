// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type DataNoteCode, DataNoteCodeSerializer } from "./dataNoteCode.js";
/**
 * One consequence of a pin for the environment's data or runtime. A Spec note
 * names an entity (and a field or state); `app_missing` and `will_reset` name
 * `app` or `runtime`.
 */
export interface DataNote {
  code: DataNoteCode | (string & {});
  entity: string;
  field?: string | null | undefined;
  state?: string | null | undefined;
}

/** Converts `DataNote` values from (`parse`) and to (`serialize`) their JSON form. */
export const DataNoteSerializer = {
  parse(json: any, path = "$"): DataNote {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["code", "entity", "field", "state"]),
      code: DataNoteCodeSerializer.parse(json["code"], decodePath(path, "code")),
      entity: decodeString(json["entity"], path, "entity"),
      field:
        json["field"] != null
          ? decodeString(json["field"], path, "field")
          : json["field"],
      state:
        json["state"] != null
          ? decodeString(json["state"], path, "state")
          : json["state"],
    };
  },

  serialize(value: DataNote): any {
    return {
      ...extraProperties(value, ["code", "entity", "field", "state"]),
      code: DataNoteCodeSerializer.serialize(value.code),
      entity: value.entity,
      field: value.field,
      state: value.state,
    };
  },
};
