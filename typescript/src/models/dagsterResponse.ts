// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";

export interface DagsterResponse {
  codeLocationImage?: string | null | undefined;
  computeLogBucket?: string | null | undefined;
  cpuLimit?: string | null | undefined;
  cpuRequest?: string | null | undefined;
  createdAt: Date;
  description: string;
  harborId: string;
  id: string;
  managedPostgresqlName?: string | null | undefined;
  memoryLimit?: string | null | undefined;
  memoryRequest?: string | null | undefined;
  name: string;
  organizationId: string;
  slug: string;
  status: string;
  tags: string[];
  updatedAt: Date;
  webserverReplicas: number;
  webserverUrl?: string | null | undefined;
}

/** Converts `DagsterResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const DagsterResponseSerializer = {
  parse(json: any): DagsterResponse {
    return {
      ...extraProperties(json, [
        "code_location_image",
        "compute_log_bucket",
        "cpu_limit",
        "cpu_request",
        "created_at",
        "description",
        "harbor_id",
        "id",
        "managed_postgresql_name",
        "memory_limit",
        "memory_request",
        "name",
        "organization_id",
        "slug",
        "status",
        "tags",
        "updated_at",
        "webserver_replicas",
        "webserver_url",
      ]),
      codeLocationImage: json["code_location_image"],
      computeLogBucket: json["compute_log_bucket"],
      cpuLimit: json["cpu_limit"],
      cpuRequest: json["cpu_request"],
      createdAt: parseDateTime(json["created_at"]),
      description: json["description"],
      harborId: json["harbor_id"],
      id: json["id"],
      managedPostgresqlName: json["managed_postgresql_name"],
      memoryLimit: json["memory_limit"],
      memoryRequest: json["memory_request"],
      name: json["name"],
      organizationId: json["organization_id"],
      slug: json["slug"],
      status: json["status"],
      tags: json["tags"],
      updatedAt: parseDateTime(json["updated_at"]),
      webserverReplicas: json["webserver_replicas"],
      webserverUrl: json["webserver_url"],
    };
  },

  serialize(value: DagsterResponse): any {
    return {
      ...extraProperties(value, [
        "codeLocationImage",
        "computeLogBucket",
        "cpuLimit",
        "cpuRequest",
        "createdAt",
        "description",
        "harborId",
        "id",
        "managedPostgresqlName",
        "memoryLimit",
        "memoryRequest",
        "name",
        "organizationId",
        "slug",
        "status",
        "tags",
        "updatedAt",
        "webserverReplicas",
        "webserverUrl",
      ]),
      code_location_image: value.codeLocationImage,
      compute_log_bucket: value.computeLogBucket,
      cpu_limit: value.cpuLimit,
      cpu_request: value.cpuRequest,
      created_at: value.createdAt,
      description: value.description,
      harbor_id: value.harborId,
      id: value.id,
      managed_postgresql_name: value.managedPostgresqlName,
      memory_limit: value.memoryLimit,
      memory_request: value.memoryRequest,
      name: value.name,
      organization_id: value.organizationId,
      slug: value.slug,
      status: value.status,
      tags: value.tags,
      updated_at: value.updatedAt,
      webserver_replicas: value.webserverReplicas,
      webserver_url: value.webserverUrl,
    };
  },
};
