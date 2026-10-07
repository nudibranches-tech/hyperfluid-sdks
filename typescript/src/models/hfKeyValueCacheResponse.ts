// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";

export interface HfKeyValueCacheResponse {
  createdAt: Date;
  credentialsSecretName?: string | null | undefined;
  description?: string | null | undefined;
  harborId: string;
  host?: string | null | undefined;
  id: string;
  image: string;
  maxmemory?: string | null | undefined;
  maxmemoryPolicy?: string | null | undefined;
  message?: string | null | undefined;
  name: string;
  organizationId: string;
  phase?: string | null | undefined;
  port?: number | null | undefined;
  slug: string;
  tags: string[];
  updatedAt: Date;
}

/** Converts `HfKeyValueCacheResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const HfKeyValueCacheResponseSerializer = {
  parse(json: any): HfKeyValueCacheResponse {
    return {
      ...extraProperties(json, [
        "created_at",
        "credentials_secret_name",
        "description",
        "harbor_id",
        "host",
        "id",
        "image",
        "maxmemory",
        "maxmemory_policy",
        "message",
        "name",
        "organization_id",
        "phase",
        "port",
        "slug",
        "tags",
        "updated_at",
      ]),
      createdAt: parseDateTime(json["created_at"]),
      credentialsSecretName: json["credentials_secret_name"],
      description: json["description"],
      harborId: json["harbor_id"],
      host: json["host"],
      id: json["id"],
      image: json["image"],
      maxmemory: json["maxmemory"],
      maxmemoryPolicy: json["maxmemory_policy"],
      message: json["message"],
      name: json["name"],
      organizationId: json["organization_id"],
      phase: json["phase"],
      port: json["port"],
      slug: json["slug"],
      tags: json["tags"],
      updatedAt: parseDateTime(json["updated_at"]),
    };
  },

  serialize(value: HfKeyValueCacheResponse): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "credentialsSecretName",
        "description",
        "harborId",
        "host",
        "id",
        "image",
        "maxmemory",
        "maxmemoryPolicy",
        "message",
        "name",
        "organizationId",
        "phase",
        "port",
        "slug",
        "tags",
        "updatedAt",
      ]),
      created_at: value.createdAt,
      credentials_secret_name: value.credentialsSecretName,
      description: value.description,
      harbor_id: value.harborId,
      host: value.host,
      id: value.id,
      image: value.image,
      maxmemory: value.maxmemory,
      maxmemory_policy: value.maxmemoryPolicy,
      message: value.message,
      name: value.name,
      organization_id: value.organizationId,
      phase: value.phase,
      port: value.port,
      slug: value.slug,
      tags: value.tags,
      updated_at: value.updatedAt,
    };
  },
};
