// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type StyleLogoView, StyleLogoViewSerializer } from "./styleLogoView.js";
import { type StyleValues, StyleValuesSerializer } from "./styleValues.js";
/** The draft: what the editors are working on. */
export interface StyleDraft {
  logo?: StyleLogoView | null | undefined;
  revision: number;
  updatedAt: Date;
  updatedBy: string;
  values: StyleValues;
}

/** Converts `StyleDraft` values from (`parse`) and to (`serialize`) their JSON form. */
export const StyleDraftSerializer = {
  parse(json: any, path = "$"): StyleDraft {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "logo",
        "revision",
        "updated_at",
        "updated_by",
        "values",
      ]),
      logo:
        json["logo"] != null
          ? StyleLogoViewSerializer.parse(json["logo"], decodePath(path, "logo"))
          : json["logo"],
      revision: decodeInteger(json["revision"], path, "revision"),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
      updatedBy: decodeString(json["updated_by"], path, "updated_by"),
      values: StyleValuesSerializer.parse(json["values"], decodePath(path, "values")),
    };
  },

  serialize(value: StyleDraft): any {
    return {
      ...extraProperties(value, ["logo", "revision", "updatedAt", "updatedBy", "values"]),
      logo:
        value.logo != null ? StyleLogoViewSerializer.serialize(value.logo) : value.logo,
      revision: value.revision,
      updated_at: value.updatedAt,
      updated_by: value.updatedBy,
      values: StyleValuesSerializer.serialize(value.values),
    };
  },
};
