// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type BackupTargetSourceRequest,
  BackupTargetSourceRequestSerializer,
} from "./backupTargetSourceRequest.js";

export interface CreateBackupTargetCrdRequestBody {
  /** Optional description (DB-only, not stored in CRD) */
  description?: string | null | undefined;
  /**
   * Skip TLS certificate verification when probing the S3 endpoint.
   * Intended for development (self-signed certs). Defaults to false.
   * Ignored for `internal` source, which is reached through the bucket's
   * own in-cluster storage gateway.
   */
  insecure?: boolean | undefined;
  /** Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen. */
  name: string;
  /**
   * Days of backups and WAL archives to keep before expiring them, 1..=35.
   * Omitted means the platform default (7 days).
   */
  retentionDays?: number | null | undefined;
  source: BackupTargetSourceRequest;
  /** User-defined tags (DB-only, not stored in CRD) */
  tags?: string[] | undefined;
}

/** Converts `CreateBackupTargetCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateBackupTargetCrdRequestBodySerializer = {
  parse(json: any, path = "$"): CreateBackupTargetCrdRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "description",
        "insecure",
        "name",
        "retention_days",
        "source",
        "tags",
      ]),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      insecure:
        json["insecure"] != null
          ? decodeBoolean(json["insecure"], path, "insecure")
          : undefined,
      name: decodeString(json["name"], path, "name"),
      retentionDays:
        json["retention_days"] != null
          ? decodeInteger(json["retention_days"], path, "retention_days")
          : json["retention_days"],
      source: BackupTargetSourceRequestSerializer.parse(
        json["source"],
        decodePath(path, "source")
      ),
      tags:
        json["tags"] != null
          ? decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : undefined,
    };
  },

  serialize(value: CreateBackupTargetCrdRequestBody): any {
    return {
      ...extraProperties(value, [
        "description",
        "insecure",
        "name",
        "retentionDays",
        "source",
        "tags",
      ]),
      description: value.description,
      insecure: value.insecure,
      name: value.name,
      retention_days: value.retentionDays,
      source: BackupTargetSourceRequestSerializer.serialize(value.source),
      tags: value.tags,
    };
  },
};
