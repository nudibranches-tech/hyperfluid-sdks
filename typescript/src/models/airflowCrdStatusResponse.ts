// this file is @generated
import { extraProperties } from "../json.js";
/**
 * Operator-owned runtime state read straight off the `Airflow` CR status —
 * the fields the console DB does not cache (task namespace, network mode,
 * public host) travel through here.
 */
export interface AirflowCrdStatusResponse {
  dagBucket?: string | null | undefined;
  message?: string | null | undefined;
  /** `ingress` or `httproute`. */
  networkMode?: string | null | undefined;
  /** `Pending` | `Provisioning` | `Running` | `Sleeping` | `Error` | `Unknown`. */
  phase: string;
  /**
   * Composed public hostname (`<label>.af.<base>`), identical in both
   * network modes.
   */
  publicHost?: string | null | undefined;
  serviceAccount?: string | null | undefined;
  /**
   * `status.observedGeneration == metadata.generation`. Without it a spec
   * the operator has not looked at yet and one it has looked at and cannot
   * satisfy render identically, and a `waitReady`-style poller cannot tell
   * a pre-patch read of `phase`/`message` from a converged one — mirrors
   * `AirflowConnectionResponse::spec_observed` for the same reason.
   */
  specObserved: boolean;
  /** Dedicated namespace the environment's task pods run in. */
  taskNamespace?: string | null | undefined;
  /**
   * Names from `egress.allowlists` the operator's last reconcile could not
   * resolve to an `EgressAllowlist` of this Harbor. Empty is the healthy
   * case; a name here reaches the task policy as nothing at all.
   */
  unresolvedAllowlists: string[];
  /** Public https URL of the UI; absent until the route is actually serving. */
  webUrl?: string | null | undefined;
}

/** Converts `AirflowCrdStatusResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AirflowCrdStatusResponseSerializer = {
  parse(json: any): AirflowCrdStatusResponse {
    return {
      ...extraProperties(json, [
        "dag_bucket",
        "message",
        "network_mode",
        "phase",
        "public_host",
        "service_account",
        "spec_observed",
        "task_namespace",
        "unresolved_allowlists",
        "web_url",
      ]),
      dagBucket: json["dag_bucket"],
      message: json["message"],
      networkMode: json["network_mode"],
      phase: json["phase"],
      publicHost: json["public_host"],
      serviceAccount: json["service_account"],
      specObserved: json["spec_observed"],
      taskNamespace: json["task_namespace"],
      unresolvedAllowlists: json["unresolved_allowlists"],
      webUrl: json["web_url"],
    };
  },

  serialize(value: AirflowCrdStatusResponse): any {
    return {
      ...extraProperties(value, [
        "dagBucket",
        "message",
        "networkMode",
        "phase",
        "publicHost",
        "serviceAccount",
        "specObserved",
        "taskNamespace",
        "unresolvedAllowlists",
        "webUrl",
      ]),
      dag_bucket: value.dagBucket,
      message: value.message,
      network_mode: value.networkMode,
      phase: value.phase,
      public_host: value.publicHost,
      service_account: value.serviceAccount,
      spec_observed: value.specObserved,
      task_namespace: value.taskNamespace,
      unresolved_allowlists: value.unresolvedAllowlists,
      web_url: value.webUrl,
    };
  },
};
