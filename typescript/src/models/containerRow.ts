// this file is @generated
import { extraProperties } from "../json.js";
/** A single scanned container in a `WorkloadDetail`. */
export interface ContainerRow {
  container: string;
  imageDigest?: string | null | undefined;
  imageRef: string;
  initContainer: boolean;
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
  parse(json: any): ContainerRow {
    return {
      ...extraProperties(json, [
        "container",
        "image_digest",
        "image_ref",
        "init_container",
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
      container: json["container"],
      imageDigest: json["image_digest"],
      imageRef: json["image_ref"],
      initContainer: json["init_container"],
      lastTerminationExitCode: json["last_termination_exit_code"],
      lastTerminationReason: json["last_termination_reason"],
      node: json["node"],
      pod: json["pod"],
      podPhase: json["pod_phase"],
      podReason: json["pod_reason"],
      ready: json["ready"],
      restartCount: json["restart_count"],
      runtimeClass: json["runtime_class"],
      waitingReason: json["waiting_reason"],
    };
  },

  serialize(value: ContainerRow): any {
    return {
      ...extraProperties(value, [
        "container",
        "imageDigest",
        "imageRef",
        "initContainer",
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
