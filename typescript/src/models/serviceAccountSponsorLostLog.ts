// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * The sponsor of a service account is gone (no user, no longer a member) or no
 * longer holds `service_account:update` on it (ADR-0077 cycle 2, B20). One
 * record per account, when the sponsor watch first notices.
 */
export interface ServiceAccountSponsorLostLog {
  organizationId: string;
  /** `no_sponsor`, `left_organization` or `cannot_update_account`. */
  reason: string;
  serviceAccountId: string;
  /** The sponsor who was lost; absent when the user row is gone. */
  sponsorId?: string | null | undefined;
}

/** Converts `ServiceAccountSponsorLostLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const ServiceAccountSponsorLostLogSerializer = {
  parse(json: any, path = "$"): ServiceAccountSponsorLostLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "organization_id",
        "reason",
        "service_account_id",
        "sponsor_id",
      ]),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      reason: decodeString(json["reason"], path, "reason"),
      serviceAccountId: decodeString(
        json["service_account_id"],
        path,
        "service_account_id"
      ),
      sponsorId:
        json["sponsor_id"] != null
          ? decodeString(json["sponsor_id"], path, "sponsor_id")
          : json["sponsor_id"],
    };
  },

  serialize(value: ServiceAccountSponsorLostLog): any {
    return {
      ...extraProperties(value, [
        "organizationId",
        "reason",
        "serviceAccountId",
        "sponsorId",
      ]),
      organization_id: value.organizationId,
      reason: value.reason,
      service_account_id: value.serviceAccountId,
      sponsor_id: value.sponsorId,
    };
  },
};
