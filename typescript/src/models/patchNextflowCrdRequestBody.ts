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
/**
 * The `storage`/`egress`/`scm`/`head`/`task_quota` fields below are
 * `Option<Option<T>>` (the `double_option` deserializer distinguishes
 * omitted / `null` / a value) and, like every other `Option<Struct>` field
 * in this crate, render in the generated OpenAPI as
 * `{"$ref": ..., "nullable": true}`.
 */
export interface PatchNextflowCrdRequestBody {
  /**
   * Replace the environment's bucket list. Omitted = unchanged; an empty
   * list clears it.
   */
  buckets?: string[] | null | undefined;
  /**
   * Replace the environment's Nextflow config text. Omitted = unchanged;
   * `null` (or an empty string) clears it.
   */
  config?: string | null | undefined;
  /** Optional description. */
  description?: string | null | undefined;
  egress?: NextflowEgressRequest | null | undefined;
  head?: NextflowHeadRequest | null | undefined;
  /**
   * Override the platform Nextflow runtime image. Omitted = unchanged;
   * `null` (or an empty string) clears the pin back to the platform
   * default.
   */
  runtimeImage?: string | null | undefined;
  scm?: NextflowScmRequest | null | undefined;
  storage?: NextflowStorageRequest | null | undefined;
  /**
   * User-defined tags, under the platform
   * tag rule: at most 20, each 1 to 64 bytes; the tags already stored are
   * accepted as they are.
   */
  tags?: string[] | null | undefined;
  taskQuota?: NextflowTaskQuotaRequest | null | undefined;
}

/** Converts `PatchNextflowCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const PatchNextflowCrdRequestBodySerializer = {
  parse(json: any, path = "$"): PatchNextflowCrdRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "buckets",
        "config",
        "description",
        "egress",
        "head",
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
          : json["buckets"],
      config:
        json["config"] != null
          ? decodeString(json["config"], path, "config")
          : json["config"],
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
          : json["tags"],
      taskQuota:
        json["task_quota"] != null
          ? NextflowTaskQuotaRequestSerializer.parse(
              json["task_quota"],
              decodePath(path, "task_quota")
            )
          : json["task_quota"],
    };
  },

  serialize(value: PatchNextflowCrdRequestBody): any {
    return {
      ...extraProperties(value, [
        "buckets",
        "config",
        "description",
        "egress",
        "head",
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
