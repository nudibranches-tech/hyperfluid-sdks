// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";

export interface InvitationPreview {
  email: string;
  expiresAt: Date;
  inviterName: string;
  isAccepted: boolean;
  isDeclined: boolean;
  isExpired: boolean;
  organizationName: string;
  organizationSlug: string;
}

/** Converts `InvitationPreview` values from (`parse`) and to (`serialize`) their JSON form. */
export const InvitationPreviewSerializer = {
  parse(json: any): InvitationPreview {
    return {
      ...extraProperties(json, [
        "email",
        "expires_at",
        "inviter_name",
        "is_accepted",
        "is_declined",
        "is_expired",
        "organization_name",
        "organization_slug",
      ]),
      email: json["email"],
      expiresAt: parseDateTime(json["expires_at"]),
      inviterName: json["inviter_name"],
      isAccepted: json["is_accepted"],
      isDeclined: json["is_declined"],
      isExpired: json["is_expired"],
      organizationName: json["organization_name"],
      organizationSlug: json["organization_slug"],
    };
  },

  serialize(value: InvitationPreview): any {
    return {
      ...extraProperties(value, [
        "email",
        "expiresAt",
        "inviterName",
        "isAccepted",
        "isDeclined",
        "isExpired",
        "organizationName",
        "organizationSlug",
      ]),
      email: value.email,
      expires_at: value.expiresAt,
      inviter_name: value.inviterName,
      is_accepted: value.isAccepted,
      is_declined: value.isDeclined,
      is_expired: value.isExpired,
      organization_name: value.organizationName,
      organization_slug: value.organizationSlug,
    };
  },
};
