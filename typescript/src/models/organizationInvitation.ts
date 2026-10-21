// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodeString } from "../decode.js";
/**
 * An invitation row as returned to API callers.
 *
 * The token itself is deliberately absent: only its SHA-256 hash is persisted
 * (`token_hash`), and the raw token is delivered to the invitee by email. This
 * keeps the org-viewer-gated list endpoint from ever exposing a usable token.
 */
export interface OrganizationInvitation {
  createdAt: Date;
  email: string;
  expiresAt: Date;
  id: string;
  /**
   * `None` for owner-bootstrap invitations sent by the platform cockpit,
   * whose admins are not console users.
   */
  invitedBy?: string | null | undefined;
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
        "email",
        "expires_at",
        "id",
        "invited_by",
        "organization_id",
        "responded_at",
        "role_id",
        "status",
      ]),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      email: decodeString(json["email"], path, "email"),
      expiresAt: decodeDateTime(json["expires_at"], path, "expires_at"),
      id: decodeString(json["id"], path, "id"),
      invitedBy:
        json["invited_by"] != null
          ? decodeString(json["invited_by"], path, "invited_by")
          : json["invited_by"],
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
        "email",
        "expiresAt",
        "id",
        "invitedBy",
        "organizationId",
        "respondedAt",
        "roleId",
        "status",
      ]),
      created_at: value.createdAt,
      email: value.email,
      expires_at: value.expiresAt,
      id: value.id,
      invited_by: value.invitedBy,
      organization_id: value.organizationId,
      responded_at: value.respondedAt,
      role_id: value.roleId,
      status: value.status,
    };
  },
};
