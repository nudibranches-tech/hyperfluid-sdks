// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** The sponsor of a service account changed (ADR-0077 cycle 2, B18). */
export interface ServiceAccountSponsorChangedLog {
  /** `user:<id>` or `service_account:<id>` of whoever made the change. */
  changedBy: string;
  organizationId: string;
  /** The sponsor before, absent when the account had none. */
  previousSponsorId?: string | null | undefined;
  /**
   * Request-born grants of the account the new sponsor does not hold, which
   * the change removed.
   */
  removedGrants: number;
  serviceAccountId: string;
  /** The sponsor after. */
  sponsorId: string;
}

/** Converts `ServiceAccountSponsorChangedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const ServiceAccountSponsorChangedLogSerializer = {
  parse(json: any, path = "$"): ServiceAccountSponsorChangedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "changed_by",
        "organization_id",
        "previous_sponsor_id",
        "removed_grants",
        "service_account_id",
        "sponsor_id",
      ]),
      changedBy: decodeString(json["changed_by"], path, "changed_by"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      previousSponsorId:
        json["previous_sponsor_id"] != null
          ? decodeString(json["previous_sponsor_id"], path, "previous_sponsor_id")
          : json["previous_sponsor_id"],
      removedGrants: decodeInteger(json["removed_grants"], path, "removed_grants"),
      serviceAccountId: decodeString(
        json["service_account_id"],
        path,
        "service_account_id"
      ),
      sponsorId: decodeString(json["sponsor_id"], path, "sponsor_id"),
    };
  },

  serialize(value: ServiceAccountSponsorChangedLog): any {
    return {
      ...extraProperties(value, [
        "changedBy",
        "organizationId",
        "previousSponsorId",
        "removedGrants",
        "serviceAccountId",
        "sponsorId",
      ]),
      changed_by: value.changedBy,
      organization_id: value.organizationId,
      previous_sponsor_id: value.previousSponsorId,
      removed_grants: value.removedGrants,
      service_account_id: value.serviceAccountId,
      sponsor_id: value.sponsorId,
    };
  },
};
