// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeList,
  decodeObject,
  decodeString,
} from "../decode.js";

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
  parse(json: any, path = "$"): AirflowResponse {
    decodeObject(json, path);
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
      cpuLimit:
        json["cpu_limit"] != null
          ? decodeString(json["cpu_limit"], path, "cpu_limit")
          : json["cpu_limit"],
      cpuRequest:
        json["cpu_request"] != null
          ? decodeString(json["cpu_request"], path, "cpu_request")
          : json["cpu_request"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      dagBucket:
        json["dag_bucket"] != null
          ? decodeString(json["dag_bucket"], path, "dag_bucket")
          : json["dag_bucket"],
      description: decodeString(json["description"], path, "description"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      id: decodeString(json["id"], path, "id"),
      managedPostgresqlName:
        json["managed_postgresql_name"] != null
          ? decodeString(json["managed_postgresql_name"], path, "managed_postgresql_name")
          : json["managed_postgresql_name"],
      memoryLimit:
        json["memory_limit"] != null
          ? decodeString(json["memory_limit"], path, "memory_limit")
          : json["memory_limit"],
      memoryRequest:
        json["memory_request"] != null
          ? decodeString(json["memory_request"], path, "memory_request")
          : json["memory_request"],
      name: decodeString(json["name"], path, "name"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      runtimeImage:
        json["runtime_image"] != null
          ? decodeString(json["runtime_image"], path, "runtime_image")
          : json["runtime_image"],
      serviceAccount:
        json["service_account"] != null
          ? decodeString(json["service_account"], path, "service_account")
          : json["service_account"],
      slug: decodeString(json["slug"], path, "slug"),
      status: decodeString(json["status"], path, "status"),
      tags: decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
      triggererEnabled: decodeBoolean(
        json["triggerer_enabled"],
        path,
        "triggerer_enabled"
      ),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
      webUrl:
        json["web_url"] != null
          ? decodeString(json["web_url"], path, "web_url")
          : json["web_url"],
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
