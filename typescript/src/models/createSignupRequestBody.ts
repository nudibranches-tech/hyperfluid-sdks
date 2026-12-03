// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * The answers of the public signup form, checked against the signup page
 * settings: a required field must be answered, an optional one may be left
 * out, and a hidden one is ignored.
 */
export interface CreateSignupRequestBody {
  email: string;
  /** The `key` of one of the "trial use" options the settings offer. */
  intendedUse?: string | null | undefined;
  /**
   * Required (at most 128 characters) when the chosen requester kind asks
   * for an organization name; ignored otherwise.
   */
  organizationName?: string | null | undefined;
  /** The `key` of one of the size options the signup page settings offer. */
  requestedSize: string;
  /** The `key` of one of the "signing up as" options the settings offer. */
  requesterKind?: string | null | undefined;
  /** At most 2000 characters. */
  useCase?: string | null | undefined;
}

/** Converts `CreateSignupRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateSignupRequestBodySerializer = {
  parse(json: any, path = "$"): CreateSignupRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "email",
        "intended_use",
        "organization_name",
        "requested_size",
        "requester_kind",
        "use_case",
      ]),
      email: decodeString(json["email"], path, "email"),
      intendedUse:
        json["intended_use"] != null
          ? decodeString(json["intended_use"], path, "intended_use")
          : json["intended_use"],
      organizationName:
        json["organization_name"] != null
          ? decodeString(json["organization_name"], path, "organization_name")
          : json["organization_name"],
      requestedSize: decodeString(json["requested_size"], path, "requested_size"),
      requesterKind:
        json["requester_kind"] != null
          ? decodeString(json["requester_kind"], path, "requester_kind")
          : json["requester_kind"],
      useCase:
        json["use_case"] != null
          ? decodeString(json["use_case"], path, "use_case")
          : json["use_case"],
    };
  },

  serialize(value: CreateSignupRequestBody): any {
    return {
      ...extraProperties(value, [
        "email",
        "intendedUse",
        "organizationName",
        "requestedSize",
        "requesterKind",
        "useCase",
      ]),
      email: value.email,
      intended_use: value.intendedUse,
      organization_name: value.organizationName,
      requested_size: value.requestedSize,
      requester_kind: value.requesterKind,
      use_case: value.useCase,
    };
  },
};
