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
  type NextflowRunCountsResponse,
  NextflowRunCountsResponseSerializer,
} from "./nextflowRunCountsResponse.js";

export interface NextflowResponse {
  /**
   * Whether the environment may currently accept a new run: not in
   * `Error` phase, and (when known - the CR is only read on the
   * single-item paths, never per row on the list) not being deleted.
   */
  acceptsRuns: boolean;
  createdAt: Date;
  description: string;
  harborId: string;
  id: string;
  name: string;
  organizationId: string;
  resolvedRuntimeImage?: string | null | undefined;
  runCounts: NextflowRunCountsResponse;
  runtimeImage?: string | null | undefined;
  slug: string;
  status: string;
  storageSize?: string | null | undefined;
  tags: string[];
  taskNamespace?: string | null | undefined;
  updatedAt: Date;
  workVolumeCapacity?: string | null | undefined;
}

/** Converts `NextflowResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const NextflowResponseSerializer = {
  parse(json: any, path = "$"): NextflowResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "accepts_runs",
        "created_at",
        "description",
        "harbor_id",
        "id",
        "name",
        "organization_id",
        "resolved_runtime_image",
        "run_counts",
        "runtime_image",
        "slug",
        "status",
        "storage_size",
        "tags",
        "task_namespace",
        "updated_at",
        "work_volume_capacity",
      ]),
      acceptsRuns: decodeBoolean(json["accepts_runs"], path, "accepts_runs"),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      description: decodeString(json["description"], path, "description"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      id: decodeString(json["id"], path, "id"),
      name: decodeString(json["name"], path, "name"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      resolvedRuntimeImage:
        json["resolved_runtime_image"] != null
          ? decodeString(json["resolved_runtime_image"], path, "resolved_runtime_image")
          : json["resolved_runtime_image"],
      runCounts: NextflowRunCountsResponseSerializer.parse(
        json["run_counts"],
        decodePath(path, "run_counts")
      ),
      runtimeImage:
        json["runtime_image"] != null
          ? decodeString(json["runtime_image"], path, "runtime_image")
          : json["runtime_image"],
      slug: decodeString(json["slug"], path, "slug"),
      status: decodeString(json["status"], path, "status"),
      storageSize:
        json["storage_size"] != null
          ? decodeString(json["storage_size"], path, "storage_size")
          : json["storage_size"],
      tags: decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
      taskNamespace:
        json["task_namespace"] != null
          ? decodeString(json["task_namespace"], path, "task_namespace")
          : json["task_namespace"],
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
      workVolumeCapacity:
        json["work_volume_capacity"] != null
          ? decodeString(json["work_volume_capacity"], path, "work_volume_capacity")
          : json["work_volume_capacity"],
    };
  },

  serialize(value: NextflowResponse): any {
    return {
      ...extraProperties(value, [
        "acceptsRuns",
        "createdAt",
        "description",
        "harborId",
        "id",
        "name",
        "organizationId",
        "resolvedRuntimeImage",
        "runCounts",
        "runtimeImage",
        "slug",
        "status",
        "storageSize",
        "tags",
        "taskNamespace",
        "updatedAt",
        "workVolumeCapacity",
      ]),
      accepts_runs: value.acceptsRuns,
      created_at: value.createdAt,
      description: value.description,
      harbor_id: value.harborId,
      id: value.id,
      name: value.name,
      organization_id: value.organizationId,
      resolved_runtime_image: value.resolvedRuntimeImage,
      run_counts: NextflowRunCountsResponseSerializer.serialize(value.runCounts),
      runtime_image: value.runtimeImage,
      slug: value.slug,
      status: value.status,
      storage_size: value.storageSize,
      tags: value.tags,
      task_namespace: value.taskNamespace,
      updated_at: value.updatedAt,
      work_volume_capacity: value.workVolumeCapacity,
    };
  },
};
