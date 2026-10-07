// this file is @generated
import { extraProperties } from "../json.js";

export interface CreateSignupRequestResponse {
  id: string;
}

/** Converts `CreateSignupRequestResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateSignupRequestResponseSerializer = {
  parse(json: any): CreateSignupRequestResponse {
    return {
      ...extraProperties(json, ["id"]),
      id: json["id"],
    };
  },

  serialize(value: CreateSignupRequestResponse): any {
    return {
      ...extraProperties(value, ["id"]),
      id: value.id,
    };
  },
};
