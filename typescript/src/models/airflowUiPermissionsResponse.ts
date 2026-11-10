// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * The last sync of IAM grants onto the environment's Keycloak roles. The
 * operator re-runs it on every reconcile (at least every 5 minutes), so a
 * grant change reaches Airflow within that delay.
 */
export interface AirflowUiPermissionsResponse {
  /**
   * Revision of the grants now applied in Keycloak — equal to the
   * `revision` of the internal `ui-permissions` read at that time.
   */
  appliedRevision?: string | null | undefined;
  /** Why the last sync failed; absent when it succeeded. */
  error?: string | null | undefined;
  /** When the last successful sync ran (RFC 3339). */
  syncedAt?: string | null | undefined;
  /**
   * Principals granted in IAM with no account in the organization's realm
   * yet (they have never signed in); they get their access on a later sync.
   */
  unresolvedPrincipals: number;
}

/** Converts `AirflowUiPermissionsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AirflowUiPermissionsResponseSerializer = {
  parse(json: any, path = "$"): AirflowUiPermissionsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "applied_revision",
        "error",
        "synced_at",
        "unresolved_principals",
      ]),
      appliedRevision:
        json["applied_revision"] != null
          ? decodeString(json["applied_revision"], path, "applied_revision")
          : json["applied_revision"],
      error:
        json["error"] != null
          ? decodeString(json["error"], path, "error")
          : json["error"],
      syncedAt:
        json["synced_at"] != null
          ? decodeString(json["synced_at"], path, "synced_at")
          : json["synced_at"],
      unresolvedPrincipals: decodeInteger(
        json["unresolved_principals"],
        path,
        "unresolved_principals"
      ),
    };
  },

  serialize(value: AirflowUiPermissionsResponse): any {
    return {
      ...extraProperties(value, [
        "appliedRevision",
        "error",
        "syncedAt",
        "unresolvedPrincipals",
      ]),
      applied_revision: value.appliedRevision,
      error: value.error,
      synced_at: value.syncedAt,
      unresolved_principals: value.unresolvedPrincipals,
    };
  },
};
