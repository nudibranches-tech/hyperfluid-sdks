// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type InvitationAccessSummary,
  InvitationAccessSummarySerializer,
} from "./invitationAccessSummary.js";

export interface InvitationPreview {
  accessSummary?: InvitationAccessSummary | null | undefined;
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
        "access_summary",
        "email",
        "expires_at",
        "inviter_name",
        "is_accepted",
        "is_declined",
        "is_expired",
        "organization_name",
        "organization_slug",
      ]),
      accessSummary:
        json["access_summary"] != null
          ? InvitationAccessSummarySerializer.parse(
              json["access_summary"],
              decodePath(path, "access_summary")
            )
          : json["access_summary"],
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
        "accessSummary",
        "email",
        "expiresAt",
        "inviterName",
        "isAccepted",
        "isDeclined",
        "isExpired",
        "organizationName",
        "organizationSlug",
      ]),
      access_summary:
        value.accessSummary != null
          ? InvitationAccessSummarySerializer.serialize(value.accessSummary)
          : value.accessSummary,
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
