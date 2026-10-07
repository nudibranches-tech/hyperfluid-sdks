// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
import {
  type ComputeDockPartitionStatus,
  ComputeDockPartitionStatusSerializer,
} from "./computeDockPartitionStatus.js";

export interface ComputeDockResponse {
  createdAt: Date;
  description?: string | null | undefined;
  enabled: boolean;
  engine: string;
  harborId: string;
  id: string;
  name: string;
  organizationId: string;
  partitions?: ComputeDockPartitionStatus[] | null | undefined;
  phase?: string | null | undefined;
  restEndpoint?: string | null | undefined;
  slug: string;
  sshEndpoint?: string | null | undefined;
  tags: string[];
  updatedAt: Date;
}

/** Converts `ComputeDockResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ComputeDockResponseSerializer = {
  parse(json: any): ComputeDockResponse {
    return {
      ...extraProperties(json, [
        "created_at",
        "description",
        "enabled",
        "engine",
        "harbor_id",
        "id",
        "name",
        "organization_id",
        "partitions",
        "phase",
        "rest_endpoint",
        "slug",
        "ssh_endpoint",
        "tags",
        "updated_at",
      ]),
      createdAt: parseDateTime(json["created_at"]),
      description: json["description"],
      enabled: json["enabled"],
      engine: json["engine"],
      harborId: json["harbor_id"],
      id: json["id"],
      name: json["name"],
      organizationId: json["organization_id"],
      partitions:
        json["partitions"] != null
          ? json["partitions"].map((item: any) =>
              ComputeDockPartitionStatusSerializer.parse(item)
            )
          : json["partitions"],
      phase: json["phase"],
      restEndpoint: json["rest_endpoint"],
      slug: json["slug"],
      sshEndpoint: json["ssh_endpoint"],
      tags: json["tags"],
      updatedAt: parseDateTime(json["updated_at"]),
    };
  },

  serialize(value: ComputeDockResponse): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "description",
        "enabled",
        "engine",
        "harborId",
        "id",
        "name",
        "organizationId",
        "partitions",
        "phase",
        "restEndpoint",
        "slug",
        "sshEndpoint",
        "tags",
        "updatedAt",
      ]),
      created_at: value.createdAt,
      description: value.description,
      enabled: value.enabled,
      engine: value.engine,
      harbor_id: value.harborId,
      id: value.id,
      name: value.name,
      organization_id: value.organizationId,
      partitions:
        value.partitions != null
          ? value.partitions.map((item: any) =>
              ComputeDockPartitionStatusSerializer.serialize(item)
            )
          : value.partitions,
      phase: value.phase,
      rest_endpoint: value.restEndpoint,
      slug: value.slug,
      ssh_endpoint: value.sshEndpoint,
      tags: value.tags,
      updated_at: value.updatedAt,
    };
  },
};
