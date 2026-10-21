// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodeString,
} from "../decode.js";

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
  parse(json: any, path = "$"): HfKeyValueCacheResponse {
    decodeObject(json, path);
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
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      credentialsSecretName:
        json["credentials_secret_name"] != null
          ? decodeString(json["credentials_secret_name"], path, "credentials_secret_name")
          : json["credentials_secret_name"],
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      host:
        json["host"] != null ? decodeString(json["host"], path, "host") : json["host"],
      id: decodeString(json["id"], path, "id"),
      image: decodeString(json["image"], path, "image"),
      maxmemory:
        json["maxmemory"] != null
          ? decodeString(json["maxmemory"], path, "maxmemory")
          : json["maxmemory"],
      maxmemoryPolicy:
        json["maxmemory_policy"] != null
          ? decodeString(json["maxmemory_policy"], path, "maxmemory_policy")
          : json["maxmemory_policy"],
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      name: decodeString(json["name"], path, "name"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      phase:
        json["phase"] != null
          ? decodeString(json["phase"], path, "phase")
          : json["phase"],
      port:
        json["port"] != null ? decodeInteger(json["port"], path, "port") : json["port"],
      slug: decodeString(json["slug"], path, "slug"),
      tags: decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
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
