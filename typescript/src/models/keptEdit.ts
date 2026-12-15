// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface KeptEdit {
  /** The item as the person rewrote it ("Edit"); absent, as the Builder wrote it. */
  body?: unknown | undefined;
  /** The proposed edit (`p1`, `p2`…). */
  id: string;
}

/** Converts `KeptEdit` values from (`parse`) and to (`serialize`) their JSON form. */
export const KeptEditSerializer = {
  parse(json: any, path = "$"): KeptEdit {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["body", "id"]),
      body: json["body"],
      id: decodeString(json["id"], path, "id"),
    };
  },

  serialize(value: KeptEdit): any {
    return {
      ...extraProperties(value, ["body", "id"]),
      body: value.body,
      id: value.id,
    };
  },
};
