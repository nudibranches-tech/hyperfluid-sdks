// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface CreateDomainVerificationRequestBody {
  /**
   * Apex domain to verify ownership of, e.g. `acme.com`. Must be a lowercase
   * fully-qualified domain name; immutable after creation.
   */
  apex: string;
}

/** Converts `CreateDomainVerificationRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateDomainVerificationRequestBodySerializer = {
  parse(json: any, path = "$"): CreateDomainVerificationRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["apex"]),
      apex: decodeString(json["apex"], path, "apex"),
    };
  },

  serialize(value: CreateDomainVerificationRequestBody): any {
    return {
      ...extraProperties(value, ["apex"]),
      apex: value.apex,
    };
  },
};
