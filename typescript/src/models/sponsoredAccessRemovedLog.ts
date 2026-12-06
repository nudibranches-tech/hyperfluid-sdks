// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/**
 * A request-born grant of a service account was removed because its sponsor
 * does not hold the access it gives (ADR-0077 cycle 2, B18).
 */
export interface SponsoredAccessRemovedLog {
  grantIds: string[];
  organizationId: string;
  /**
   * `sponsor_changed`: the new sponsor does not hold it. `sponsor_no_longer_holds`:
   * the sponsor lost it. `sponsor_gone`: the sponsor left and the access is sensitive.
   * `sponsor_gone_grace_over`: the sponsor left and 14 days went by.
   */
  reason: string;
  serviceAccountId: string;
}

/** Converts `SponsoredAccessRemovedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const SponsoredAccessRemovedLogSerializer = {
  parse(json: any, path = "$"): SponsoredAccessRemovedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "grant_ids",
        "organization_id",
        "reason",
        "service_account_id",
      ]),
      grantIds: decodeList(
        json["grant_ids"],
        path,
        "grant_ids",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      reason: decodeString(json["reason"], path, "reason"),
      serviceAccountId: decodeString(
        json["service_account_id"],
        path,
        "service_account_id"
      ),
    };
  },

  serialize(value: SponsoredAccessRemovedLog): any {
    return {
      ...extraProperties(value, [
        "grantIds",
        "organizationId",
        "reason",
        "serviceAccountId",
      ]),
      grant_ids: value.grantIds,
      organization_id: value.organizationId,
      reason: value.reason,
      service_account_id: value.serviceAccountId,
    };
  },
};
