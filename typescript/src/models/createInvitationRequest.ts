// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface CreateInvitationRequest {
  email: string;
  roleId?: string | null | undefined;
}

/** Converts `CreateInvitationRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateInvitationRequestSerializer = {
  parse(json: any, path = "$"): CreateInvitationRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["email", "role_id"]),
      email: decodeString(json["email"], path, "email"),
      roleId:
        json["role_id"] != null
          ? decodeString(json["role_id"], path, "role_id")
          : json["role_id"],
    };
  },

  serialize(value: CreateInvitationRequest): any {
    return {
      ...extraProperties(value, ["email", "roleId"]),
      email: value.email,
      role_id: value.roleId,
    };
  },
};
