// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type NextflowEgressRequest,
  NextflowEgressRequestSerializer,
} from "./nextflowEgressRequest.js";
import {
  type NextflowHeadRequest,
  NextflowHeadRequestSerializer,
} from "./nextflowHeadRequest.js";
import {
  type NextflowScmRequest,
  NextflowScmRequestSerializer,
} from "./nextflowScmRequest.js";
import {
  type NextflowStorageRequest,
  NextflowStorageRequestSerializer,
} from "./nextflowStorageRequest.js";
import {
  type NextflowTaskQuotaRequest,
  NextflowTaskQuotaRequestSerializer,
} from "./nextflowTaskQuotaRequest.js";

export interface CreateNextflowCrdRequestBody {
  /** Harbor buckets the head may read and write (ADR-0050 §6). */
  buckets?: string[] | undefined;
  /**
   * Nextflow configuration applied to every run of the environment.
   * Capped at `validation::MAX_CONFIG_BYTES`.
   */
  config?: string | undefined;
  /** Optional description (DB-only, not stored in the CRD). */
  description?: string | null | undefined;
  egress?: NextflowEgressRequest | null | undefined;
  head?: NextflowHeadRequest | null | undefined;
  /**
   * Must be a valid slug: lowercase letters, digits, and hyphens only;
   * cannot start or end with a hyphen. Also the environment's CR name, so
   * it must compose into a task namespace under 63 characters.
   */
  name: string;
  /**
   * Override the platform Nextflow runtime image. When omitted, the
   * operator-default image is used. Replaces the platform image wholesale,
   * including its launch wrapper and plugin allowlist.
   */
  runtimeImage?: string | null | undefined;
  scm?: NextflowScmRequest | null | undefined;
  storage?: NextflowStorageRequest | null | undefined;
  /**
   * User-defined tags (DB-only, not stored in the CRD). At most 20, each
   * at most 64 characters.
   */
  tags?: string[] | undefined;
  taskQuota?: NextflowTaskQuotaRequest | null | undefined;
}

/** Converts `CreateNextflowCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateNextflowCrdRequestBodySerializer = {
  parse(json: any, path = "$"): CreateNextflowCrdRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "buckets",
        "config",
        "description",
        "egress",
        "head",
        "name",
        "runtime_image",
        "scm",
        "storage",
        "tags",
        "task_quota",
      ]),
      buckets:
        json["buckets"] != null
          ? decodeList(
              json["buckets"],
              path,
              "buckets",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      config:
        json["config"] != null ? decodeString(json["config"], path, "config") : undefined,
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      egress:
        json["egress"] != null
          ? NextflowEgressRequestSerializer.parse(
              json["egress"],
              decodePath(path, "egress")
            )
          : json["egress"],
      head:
        json["head"] != null
          ? NextflowHeadRequestSerializer.parse(json["head"], decodePath(path, "head"))
          : json["head"],
      name: decodeString(json["name"], path, "name"),
      runtimeImage:
        json["runtime_image"] != null
          ? decodeString(json["runtime_image"], path, "runtime_image")
          : json["runtime_image"],
      scm:
        json["scm"] != null
          ? NextflowScmRequestSerializer.parse(json["scm"], decodePath(path, "scm"))
          : json["scm"],
      storage:
        json["storage"] != null
          ? NextflowStorageRequestSerializer.parse(
              json["storage"],
              decodePath(path, "storage")
            )
          : json["storage"],
      tags:
        json["tags"] != null
          ? decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : undefined,
      taskQuota:
        json["task_quota"] != null
          ? NextflowTaskQuotaRequestSerializer.parse(
              json["task_quota"],
              decodePath(path, "task_quota")
            )
          : json["task_quota"],
    };
  },

  serialize(value: CreateNextflowCrdRequestBody): any {
    return {
      ...extraProperties(value, [
        "buckets",
        "config",
        "description",
        "egress",
        "head",
        "name",
        "runtimeImage",
        "scm",
        "storage",
        "tags",
        "taskQuota",
      ]),
      buckets: value.buckets,
      config: value.config,
      description: value.description,
      egress:
        value.egress != null
          ? NextflowEgressRequestSerializer.serialize(value.egress)
          : value.egress,
      head:
        value.head != null
          ? NextflowHeadRequestSerializer.serialize(value.head)
          : value.head,
      name: value.name,
      runtime_image: value.runtimeImage,
      scm:
        value.scm != null ? NextflowScmRequestSerializer.serialize(value.scm) : value.scm,
      storage:
        value.storage != null
          ? NextflowStorageRequestSerializer.serialize(value.storage)
          : value.storage,
      tags: value.tags,
      task_quota:
        value.taskQuota != null
          ? NextflowTaskQuotaRequestSerializer.serialize(value.taskQuota)
          : value.taskQuota,
    };
  },
};
