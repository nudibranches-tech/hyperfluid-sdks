// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type HelmConversionValidationError,
  HelmConversionValidationErrorSerializer,
} from "./helmConversionValidationError.js";

export interface HelmConversionValidationErrors {
  errors: HelmConversionValidationError[];
  total: number;
}

/** Converts `HelmConversionValidationErrors` values from (`parse`) and to (`serialize`) their JSON form. */
export const HelmConversionValidationErrorsSerializer = {
  parse(json: any, path = "$"): HelmConversionValidationErrors {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["errors", "total"]),
      errors: decodeList(
        json["errors"],
        path,
        "errors",
        (item: any, p: string, i: number) =>
          HelmConversionValidationErrorSerializer.parse(item, decodePath(p, i))
      ),
      total: decodeInteger(json["total"], path, "total"),
    };
  },

  serialize(value: HelmConversionValidationErrors): any {
    return {
      ...extraProperties(value, ["errors", "total"]),
      errors: value.errors.map((item: any) =>
        HelmConversionValidationErrorSerializer.serialize(item)
      ),
      total: value.total,
    };
  },
};
