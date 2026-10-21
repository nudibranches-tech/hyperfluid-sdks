// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface CreateSignupRequestResponse {
  id: string;
}

/** Converts `CreateSignupRequestResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateSignupRequestResponseSerializer = {
  parse(json: any, path = "$"): CreateSignupRequestResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id"]),
      id: decodeString(json["id"], path, "id"),
    };
  },

  serialize(value: CreateSignupRequestResponse): any {
    return {
      ...extraProperties(value, ["id"]),
      id: value.id,
    };
  },
};
