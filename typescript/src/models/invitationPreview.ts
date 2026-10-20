// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeDateTime, decodeObject, decodeString } from "../decode.js";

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
  parse(json: any, path = "$"): InvitationPreview {
    decodeObject(json, path);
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
      email: decodeString(json["email"], path, "email"),
      expiresAt: decodeDateTime(json["expires_at"], path, "expires_at"),
      inviterName: decodeString(json["inviter_name"], path, "inviter_name"),
      isAccepted: decodeBoolean(json["is_accepted"], path, "is_accepted"),
      isDeclined: decodeBoolean(json["is_declined"], path, "is_declined"),
      isExpired: decodeBoolean(json["is_expired"], path, "is_expired"),
      organizationName: decodeString(
        json["organization_name"],
        path,
        "organization_name"
      ),
      organizationSlug: decodeString(
        json["organization_slug"],
        path,
        "organization_slug"
      ),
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
