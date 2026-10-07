// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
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
  parse(json: any): OrganizationInvitation {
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
      createdAt: parseDateTime(json["created_at"]),
      email: json["email"],
      expiresAt: parseDateTime(json["expires_at"]),
      id: json["id"],
      invitedBy: json["invited_by"],
      organizationId: json["organization_id"],
      respondedAt:
        json["responded_at"] != null
          ? parseDateTime(json["responded_at"])
          : json["responded_at"],
      roleId: json["role_id"],
      status: json["status"],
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
