// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodeString } from "../decode.js";
/**
 * Operator-owned runtime state read straight off the `Nextflow` CR status -
 * the fields the console DB does not cache (granted buckets, unresolved
 * allowlists) travel through here.
 */
export interface NextflowCrdStatusResponse {
  grantedBuckets: string[];
  message?: string | null | undefined;
  /** `Pending` | `Provisioning` | `Ready` | `Error` | `Unknown`. */
  phase: string;
  runtimeImage?: string | null | undefined;
  /**
   * `status.observedGeneration == metadata.generation`. Without it a spec
   * the operator has not looked at yet and one it has looked at and cannot
   * satisfy render identically - mirrors `AirflowCrdStatusResponse`.
   */
  specObserved: boolean;
  taskNamespace?: string | null | undefined;
  unresolvedAllowlists: string[];
  workVolumeCapacity?: string | null | undefined;
}

/** Converts `NextflowCrdStatusResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const NextflowCrdStatusResponseSerializer = {
  parse(json: any, path = "$"): NextflowCrdStatusResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "granted_buckets",
        "message",
        "phase",
        "runtime_image",
        "spec_observed",
        "task_namespace",
        "unresolved_allowlists",
        "work_volume_capacity",
      ]),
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
      unresolvedAllowlists: decodeList(
        json["unresolved_allowlists"],
        path,
        "unresolved_allowlists",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      workVolumeCapacity:
        json["work_volume_capacity"] != null
          ? decodeString(json["work_volume_capacity"], path, "work_volume_capacity")
          : json["work_volume_capacity"],
    };
  },

  serialize(value: NextflowCrdStatusResponse): any {
    return {
      ...extraProperties(value, [
        "grantedBuckets",
        "message",
        "phase",
        "runtimeImage",
        "specObserved",
        "taskNamespace",
        "unresolvedAllowlists",
        "workVolumeCapacity",
      ]),
      granted_buckets: value.grantedBuckets,
      message: value.message,
      phase: value.phase,
      runtime_image: value.runtimeImage,
      spec_observed: value.specObserved,
      task_namespace: value.taskNamespace,
      unresolved_allowlists: value.unresolvedAllowlists,
      work_volume_capacity: value.workVolumeCapacity,
    };
  },
};
