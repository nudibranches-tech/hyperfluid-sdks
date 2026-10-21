// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";
/** A single scanned container in a `WorkloadDetail`. */
export interface ContainerRow {
  container: string;
  imageDigest?: string | null | undefined;
  imageRef: string;
  initContainer: boolean;
  /**
   * Platform machinery rather than the organization's own container.
   * Always `false` in an organization-facing response (those rows are
   * filtered out, see [`Audience`]); the cockpit renders it as a badge.
   */
  internal: boolean;
  lastTerminationExitCode?: number | null | undefined;
  lastTerminationReason?: string | null | undefined;
  node?: string | null | undefined;
  pod: string;
  podPhase: string;
  podReason?: string | null | undefined;
  ready: boolean;
  restartCount: number;
  runtimeClass?: string | null | undefined;
  waitingReason?: string | null | undefined;
}

/** Converts `ContainerRow` values from (`parse`) and to (`serialize`) their JSON form. */
export const ContainerRowSerializer = {
  parse(json: any, path = "$"): ContainerRow {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "container",
        "image_digest",
        "image_ref",
        "init_container",
        "internal",
        "last_termination_exit_code",
        "last_termination_reason",
        "node",
        "pod",
        "pod_phase",
        "pod_reason",
        "ready",
        "restart_count",
        "runtime_class",
        "waiting_reason",
      ]),
      container: decodeString(json["container"], path, "container"),
      imageDigest:
        json["image_digest"] != null
          ? decodeString(json["image_digest"], path, "image_digest")
          : json["image_digest"],
      imageRef: decodeString(json["image_ref"], path, "image_ref"),
      initContainer: decodeBoolean(json["init_container"], path, "init_container"),
      internal: decodeBoolean(json["internal"], path, "internal"),
      lastTerminationExitCode:
        json["last_termination_exit_code"] != null
          ? decodeInteger(
              json["last_termination_exit_code"],
              path,
              "last_termination_exit_code"
            )
          : json["last_termination_exit_code"],
      lastTerminationReason:
        json["last_termination_reason"] != null
          ? decodeString(json["last_termination_reason"], path, "last_termination_reason")
          : json["last_termination_reason"],
      node:
        json["node"] != null ? decodeString(json["node"], path, "node") : json["node"],
      pod: decodeString(json["pod"], path, "pod"),
      podPhase: decodeString(json["pod_phase"], path, "pod_phase"),
      podReason:
        json["pod_reason"] != null
          ? decodeString(json["pod_reason"], path, "pod_reason")
          : json["pod_reason"],
      ready: decodeBoolean(json["ready"], path, "ready"),
      restartCount: decodeInteger(json["restart_count"], path, "restart_count"),
      runtimeClass:
        json["runtime_class"] != null
          ? decodeString(json["runtime_class"], path, "runtime_class")
          : json["runtime_class"],
      waitingReason:
        json["waiting_reason"] != null
          ? decodeString(json["waiting_reason"], path, "waiting_reason")
          : json["waiting_reason"],
    };
  },

  serialize(value: ContainerRow): any {
    return {
      ...extraProperties(value, [
        "container",
        "imageDigest",
        "imageRef",
        "initContainer",
        "internal",
        "lastTerminationExitCode",
        "lastTerminationReason",
        "node",
        "pod",
        "podPhase",
        "podReason",
        "ready",
        "restartCount",
        "runtimeClass",
        "waitingReason",
      ]),
      container: value.container,
      image_digest: value.imageDigest,
      image_ref: value.imageRef,
      init_container: value.initContainer,
      internal: value.internal,
      last_termination_exit_code: value.lastTerminationExitCode,
      last_termination_reason: value.lastTerminationReason,
      node: value.node,
      pod: value.pod,
      pod_phase: value.podPhase,
      pod_reason: value.podReason,
      ready: value.ready,
      restart_count: value.restartCount,
      runtime_class: value.runtimeClass,
      waiting_reason: value.waitingReason,
    };
  },
};
