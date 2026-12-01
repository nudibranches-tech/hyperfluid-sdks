// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath } from "../decode.js";
import { type CustomLimitField, CustomLimitFieldSerializer } from "./customLimitField.js";
/** A higher value for one limit of the organization's plan. */
export interface QuotaRequest {
  field: CustomLimitField;
  /** The value asked for, at least 1 and within the width of the field. */
  requested: number;
}

/** Converts `QuotaRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const QuotaRequestSerializer = {
  parse(json: any, path = "$"): QuotaRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["field", "requested"]),
      field: CustomLimitFieldSerializer.parse(json["field"], decodePath(path, "field")),
      requested: decodeInteger(json["requested"], path, "requested"),
    };
  },

  serialize(value: QuotaRequest): any {
    return {
      ...extraProperties(value, ["field", "requested"]),
      field: CustomLimitFieldSerializer.serialize(value.field),
      requested: value.requested,
    };
  },
};
