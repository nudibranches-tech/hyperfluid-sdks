// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * One pod of an Airflow environment — a platform component in the Harbor
 * namespace, or a KubernetesExecutor task pod in the environment's task
 * namespace.
 */
export interface AirflowPodResponse {
  /**
   * `api-server` | `scheduler` | `dag-processor` | `triggerer` |
   * `db-migrate` | `task`.
   */
  component: string;
  name: string;
  /**
   * Namespace the pod runs in (components: the Harbor workload namespace;
   * tasks: the environment's task namespace).
   */
  namespace: string;
  /** Pod phase, or `Terminating` while a deletion is pending. */
  phase: string;
  ready: boolean;
  restarts: number;
  startedAt?: string | null | undefined;
  /**
   * Why a non-ready pod is unhealthy — `"<reason>: <message>"` (e.g.
   * `CrashLoopBackOff: back-off 5m0s restarting failed container…`). `None`
   * when ready.
   */
  statusDetail?: string | null | undefined;
}

/** Converts `AirflowPodResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AirflowPodResponseSerializer = {
  parse(json: any, path = "$"): AirflowPodResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "component",
        "name",
        "namespace",
        "phase",
        "ready",
        "restarts",
        "started_at",
        "status_detail",
      ]),
      component: decodeString(json["component"], path, "component"),
      name: decodeString(json["name"], path, "name"),
      namespace: decodeString(json["namespace"], path, "namespace"),
      phase: decodeString(json["phase"], path, "phase"),
      ready: decodeBoolean(json["ready"], path, "ready"),
      restarts: decodeInteger(json["restarts"], path, "restarts"),
      startedAt:
        json["started_at"] != null
          ? decodeString(json["started_at"], path, "started_at")
          : json["started_at"],
      statusDetail:
        json["status_detail"] != null
          ? decodeString(json["status_detail"], path, "status_detail")
          : json["status_detail"],
    };
  },

  serialize(value: AirflowPodResponse): any {
    return {
      ...extraProperties(value, [
        "component",
        "name",
        "namespace",
        "phase",
        "ready",
        "restarts",
        "startedAt",
        "statusDetail",
      ]),
      component: value.component,
      name: value.name,
      namespace: value.namespace,
      phase: value.phase,
      ready: value.ready,
      restarts: value.restarts,
      started_at: value.startedAt,
      status_detail: value.statusDetail,
    };
  },
};
