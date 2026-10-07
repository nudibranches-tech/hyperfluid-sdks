// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
/** An organization is a collection of [Users](super::user::User) and [DataDocks](super::datadock::DataDock) */
export interface Org {
  createdAt: Date;
  /**
   * External HTTPS S3/RGW endpoint for this org's shared object storage,
   * set by the operator's OrgStorage reconciler once it is exposed
   * (`https://<slug>.s3.<domain>`). `None` until provisioned.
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
  parse(json: any): Org {
    return {
      ...extraProperties(json, [
        "created_at",
        "external_s3_endpoint",
        "id",
        "logs_retention_days",
        "name",
        "slug",
      ]),
      createdAt: parseDateTime(json["created_at"]),
      externalS3Endpoint: json["external_s3_endpoint"],
      id: json["id"],
      logsRetentionDays: json["logs_retention_days"],
      name: json["name"],
      slug: json["slug"],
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
