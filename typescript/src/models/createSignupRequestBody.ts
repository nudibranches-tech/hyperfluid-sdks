// this file is @generated
import { extraProperties } from "../json.js";
import { type IntendedUse, IntendedUseSerializer } from "./intendedUse.js";
import { type RequestedSize, RequestedSizeSerializer } from "./requestedSize.js";
import { type RequesterKind, RequesterKindSerializer } from "./requesterKind.js";

export interface CreateSignupRequestBody {
  email: string;
  intendedUse: IntendedUse;
  /**
   * Company/institution name; expected (but not strictly required) when
   * `requester_kind` isn't `personal`.
   */
  organizationName?: string | null | undefined;
  requestedSize: RequestedSize;
  requesterKind: RequesterKind;
  useCase: string;
}

/** Converts `CreateSignupRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateSignupRequestBodySerializer = {
  parse(json: any): CreateSignupRequestBody {
    return {
      ...extraProperties(json, [
        "email",
        "intended_use",
        "organization_name",
        "requested_size",
        "requester_kind",
        "use_case",
      ]),
      email: json["email"],
      intendedUse: IntendedUseSerializer.parse(json["intended_use"]),
      organizationName: json["organization_name"],
      requestedSize: RequestedSizeSerializer.parse(json["requested_size"]),
      requesterKind: RequesterKindSerializer.parse(json["requester_kind"]),
      useCase: json["use_case"],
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
      intended_use: IntendedUseSerializer.serialize(value.intendedUse),
      organization_name: value.organizationName,
      requested_size: RequestedSizeSerializer.serialize(value.requestedSize),
      requester_kind: RequesterKindSerializer.serialize(value.requesterKind),
      use_case: value.useCase,
    };
  },
};
