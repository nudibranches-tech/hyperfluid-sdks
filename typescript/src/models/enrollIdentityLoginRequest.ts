// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject } from "../decode.js";
/** Nothing to say: who enrols and under which name come from the token. */
export interface EnrollIdentityLoginRequest {}

/** Converts `EnrollIdentityLoginRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const EnrollIdentityLoginRequestSerializer = {
  parse(json: any, path = "$"): EnrollIdentityLoginRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, []),
    };
  },

  serialize(value: EnrollIdentityLoginRequest): any {
    return {
      ...extraProperties(value, []),
    };
  },
};
