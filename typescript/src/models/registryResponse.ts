// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeDateTime, decodeObject, decodeString } from "../decode.js";
/**
 * The `registries` row returned by both the internal (operator) and external
 * (UI) registry routes. Defined once here to avoid the `RegistryResponse` /
 * `RegistryCrdResponse` split that previously existed across the bridge and
 * external create handlers — both structs had identical fields and identical
 * `From<domain::Registry>` impls.
 *
 * `is_ready` and `external_endpoint` are operator-synced status fields
 * (persisted via the internal `update_registry_status` endpoint). External
 * read handlers (list, get) serve these from the DB — never from the K8s API
 * server (CLAUDE.md operator architecture rule).
 *
 * Referenced in both `InternalRegistriesApi` and `ExternalRegistriesApi`
 * OpenAPI component schemas; utoipa deduplicates by schema name so the single
 * `RegistryResponse` definition is emitted once in each generated spec.
 */
export interface RegistryResponse {
  createdAt: Date;
  /**
   * The external registry host once the reconciler reconciles the
   * Gateway/HTTPRoute — the per-org subdomain `<org>.rg.<base-domain>`
   * (ADR-0014 §Scoping amendment). `None` until ready.
   */
  externalEndpoint?: string | null | undefined;
  /** Harbor that owns this registry (one-per-harbor, ADR-0014 §Scoping). */
  harborId: string;
  id: string;
  /** `true` once the Registry reconciler stamps `Ready=True`. */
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
