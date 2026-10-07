// this file is @generated
import { extraProperties } from "../json.js";

export interface ContainerAppPodInfo {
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
  parse(json: any): ContainerAppPodInfo {
    return {
      ...extraProperties(json, [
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
      image: json["image"],
      imageId: json["image_id"],
      name: json["name"],
      phase: json["phase"],
      ready: json["ready"],
      restarts: json["restarts"],
      startedAt: json["started_at"],
      starting: json["starting"],
      statusMessage: json["status_message"],
      statusReason: json["status_reason"],
    };
  },

  serialize(value: ContainerAppPodInfo): any {
    return {
      ...extraProperties(value, [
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
