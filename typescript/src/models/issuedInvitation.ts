// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
import {
  type OrganizationInvitation,
  OrganizationInvitationSerializer,
} from "./organizationInvitation.js";
/**
 * A freshly minted invitation. `invite_url` is set only for `link` delivery:
 * it carries the raw token and is returned this once, never stored or listed.
 */
export interface IssuedInvitation extends OrganizationInvitation {
  inviteUrl?: string | null | undefined;
}

/** Converts `IssuedInvitation` values from (`parse`) and to (`serialize`) their JSON form. */
export const IssuedInvitationSerializer = {
  parse(json: any, path = "$"): IssuedInvitation {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "invite_url",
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
    };
  },

  serialize(value: IssuedInvitation): any {
    return {
      ...extraProperties(value, [
        "inviteUrl",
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
    };
  },
};
