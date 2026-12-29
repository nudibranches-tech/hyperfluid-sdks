// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeDateTime, decodeObject, decodeString } from "../decode.js";
/** The environment's registry. */
export interface RegistryResponse {
  createdAt: Date;
  /** The registry host, `<org>.rg.<base-domain>`. Absent until ready. */
  externalEndpoint?: string | null | undefined;
  /** Environment that owns this registry (one per environment). */
  harborId: string;
  id: string;
  /** `true` once the registry can be used. */
  isReady: boolean;
  name: string;
  organizationId: string;
  registryBaseDomain: string;
  slug: string;
  updatedAt: Date;
}

/** Converts `RegistryResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RegistryResponseSerializer = {
  parse(json: any, path = "$"): RegistryResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "created_at",
        "external_endpoint",
        "harbor_id",
        "id",
        "is_ready",
        "name",
        "organization_id",
        "registry_base_domain",
        "slug",
        "updated_at",
      ]),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      externalEndpoint:
        json["external_endpoint"] != null
          ? decodeString(json["external_endpoint"], path, "external_endpoint")
          : json["external_endpoint"],
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      id: decodeString(json["id"], path, "id"),
      isReady: decodeBoolean(json["is_ready"], path, "is_ready"),
      name: decodeString(json["name"], path, "name"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      registryBaseDomain: decodeString(
        json["registry_base_domain"],
        path,
        "registry_base_domain"
      ),
      slug: decodeString(json["slug"], path, "slug"),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
    };
  },

  serialize(value: RegistryResponse): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "externalEndpoint",
        "harborId",
        "id",
        "isReady",
        "name",
        "organizationId",
        "registryBaseDomain",
        "slug",
        "updatedAt",
      ]),
      created_at: value.createdAt,
      external_endpoint: value.externalEndpoint,
      harbor_id: value.harborId,
      id: value.id,
      is_ready: value.isReady,
      name: value.name,
      organization_id: value.organizationId,
      registry_base_domain: value.registryBaseDomain,
      slug: value.slug,
      updated_at: value.updatedAt,
    };
  },
};
