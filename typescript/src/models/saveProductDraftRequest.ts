// this file is @generated
import { extraProperties } from "../json.js";
import { decodeMap, decodeObject, decodeString } from "../decode.js";
/** What the workshop saves: the name it is listed by and its whole state. */
export interface SaveProductDraftRequest {
  /** The workshop's state, as the console writes it: a JSON object, at most 256 KiB. */
  form: { [key: string]: unknown };
  /**
   * What the draft is listed by: the app's name once the Builder found one, else the need as
   * the person wrote it. Empty while there is none.
   */
  name?: string | undefined;
}

/** Converts `SaveProductDraftRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const SaveProductDraftRequestSerializer = {
  parse(json: any, path = "$"): SaveProductDraftRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["form", "name"]),
      form: decodeMap(json["form"], path, "form", (entry: any) => entry),
      name: json["name"] != null ? decodeString(json["name"], path, "name") : undefined,
    };
  },

  serialize(value: SaveProductDraftRequest): any {
    return {
      ...extraProperties(value, ["form", "name"]),
      form: value.form,
      name: value.name,
    };
  },
};
