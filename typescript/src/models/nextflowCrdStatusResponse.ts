// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type WorkloadEgressStatus,
  WorkloadEgressStatusSerializer,
} from "./workloadEgressStatus.js";
/** Runtime state of a Nextflow environment: its granted buckets, its unresolved allowlists. */
export interface NextflowCrdStatusResponse {
  egress?: WorkloadEgressStatus | null | undefined;
  grantedBuckets: string[];
  message?: string | null | undefined;
  /** `Pending` | `Provisioning` | `Ready` | `Error` | `Unknown`. */
  phase: string;
  runtimeImage?: string | null | undefined;
  /**
   * `status.observedGeneration == metadata.generation`. Without it a spec
   * the platform has not looked at yet and one it has looked at and cannot
   * satisfy render identically - mirrors `AirflowCrdStatusResponse`.
   */
  specObserved: boolean;
  taskNamespace?: string | null | undefined;
  workVolumeCapacity?: string | null | undefined;
}

/** Converts `NextflowCrdStatusResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const NextflowCrdStatusResponseSerializer = {
  parse(json: any, path = "$"): NextflowCrdStatusResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "egress",
        "granted_buckets",
        "message",
        "phase",
        "runtime_image",
        "spec_observed",
        "task_namespace",
        "work_volume_capacity",
      ]),
      egress:
        json["egress"] != null
          ? WorkloadEgressStatusSerializer.parse(
              json["egress"],
              decodePath(path, "egress")
            )
          : json["egress"],
      grantedBuckets: decodeList(
        json["granted_buckets"],
        path,
        "granted_buckets",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      phase: decodeString(json["phase"], path, "phase"),
      runtimeImage:
        json["runtime_image"] != null
          ? decodeString(json["runtime_image"], path, "runtime_image")
          : json["runtime_image"],
      specObserved: decodeBoolean(json["spec_observed"], path, "spec_observed"),
      taskNamespace:
        json["task_namespace"] != null
          ? decodeString(json["task_namespace"], path, "task_namespace")
          : json["task_namespace"],
      workVolumeCapacity:
        json["work_volume_capacity"] != null
          ? decodeString(json["work_volume_capacity"], path, "work_volume_capacity")
          : json["work_volume_capacity"],
    };
  },

  serialize(value: NextflowCrdStatusResponse): any {
    return {
      ...extraProperties(value, [
        "egress",
        "grantedBuckets",
        "message",
        "phase",
        "runtimeImage",
        "specObserved",
        "taskNamespace",
        "workVolumeCapacity",
      ]),
      egress:
        value.egress != null
          ? WorkloadEgressStatusSerializer.serialize(value.egress)
          : value.egress,
      granted_buckets: value.grantedBuckets,
      message: value.message,
      phase: value.phase,
      runtime_image: value.runtimeImage,
      spec_observed: value.specObserved,
      task_namespace: value.taskNamespace,
      work_volume_capacity: value.workVolumeCapacity,
    };
  },
};
