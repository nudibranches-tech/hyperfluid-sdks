// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";

export interface AirflowResponse {
  cpuLimit?: string | null | undefined;
  cpuRequest?: string | null | undefined;
  createdAt: Date;
  dagBucket?: string | null | undefined;
  description: string;
  harborId: string;
  id: string;
  managedPostgresqlName?: string | null | undefined;
  memoryLimit?: string | null | undefined;
  memoryRequest?: string | null | undefined;
  name: string;
  organizationId: string;
  runtimeImage?: string | null | undefined;
  serviceAccount?: string | null | undefined;
  slug: string;
  status: string;
  tags: string[];
  triggererEnabled: boolean;
  updatedAt: Date;
  webUrl?: string | null | undefined;
}

/** Converts `AirflowResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AirflowResponseSerializer = {
  parse(json: any): AirflowResponse {
    return {
      ...extraProperties(json, [
        "cpu_limit",
        "cpu_request",
        "created_at",
        "dag_bucket",
        "description",
        "harbor_id",
        "id",
        "managed_postgresql_name",
        "memory_limit",
        "memory_request",
        "name",
        "organization_id",
        "runtime_image",
        "service_account",
        "slug",
        "status",
        "tags",
        "triggerer_enabled",
        "updated_at",
        "web_url",
      ]),
      cpuLimit: json["cpu_limit"],
      cpuRequest: json["cpu_request"],
      createdAt: parseDateTime(json["created_at"]),
      dagBucket: json["dag_bucket"],
      description: json["description"],
      harborId: json["harbor_id"],
      id: json["id"],
      managedPostgresqlName: json["managed_postgresql_name"],
      memoryLimit: json["memory_limit"],
      memoryRequest: json["memory_request"],
      name: json["name"],
      organizationId: json["organization_id"],
      runtimeImage: json["runtime_image"],
      serviceAccount: json["service_account"],
      slug: json["slug"],
      status: json["status"],
      tags: json["tags"],
      triggererEnabled: json["triggerer_enabled"],
      updatedAt: parseDateTime(json["updated_at"]),
      webUrl: json["web_url"],
    };
  },

  serialize(value: AirflowResponse): any {
    return {
      ...extraProperties(value, [
        "cpuLimit",
        "cpuRequest",
        "createdAt",
        "dagBucket",
        "description",
        "harborId",
        "id",
        "managedPostgresqlName",
        "memoryLimit",
        "memoryRequest",
        "name",
        "organizationId",
        "runtimeImage",
        "serviceAccount",
        "slug",
        "status",
        "tags",
        "triggererEnabled",
        "updatedAt",
        "webUrl",
      ]),
      cpu_limit: value.cpuLimit,
      cpu_request: value.cpuRequest,
      created_at: value.createdAt,
      dag_bucket: value.dagBucket,
      description: value.description,
      harbor_id: value.harborId,
      id: value.id,
      managed_postgresql_name: value.managedPostgresqlName,
      memory_limit: value.memoryLimit,
      memory_request: value.memoryRequest,
      name: value.name,
      organization_id: value.organizationId,
      runtime_image: value.runtimeImage,
      service_account: value.serviceAccount,
      slug: value.slug,
      status: value.status,
      tags: value.tags,
      triggerer_enabled: value.triggererEnabled,
      updated_at: value.updatedAt,
      web_url: value.webUrl,
    };
  },
};
