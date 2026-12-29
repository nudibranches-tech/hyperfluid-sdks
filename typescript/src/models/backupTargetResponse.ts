// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type BackupTargetSourceType,
  BackupTargetSourceTypeSerializer,
} from "./backupTargetSourceType.js";

export interface BackupTargetResponse {
  accessKeySecretName?: string | null | undefined;
  /**
   * The bucket an `internal` target was created with (`source.bucket_name`).
   * `null` for any other source, or when `source_type` is.
   */
  bucketName?: string | null | undefined;
  conditions?: unknown | undefined;
  createdAt: Date;
  description?: string | null | undefined;
  destinationPath: string;
  endpointUrl: string;
  harborId: string;
  id: string;
  insecure: boolean;
  name: string;
  organizationId: string;
  phase: string;
  /**
   * Set only on the platform's external target: the retention its operating
   * party must configure there (Object Lock). Required, not verified.
   */
  requiredRetentionDays?: number | null | undefined;
  /** Days of backups and WAL archives this target keeps before expiring them. */
  retentionDays: number;
  secretAccessKeySecretName?: string | null | undefined;
  slug: string;
  sourceType?: (BackupTargetSourceType | (string & {})) | null | undefined;
  tags: string[];
  updatedAt: Date;
}

/** Converts `BackupTargetResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const BackupTargetResponseSerializer = {
  parse(json: any, path = "$"): BackupTargetResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "access_key_secret_name",
        "bucket_name",
        "conditions",
        "created_at",
        "description",
        "destination_path",
        "endpoint_url",
        "harbor_id",
        "id",
        "insecure",
        "name",
        "organization_id",
        "phase",
        "required_retention_days",
        "retention_days",
        "secret_access_key_secret_name",
        "slug",
        "source_type",
        "tags",
        "updated_at",
      ]),
      accessKeySecretName:
        json["access_key_secret_name"] != null
          ? decodeString(json["access_key_secret_name"], path, "access_key_secret_name")
          : json["access_key_secret_name"],
      bucketName:
        json["bucket_name"] != null
          ? decodeString(json["bucket_name"], path, "bucket_name")
          : json["bucket_name"],
      conditions: json["conditions"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      destinationPath: decodeString(json["destination_path"], path, "destination_path"),
      endpointUrl: decodeString(json["endpoint_url"], path, "endpoint_url"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      id: decodeString(json["id"], path, "id"),
      insecure: decodeBoolean(json["insecure"], path, "insecure"),
      name: decodeString(json["name"], path, "name"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      phase: decodeString(json["phase"], path, "phase"),
      requiredRetentionDays:
        json["required_retention_days"] != null
          ? decodeInteger(
              json["required_retention_days"],
              path,
              "required_retention_days"
            )
          : json["required_retention_days"],
      retentionDays: decodeInteger(json["retention_days"], path, "retention_days"),
      secretAccessKeySecretName:
        json["secret_access_key_secret_name"] != null
          ? decodeString(
              json["secret_access_key_secret_name"],
              path,
              "secret_access_key_secret_name"
            )
          : json["secret_access_key_secret_name"],
      slug: decodeString(json["slug"], path, "slug"),
      sourceType:
        json["source_type"] != null
          ? BackupTargetSourceTypeSerializer.parse(
              json["source_type"],
              decodePath(path, "source_type")
            )
          : json["source_type"],
      tags: decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
    };
  },

  serialize(value: BackupTargetResponse): any {
    return {
      ...extraProperties(value, [
        "accessKeySecretName",
        "bucketName",
        "conditions",
        "createdAt",
        "description",
        "destinationPath",
        "endpointUrl",
        "harborId",
        "id",
        "insecure",
        "name",
        "organizationId",
        "phase",
        "requiredRetentionDays",
        "retentionDays",
        "secretAccessKeySecretName",
        "slug",
        "sourceType",
        "tags",
        "updatedAt",
      ]),
      access_key_secret_name: value.accessKeySecretName,
      bucket_name: value.bucketName,
      conditions: value.conditions,
      created_at: value.createdAt,
      description: value.description,
      destination_path: value.destinationPath,
      endpoint_url: value.endpointUrl,
      harbor_id: value.harborId,
      id: value.id,
      insecure: value.insecure,
      name: value.name,
      organization_id: value.organizationId,
      phase: value.phase,
      required_retention_days: value.requiredRetentionDays,
      retention_days: value.retentionDays,
      secret_access_key_secret_name: value.secretAccessKeySecretName,
      slug: value.slug,
      source_type:
        value.sourceType != null
          ? BackupTargetSourceTypeSerializer.serialize(value.sourceType)
          : value.sourceType,
      tags: value.tags,
      updated_at: value.updatedAt,
    };
  },
};
