// this file is @generated
import { extraProperties } from "../json.js";

export interface CreateInvitationRequest {
  email: string;
  roleId?: string | null | undefined;
}

/** Converts `CreateInvitationRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateInvitationRequestSerializer = {
  parse(json: any): CreateInvitationRequest {
    return {
      ...extraProperties(json, ["email", "role_id"]),
      email: json["email"],
      roleId: json["role_id"],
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
