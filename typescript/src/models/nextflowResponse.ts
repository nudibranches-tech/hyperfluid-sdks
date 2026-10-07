// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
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
  parse(json: any): NextflowResponse {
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
      acceptsRuns: json["accepts_runs"],
      createdAt: parseDateTime(json["created_at"]),
      description: json["description"],
      harborId: json["harbor_id"],
      id: json["id"],
      name: json["name"],
      organizationId: json["organization_id"],
      resolvedRuntimeImage: json["resolved_runtime_image"],
      runCounts: NextflowRunCountsResponseSerializer.parse(json["run_counts"]),
      runtimeImage: json["runtime_image"],
      slug: json["slug"],
      status: json["status"],
      storageSize: json["storage_size"],
      tags: json["tags"],
      taskNamespace: json["task_namespace"],
      updatedAt: parseDateTime(json["updated_at"]),
      workVolumeCapacity: json["work_volume_capacity"],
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
