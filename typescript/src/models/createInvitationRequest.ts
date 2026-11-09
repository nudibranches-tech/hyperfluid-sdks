// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type InvitationDelivery,
  InvitationDeliverySerializer,
} from "./invitationDelivery.js";

export interface CreateInvitationRequest {
  delivery?: InvitationDelivery | undefined;
  email: string;
  roleId?: string | null | undefined;
}

/** Converts `CreateInvitationRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateInvitationRequestSerializer = {
  parse(json: any, path = "$"): CreateInvitationRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["delivery", "email", "role_id"]),
      delivery:
        json["delivery"] != null
          ? InvitationDeliverySerializer.parse(
              json["delivery"],
              decodePath(path, "delivery")
            )
          : undefined,
      email: decodeString(json["email"], path, "email"),
      roleId:
        json["role_id"] != null
          ? decodeString(json["role_id"], path, "role_id")
          : json["role_id"],
    };
  },

  serialize(value: CreateInvitationRequest): any {
    return {
      ...extraProperties(value, ["delivery", "email", "roleId"]),
      delivery:
        value.delivery != null
          ? InvitationDeliverySerializer.serialize(value.delivery)
          : undefined,
      email: value.email,
      role_id: value.roleId,
    };
  },
};
