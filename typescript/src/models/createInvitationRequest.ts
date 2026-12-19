// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type InvitationAccessRequest,
  InvitationAccessRequestSerializer,
} from "./invitationAccessRequest.js";
import {
  type InvitationDelivery,
  InvitationDeliverySerializer,
} from "./invitationDelivery.js";

export interface CreateInvitationRequest {
  access?: InvitationAccessRequest | null | undefined;
  delivery?: InvitationDelivery | undefined;
  email: string;
  /**
   * Deprecated, sent only when `access` is absent: the one organization-wide role of the
   * previous format, or the default role when empty. With `access` it is a 422.
   */
  roleId?: string | null | undefined;
}

/** Converts `CreateInvitationRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateInvitationRequestSerializer = {
  parse(json: any, path = "$"): CreateInvitationRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["access", "delivery", "email", "role_id"]),
      access:
        json["access"] != null
          ? InvitationAccessRequestSerializer.parse(
              json["access"],
              decodePath(path, "access")
            )
          : json["access"],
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
      ...extraProperties(value, ["access", "delivery", "email", "roleId"]),
      access:
        value.access != null
          ? InvitationAccessRequestSerializer.serialize(value.access)
          : value.access,
      delivery:
        value.delivery != null
          ? InvitationDeliverySerializer.serialize(value.delivery)
          : undefined,
      email: value.email,
      role_id: value.roleId,
    };
  },
};
