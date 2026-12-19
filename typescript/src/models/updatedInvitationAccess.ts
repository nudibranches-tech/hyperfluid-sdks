// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";
import {
  type OrganizationInvitation,
  OrganizationInvitationSerializer,
} from "./organizationInvitation.js";
/**
 * The answer of an edit of a pending invitation's access.
 *
 * `invite_url` is the new link of a `link` invitation whose token was rotated because the
 * edit widened it, and only when the editor may hand out every row of the result.
 */
export interface UpdatedInvitationAccess extends OrganizationInvitation {
  inviteUrl?: string | null | undefined;
  /** The token changed: a link shared before no longer works. */
  tokenRotated: boolean;
  /** A row, an environment or a group was added. */
  widened: boolean;
}

/** Converts `UpdatedInvitationAccess` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdatedInvitationAccessSerializer = {
  parse(json: any, path = "$"): UpdatedInvitationAccess {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "invite_url",
        "token_rotated",
        "widened",
        "access_mode",
        "access_summary",
        "created_at",
        "delivery",
        "email",
        "email_error",
        "email_last_attempt_at",
        "email_status",
        "expires_at",
        "id",
        "invited_by",
        "kind",
        "link_generated_at",
        "link_generated_by",
        "organization_id",
        "responded_at",
        "role_id",
        "status",
      ]),
      ...pickProperties(OrganizationInvitationSerializer.parse(json, path), [
        "accessMode",
        "accessSummary",
        "createdAt",
        "delivery",
        "email",
        "emailError",
        "emailLastAttemptAt",
        "emailStatus",
        "expiresAt",
        "id",
        "invitedBy",
        "kind",
        "linkGeneratedAt",
        "linkGeneratedBy",
        "organizationId",
        "respondedAt",
        "roleId",
        "status",
      ]),
      inviteUrl:
        json["invite_url"] != null
          ? decodeString(json["invite_url"], path, "invite_url")
          : json["invite_url"],
      tokenRotated: decodeBoolean(json["token_rotated"], path, "token_rotated"),
      widened: decodeBoolean(json["widened"], path, "widened"),
    };
  },

  serialize(value: UpdatedInvitationAccess): any {
    return {
      ...extraProperties(value, [
        "inviteUrl",
        "tokenRotated",
        "widened",
        "accessMode",
        "accessSummary",
        "createdAt",
        "delivery",
        "email",
        "emailError",
        "emailLastAttemptAt",
        "emailStatus",
        "expiresAt",
        "id",
        "invitedBy",
        "kind",
        "linkGeneratedAt",
        "linkGeneratedBy",
        "organizationId",
        "respondedAt",
        "roleId",
        "status",
      ]),
      ...pickProperties(OrganizationInvitationSerializer.serialize(value), [
        "access_mode",
        "access_summary",
        "created_at",
        "delivery",
        "email",
        "email_error",
        "email_last_attempt_at",
        "email_status",
        "expires_at",
        "id",
        "invited_by",
        "kind",
        "link_generated_at",
        "link_generated_by",
        "organization_id",
        "responded_at",
        "role_id",
        "status",
      ]),
      invite_url: value.inviteUrl,
      token_rotated: value.tokenRotated,
      widened: value.widened,
    };
  },
};
