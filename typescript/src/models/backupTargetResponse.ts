// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";

export interface BackupTargetResponse {
  accessKeySecretName?: string | null | undefined;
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
  /** Days of backups and WAL archives this target keeps before expiring them. */
  retentionDays: number;
  secretAccessKeySecretName?: string | null | undefined;
  slug: string;
  tags: string[];
  updatedAt: Date;
}

/** Converts `BackupTargetResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const BackupTargetResponseSerializer = {
  parse(json: any): BackupTargetResponse {
    return {
      ...extraProperties(json, [
        "access_key_secret_name",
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
        "retention_days",
        "secret_access_key_secret_name",
        "slug",
        "tags",
        "updated_at",
      ]),
      accessKeySecretName: json["access_key_secret_name"],
      conditions: json["conditions"],
      createdAt: parseDateTime(json["created_at"]),
      description: json["description"],
      destinationPath: json["destination_path"],
      endpointUrl: json["endpoint_url"],
      harborId: json["harbor_id"],
      id: json["id"],
      insecure: json["insecure"],
      name: json["name"],
      organizationId: json["organization_id"],
      phase: json["phase"],
      retentionDays: json["retention_days"],
      secretAccessKeySecretName: json["secret_access_key_secret_name"],
      slug: json["slug"],
      tags: json["tags"],
      updatedAt: parseDateTime(json["updated_at"]),
    };
  },

  serialize(value: BackupTargetResponse): any {
    return {
      ...extraProperties(value, [
        "accessKeySecretName",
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
        "retentionDays",
        "secretAccessKeySecretName",
        "slug",
        "tags",
        "updatedAt",
      ]),
      access_key_secret_name: value.accessKeySecretName,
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
      retention_days: value.retentionDays,
      secret_access_key_secret_name: value.secretAccessKeySecretName,
      slug: value.slug,
      tags: value.tags,
      updated_at: value.updatedAt,
    };
  },
};
