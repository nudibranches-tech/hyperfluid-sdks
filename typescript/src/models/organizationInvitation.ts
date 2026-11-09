// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type InvitationDelivery,
  InvitationDeliverySerializer,
} from "./invitationDelivery.js";
/**
 * An invitation row as returned to API callers.
 *
 * The token itself is deliberately absent: only its SHA-256 hash is persisted
 * (`token_hash`), and the raw token only ever leaves the console once, by
 * email or in the response that generated a link. This keeps the
 * org-viewer-gated list endpoint from ever exposing a usable token.
 */
export interface OrganizationInvitation {
  createdAt: Date;
  delivery?: (InvitationDelivery | (string & {})) | undefined;
  email: string;
  expiresAt: Date;
  id: string;
  /**
   * `None` for owner-bootstrap invitations sent by the platform cockpit,
   * whose admins are not console users.
   */
  invitedBy?: string | null | undefined;
  /** When a shareable link was last generated for this invitation. */
  linkGeneratedAt?: Date | null | undefined;
  /**
   * Who last generated a shareable link: the console user's email, or the
   * platform label for owner invitations (the admin is logged by the cockpit).
   */
  linkGeneratedBy?: string | null | undefined;
  organizationId: string;
  respondedAt?: Date | null | undefined;
  roleId?: string | null | undefined;
  status: string;
}

/** Converts `OrganizationInvitation` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrganizationInvitationSerializer = {
  parse(json: any, path = "$"): OrganizationInvitation {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "created_at",
        "delivery",
        "email",
        "expires_at",
        "id",
        "invited_by",
        "link_generated_at",
        "link_generated_by",
        "organization_id",
        "responded_at",
        "role_id",
        "status",
      ]),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      delivery:
        json["delivery"] != null
          ? InvitationDeliverySerializer.parse(
              json["delivery"],
              decodePath(path, "delivery")
            )
          : undefined,
      email: decodeString(json["email"], path, "email"),
      expiresAt: decodeDateTime(json["expires_at"], path, "expires_at"),
      id: decodeString(json["id"], path, "id"),
      invitedBy:
        json["invited_by"] != null
          ? decodeString(json["invited_by"], path, "invited_by")
          : json["invited_by"],
      linkGeneratedAt:
        json["link_generated_at"] != null
          ? decodeDateTime(json["link_generated_at"], path, "link_generated_at")
          : json["link_generated_at"],
      linkGeneratedBy:
        json["link_generated_by"] != null
          ? decodeString(json["link_generated_by"], path, "link_generated_by")
          : json["link_generated_by"],
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      respondedAt:
        json["responded_at"] != null
          ? decodeDateTime(json["responded_at"], path, "responded_at")
          : json["responded_at"],
      roleId:
        json["role_id"] != null
          ? decodeString(json["role_id"], path, "role_id")
          : json["role_id"],
      status: decodeString(json["status"], path, "status"),
    };
  },

  serialize(value: OrganizationInvitation): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "delivery",
        "email",
        "expiresAt",
        "id",
        "invitedBy",
        "linkGeneratedAt",
        "linkGeneratedBy",
        "organizationId",
        "respondedAt",
        "roleId",
        "status",
      ]),
      created_at: value.createdAt,
      delivery:
        value.delivery != null
          ? InvitationDeliverySerializer.serialize(value.delivery)
          : undefined,
      email: value.email,
      expires_at: value.expiresAt,
      id: value.id,
      invited_by: value.invitedBy,
      link_generated_at: value.linkGeneratedAt,
      link_generated_by: value.linkGeneratedBy,
      organization_id: value.organizationId,
      responded_at: value.respondedAt,
      role_id: value.roleId,
      status: value.status,
    };
  },
};
