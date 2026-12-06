// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeInteger, decodeObject, decodeString } from "../decode.js";
/** The sponsor of a service account. */
export interface ServiceAccountSponsor {
  /** The sponsor's name, their address when the profile carries no name. */
  display?: string | null | undefined;
  /** When the sponsor was found gone or no longer able to manage the account. */
  lostAt?: Date | null | undefined;
  /**
   * Request-born grants of the account the change removed because the new
   * sponsor does not hold them; zero on a read.
   */
  removedGrants: number;
  /** Since when this member is the sponsor. */
  since?: Date | null | undefined;
  /**
   * The sponsor's `users.id`; absent when the account has none (never
   * recorded, or the sponsor's user is gone).
   */
  userId?: string | null | undefined;
}

/** Converts `ServiceAccountSponsor` values from (`parse`) and to (`serialize`) their JSON form. */
export const ServiceAccountSponsorSerializer = {
  parse(json: any, path = "$"): ServiceAccountSponsor {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "display",
        "lost_at",
        "removed_grants",
        "since",
        "user_id",
      ]),
      display:
        json["display"] != null
          ? decodeString(json["display"], path, "display")
          : json["display"],
      lostAt:
        json["lost_at"] != null
          ? decodeDateTime(json["lost_at"], path, "lost_at")
          : json["lost_at"],
      removedGrants: decodeInteger(json["removed_grants"], path, "removed_grants"),
      since:
        json["since"] != null
          ? decodeDateTime(json["since"], path, "since")
          : json["since"],
      userId:
        json["user_id"] != null
          ? decodeString(json["user_id"], path, "user_id")
          : json["user_id"],
    };
  },

  serialize(value: ServiceAccountSponsor): any {
    return {
      ...extraProperties(value, [
        "display",
        "lostAt",
        "removedGrants",
        "since",
        "userId",
      ]),
      display: value.display,
      lost_at: value.lostAt,
      removed_grants: value.removedGrants,
      since: value.since,
      user_id: value.userId,
    };
  },
};
