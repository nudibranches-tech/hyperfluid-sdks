// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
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
  parse(json: any, path = "$"): ComputeDockResponse {
    decodeObject(json, path);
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
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      enabled: decodeBoolean(json["enabled"], path, "enabled"),
      engine: decodeString(json["engine"], path, "engine"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      id: decodeString(json["id"], path, "id"),
      name: decodeString(json["name"], path, "name"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      partitions:
        json["partitions"] != null
          ? decodeList(
              json["partitions"],
              path,
              "partitions",
              (item: any, p: string, i: number) =>
                ComputeDockPartitionStatusSerializer.parse(item, decodePath(p, i))
            )
          : json["partitions"],
      phase:
        json["phase"] != null
          ? decodeString(json["phase"], path, "phase")
          : json["phase"],
      restEndpoint:
        json["rest_endpoint"] != null
          ? decodeString(json["rest_endpoint"], path, "rest_endpoint")
          : json["rest_endpoint"],
      slug: decodeString(json["slug"], path, "slug"),
      sshEndpoint:
        json["ssh_endpoint"] != null
          ? decodeString(json["ssh_endpoint"], path, "ssh_endpoint")
          : json["ssh_endpoint"],
      tags: decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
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
