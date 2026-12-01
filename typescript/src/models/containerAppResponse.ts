// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type ResourceOrigin, ResourceOriginSerializer } from "./resourceOrigin.js";
import {
  type WorkloadPlacementView,
  WorkloadPlacementViewSerializer,
} from "./workloadPlacementView.js";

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
  /**
   * The image reference the app runs, from its CRD: `spec.image`, or the
   * image its Git source resolved. Populated on list only. Absent when the
   * CRD could not be read, when a Git source has resolved nothing yet, and
   * for a freshly created app until the operator has written its console id
   * back to the CRD status (that id is what the CRD is matched on).
   */
  image?: string | null | undefined;
  name: string;
  organizationId: string;
  phase?: string | null | undefined;
  placement?: WorkloadPlacementView | null | undefined;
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
  parse(json: any, path = "$"): ContainerAppResponse {
    decodeObject(json, path);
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
        "image",
        "name",
        "organization_id",
        "phase",
        "placement",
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
      availableReplicas: decodeInteger(
        json["available_replicas"],
        path,
        "available_replicas"
      ),
      conditions: json["conditions"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      desiredReplicas: decodeInteger(json["desired_replicas"], path, "desired_replicas"),
      endpoint:
        json["endpoint"] != null
          ? decodeString(json["endpoint"], path, "endpoint")
          : json["endpoint"],
      endpoints:
        json["endpoints"] != null
          ? decodeList(
              json["endpoints"],
              path,
              "endpoints",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      id: decodeString(json["id"], path, "id"),
      image:
        json["image"] != null
          ? decodeString(json["image"], path, "image")
          : json["image"],
      name: decodeString(json["name"], path, "name"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      phase:
        json["phase"] != null
          ? decodeString(json["phase"], path, "phase")
          : json["phase"],
      placement:
        json["placement"] != null
          ? WorkloadPlacementViewSerializer.parse(
              json["placement"],
              decodePath(path, "placement")
            )
          : json["placement"],
      ramMib: decodeInteger(json["ram_mib"], path, "ram_mib"),
      replicas: decodeInteger(json["replicas"], path, "replicas"),
      slug: decodeString(json["slug"], path, "slug"),
      source:
        json["source"] != null
          ? ResourceOriginSerializer.parse(json["source"], decodePath(path, "source"))
          : json["source"],
      storageGib: decodeInteger(json["storage_gib"], path, "storage_gib"),
      tags: decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
      updatedReadyReplicas: decodeInteger(
        json["updated_ready_replicas"],
        path,
        "updated_ready_replicas"
      ),
      updatedReplicas: decodeInteger(json["updated_replicas"], path, "updated_replicas"),
      vcpuMillis: decodeInteger(json["vcpu_millis"], path, "vcpu_millis"),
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
        "image",
        "name",
        "organizationId",
        "phase",
        "placement",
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
      image: value.image,
      name: value.name,
      organization_id: value.organizationId,
      phase: value.phase,
      placement:
        value.placement != null
          ? WorkloadPlacementViewSerializer.serialize(value.placement)
          : value.placement,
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
