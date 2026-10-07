// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
import { type ResourceOrigin, ResourceOriginSerializer } from "./resourceOrigin.js";

export interface ContainerAppResponse {
  availableReplicas: number;
  conditions?: unknown | undefined;
  createdAt: Date;
  description?: string | null | undefined;
  desiredReplicas: number;
  endpoint?: string | null | undefined;
  /**
   * Every public URL this app answers on: the platform endpoint when it is still
   * advertised, plus each custom domain that is serving. Empty when the app has no
   * public route. Populated on list/get; the `From` impl leaves it empty because the
   * DB row alone does not know about custom domains.
   */
  endpoints?: string[] | undefined;
  harborId: string;
  id: string;
  name: string;
  organizationId: string;
  phase?: string | null | undefined;
  ramMib: number;
  replicas: number;
  slug: string;
  source?: ResourceOrigin | null | undefined;
  storageGib: number;
  tags: string[];
  updatedAt: Date;
  updatedReadyReplicas: number;
  updatedReplicas: number;
  vcpuMillis: number;
}

/** Converts `ContainerAppResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ContainerAppResponseSerializer = {
  parse(json: any): ContainerAppResponse {
    return {
      ...extraProperties(json, [
        "available_replicas",
        "conditions",
        "created_at",
        "description",
        "desired_replicas",
        "endpoint",
        "endpoints",
        "harbor_id",
        "id",
        "name",
        "organization_id",
        "phase",
        "ram_mib",
        "replicas",
        "slug",
        "source",
        "storage_gib",
        "tags",
        "updated_at",
        "updated_ready_replicas",
        "updated_replicas",
        "vcpu_millis",
      ]),
      availableReplicas: json["available_replicas"],
      conditions: json["conditions"],
      createdAt: parseDateTime(json["created_at"]),
      description: json["description"],
      desiredReplicas: json["desired_replicas"],
      endpoint: json["endpoint"],
      endpoints: json["endpoints"],
      harborId: json["harbor_id"],
      id: json["id"],
      name: json["name"],
      organizationId: json["organization_id"],
      phase: json["phase"],
      ramMib: json["ram_mib"],
      replicas: json["replicas"],
      slug: json["slug"],
      source:
        json["source"] != null
          ? ResourceOriginSerializer.parse(json["source"])
          : json["source"],
      storageGib: json["storage_gib"],
      tags: json["tags"],
      updatedAt: parseDateTime(json["updated_at"]),
      updatedReadyReplicas: json["updated_ready_replicas"],
      updatedReplicas: json["updated_replicas"],
      vcpuMillis: json["vcpu_millis"],
    };
  },

  serialize(value: ContainerAppResponse): any {
    return {
      ...extraProperties(value, [
        "availableReplicas",
        "conditions",
        "createdAt",
        "description",
        "desiredReplicas",
        "endpoint",
        "endpoints",
        "harborId",
        "id",
        "name",
        "organizationId",
        "phase",
        "ramMib",
        "replicas",
        "slug",
        "source",
        "storageGib",
        "tags",
        "updatedAt",
        "updatedReadyReplicas",
        "updatedReplicas",
        "vcpuMillis",
      ]),
      available_replicas: value.availableReplicas,
      conditions: value.conditions,
      created_at: value.createdAt,
      description: value.description,
      desired_replicas: value.desiredReplicas,
      endpoint: value.endpoint,
      endpoints: value.endpoints,
      harbor_id: value.harborId,
      id: value.id,
      name: value.name,
      organization_id: value.organizationId,
      phase: value.phase,
      ram_mib: value.ramMib,
      replicas: value.replicas,
      slug: value.slug,
      source:
        value.source != null
          ? ResourceOriginSerializer.serialize(value.source)
          : value.source,
      storage_gib: value.storageGib,
      tags: value.tags,
      updated_at: value.updatedAt,
      updated_ready_replicas: value.updatedReadyReplicas,
      updated_replicas: value.updatedReplicas,
      vcpu_millis: value.vcpuMillis,
    };
  },
};
