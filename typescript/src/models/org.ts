// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeInteger, decodeObject, decodeString } from "../decode.js";
/** An organization is a collection of [Users](super::user::User) and [DataDocks](super::datadock::DataDock) */
export interface Org {
  createdAt: Date;
  /**
   * External HTTPS S3 endpoint for this org's shared object storage — s0's
   * own external endpoint (`https://<slug>.s3-gateway.<domain>`), set by
   * the operator's OrgStorage reconciler once it is published. `None`
   * until provisioned. Never RGW's (ADR-0048 Amendment 1 / decommission
   * PR 7, decision 7, 2026-09-30: RGW has no external endpoint at all any
   * more).
   */
  externalS3Endpoint?: string | null | undefined;
  id: string;
  /**
   * Per-organization logs retention, in days (ADR-0020). A query-time
   * visibility clamp: the console never surfaces logs older than this to the
   * org's members. `None` = no org-specific clamp (the org sees the full
   * global window). When set, the valid range is `1..=30` (the global
   * vlsingle disk retention, which stays global regardless of this setting).
   */
  logsRetentionDays?: number | null | undefined;
  name: string;
  slug: string;
}

/** Converts `Org` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrgSerializer = {
  parse(json: any, path = "$"): Org {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "created_at",
        "external_s3_endpoint",
        "id",
        "logs_retention_days",
        "name",
        "slug",
      ]),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      externalS3Endpoint:
        json["external_s3_endpoint"] != null
          ? decodeString(json["external_s3_endpoint"], path, "external_s3_endpoint")
          : json["external_s3_endpoint"],
      id: decodeString(json["id"], path, "id"),
      logsRetentionDays:
        json["logs_retention_days"] != null
          ? decodeInteger(json["logs_retention_days"], path, "logs_retention_days")
          : json["logs_retention_days"],
      name: decodeString(json["name"], path, "name"),
      slug: decodeString(json["slug"], path, "slug"),
    };
  },

  serialize(value: Org): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "externalS3Endpoint",
        "id",
        "logsRetentionDays",
        "name",
        "slug",
      ]),
      created_at: value.createdAt,
      external_s3_endpoint: value.externalS3Endpoint,
      id: value.id,
      logs_retention_days: value.logsRetentionDays,
      name: value.name,
      slug: value.slug,
    };
  },
};
