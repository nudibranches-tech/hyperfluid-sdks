// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type EffectiveVolumeBackend,
  EffectiveVolumeBackendSerializer,
} from "./effectiveVolumeBackend.js";
import {
  type NextflowCrdStatusResponse,
  NextflowCrdStatusResponseSerializer,
} from "./nextflowCrdStatusResponse.js";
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
 * The live `Nextflow` CRD spec (source of truth in K8s) plus the
 * operator-owned `status`.
 */
export interface NextflowCrdResponse {
  buckets: string[];
  /** Nextflow config text applied to every run; empty = none set. */
  config: string;
  effectiveVolumeBackend?: EffectiveVolumeBackend | null | undefined;
  egress?: NextflowEgressRequest | null | undefined;
  head?: NextflowHeadRequest | null | undefined;
  runtimeImage?: string | null | undefined;
  scm?: NextflowScmRequest | null | undefined;
  status: NextflowCrdStatusResponse;
  storage?: NextflowStorageRequest | null | undefined;
  taskQuota?: NextflowTaskQuotaRequest | null | undefined;
}

/** Converts `NextflowCrdResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const NextflowCrdResponseSerializer = {
  parse(json: any, path = "$"): NextflowCrdResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "buckets",
        "config",
        "effective_volume_backend",
        "egress",
        "head",
        "runtime_image",
        "scm",
        "status",
        "storage",
        "task_quota",
      ]),
      buckets: decodeList(
        json["buckets"],
        path,
        "buckets",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      config: decodeString(json["config"], path, "config"),
      effectiveVolumeBackend:
        json["effective_volume_backend"] != null
          ? EffectiveVolumeBackendSerializer.parse(
              json["effective_volume_backend"],
              decodePath(path, "effective_volume_backend")
            )
          : json["effective_volume_backend"],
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
      status: NextflowCrdStatusResponseSerializer.parse(
        json["status"],
        decodePath(path, "status")
      ),
      storage:
        json["storage"] != null
          ? NextflowStorageRequestSerializer.parse(
              json["storage"],
              decodePath(path, "storage")
            )
          : json["storage"],
      taskQuota:
        json["task_quota"] != null
          ? NextflowTaskQuotaRequestSerializer.parse(
              json["task_quota"],
              decodePath(path, "task_quota")
            )
          : json["task_quota"],
    };
  },

  serialize(value: NextflowCrdResponse): any {
    return {
      ...extraProperties(value, [
        "buckets",
        "config",
        "effectiveVolumeBackend",
        "egress",
        "head",
        "runtimeImage",
        "scm",
        "status",
        "storage",
        "taskQuota",
      ]),
      buckets: value.buckets,
      config: value.config,
      effective_volume_backend:
        value.effectiveVolumeBackend != null
          ? EffectiveVolumeBackendSerializer.serialize(value.effectiveVolumeBackend)
          : value.effectiveVolumeBackend,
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
      status: NextflowCrdStatusResponseSerializer.serialize(value.status),
      storage:
        value.storage != null
          ? NextflowStorageRequestSerializer.serialize(value.storage)
          : value.storage,
      task_quota:
        value.taskQuota != null
          ? NextflowTaskQuotaRequestSerializer.serialize(value.taskQuota)
          : value.taskQuota,
    };
  },
};
