// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * `POST …/environments/{kind}/decommission` and `…/data/delete`: the confirmation the person
 * typed, `<product slug>/<environment>`.
 */
export interface ConfirmRequest {
  confirm: string;
}

/** Converts `ConfirmRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const ConfirmRequestSerializer = {
  parse(json: any, path = "$"): ConfirmRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["confirm"]),
      confirm: decodeString(json["confirm"], path, "confirm"),
    };
  },

  serialize(value: ConfirmRequest): any {
    return {
      ...extraProperties(value, ["confirm"]),
      confirm: value.confirm,
    };
  },
};
