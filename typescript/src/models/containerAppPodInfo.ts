// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodeString,
} from "../decode.js";

export interface ContainerAppPodInfo {
  /**
   * Name of the container `status_reason`/`status_message` describe, when
   * it names an init container specifically (e.g. `Init:0/1` surfaces as
   * "blocked on init container `bootstrap-oidc`" rather than a bare
   * phase). `None` when the app has no init containers, every init
   * container has already completed, or the pod is ready.
   */
  blockingContainer?: string | null | undefined;
  /**
   * Every container this pod actually has, app container first then init
   * containers in declared order (`pod_container_names`). The log-picker
   * UI builds its options from here, not from the CRD's current spec, so
   * an older or newer pod mid-rollout only ever offers containers it
   * really has.
   */
  containers: string[];
  /**
   * The main container's image reference as Kubernetes resolved it. May
   * still be a tag rather than a digest. Empty until the container has
   * reported a status.
   */
  image: string;
  /**
   * The digest this pod is actually running (`sha256:...`), read from the
   * main container's live status. Absent while the container is still
   * being created or pulled, or if the reported value carries no digest
   * at all.
   */
  imageId?: string | null | undefined;
  name: string;
  phase: string;
  ready: boolean;
  restarts: number;
  startedAt?: string | null | undefined;
  /**
   * True = still starting up (no readiness verdict yet, e.g.
   * ContainerCreating / PodInitializing); False = container running but
   * probe actively failing / unready; None when `ready == true`.
   */
  starting?: boolean | null | undefined;
  /**
   * Longer human-readable explanation (waiting.message / prior-termination
   * detail / Ready-condition message). None when `ready == true`.
   */
  statusMessage?: string | null | undefined;
  /**
   * Short, machine-ish reason a non-ready instance is unhealthy, e.g.
   * "ContainerCreating", "CrashLoopBackOff", "ImagePullBackOff",
   * "ContainersNotReady". None when `ready == true`.
   */
  statusReason?: string | null | undefined;
}

/** Converts `ContainerAppPodInfo` values from (`parse`) and to (`serialize`) their JSON form. */
export const ContainerAppPodInfoSerializer = {
  parse(json: any, path = "$"): ContainerAppPodInfo {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "blocking_container",
        "containers",
        "image",
        "image_id",
        "name",
        "phase",
        "ready",
        "restarts",
        "started_at",
        "starting",
        "status_message",
        "status_reason",
      ]),
      blockingContainer:
        json["blocking_container"] != null
          ? decodeString(json["blocking_container"], path, "blocking_container")
          : json["blocking_container"],
      containers: decodeList(
        json["containers"],
        path,
        "containers",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      image: decodeString(json["image"], path, "image"),
      imageId:
        json["image_id"] != null
          ? decodeString(json["image_id"], path, "image_id")
          : json["image_id"],
      name: decodeString(json["name"], path, "name"),
      phase: decodeString(json["phase"], path, "phase"),
      ready: decodeBoolean(json["ready"], path, "ready"),
      restarts: decodeInteger(json["restarts"], path, "restarts"),
      startedAt:
        json["started_at"] != null
          ? decodeString(json["started_at"], path, "started_at")
          : json["started_at"],
      starting:
        json["starting"] != null
          ? decodeBoolean(json["starting"], path, "starting")
          : json["starting"],
      statusMessage:
        json["status_message"] != null
          ? decodeString(json["status_message"], path, "status_message")
          : json["status_message"],
      statusReason:
        json["status_reason"] != null
          ? decodeString(json["status_reason"], path, "status_reason")
          : json["status_reason"],
    };
  },

  serialize(value: ContainerAppPodInfo): any {
    return {
      ...extraProperties(value, [
        "blockingContainer",
        "containers",
        "image",
        "imageId",
        "name",
        "phase",
        "ready",
        "restarts",
        "startedAt",
        "starting",
        "statusMessage",
        "statusReason",
      ]),
      blocking_container: value.blockingContainer,
      containers: value.containers,
      image: value.image,
      image_id: value.imageId,
      name: value.name,
      phase: value.phase,
      ready: value.ready,
      restarts: value.restarts,
      started_at: value.startedAt,
      starting: value.starting,
      status_message: value.statusMessage,
      status_reason: value.statusReason,
    };
  },
};
