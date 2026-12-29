// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type AirflowUiPermissionsResponse,
  AirflowUiPermissionsResponseSerializer,
} from "./airflowUiPermissionsResponse.js";
import {
  type DagsRefreshResponse,
  DagsRefreshResponseSerializer,
} from "./dagsRefreshResponse.js";
import {
  type WorkloadEgressStatus,
  WorkloadEgressStatusSerializer,
} from "./workloadEgressStatus.js";
/** Runtime state of an Airflow environment: its task namespace, its network mode, its public host. */
export interface AirflowCrdStatusResponse {
  dagBucket?: string | null | undefined;
  dagsRefresh?: DagsRefreshResponse | null | undefined;
  egress?: WorkloadEgressStatus | null | undefined;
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
  /** `status.observedGeneration == metadata.generation`. */
  specObserved: boolean;
  /** Dedicated namespace the environment's task pods run in. */
  taskNamespace?: string | null | undefined;
  uiPermissions?: AirflowUiPermissionsResponse | null | undefined;
  /** Public https URL of the UI; absent until the route is actually serving. */
  webUrl?: string | null | undefined;
}

/** Converts `AirflowCrdStatusResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AirflowCrdStatusResponseSerializer = {
  parse(json: any, path = "$"): AirflowCrdStatusResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "dag_bucket",
        "dags_refresh",
        "egress",
        "message",
        "network_mode",
        "phase",
        "public_host",
        "service_account",
        "spec_observed",
        "task_namespace",
        "ui_permissions",
        "web_url",
      ]),
      dagBucket:
        json["dag_bucket"] != null
          ? decodeString(json["dag_bucket"], path, "dag_bucket")
          : json["dag_bucket"],
      dagsRefresh:
        json["dags_refresh"] != null
          ? DagsRefreshResponseSerializer.parse(
              json["dags_refresh"],
              decodePath(path, "dags_refresh")
            )
          : json["dags_refresh"],
      egress:
        json["egress"] != null
          ? WorkloadEgressStatusSerializer.parse(
              json["egress"],
              decodePath(path, "egress")
            )
          : json["egress"],
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      networkMode:
        json["network_mode"] != null
          ? decodeString(json["network_mode"], path, "network_mode")
          : json["network_mode"],
      phase: decodeString(json["phase"], path, "phase"),
      publicHost:
        json["public_host"] != null
          ? decodeString(json["public_host"], path, "public_host")
          : json["public_host"],
      serviceAccount:
        json["service_account"] != null
          ? decodeString(json["service_account"], path, "service_account")
          : json["service_account"],
      specObserved: decodeBoolean(json["spec_observed"], path, "spec_observed"),
      taskNamespace:
        json["task_namespace"] != null
          ? decodeString(json["task_namespace"], path, "task_namespace")
          : json["task_namespace"],
      uiPermissions:
        json["ui_permissions"] != null
          ? AirflowUiPermissionsResponseSerializer.parse(
              json["ui_permissions"],
              decodePath(path, "ui_permissions")
            )
          : json["ui_permissions"],
      webUrl:
        json["web_url"] != null
          ? decodeString(json["web_url"], path, "web_url")
          : json["web_url"],
    };
  },

  serialize(value: AirflowCrdStatusResponse): any {
    return {
      ...extraProperties(value, [
        "dagBucket",
        "dagsRefresh",
        "egress",
        "message",
        "networkMode",
        "phase",
        "publicHost",
        "serviceAccount",
        "specObserved",
        "taskNamespace",
        "uiPermissions",
        "webUrl",
      ]),
      dag_bucket: value.dagBucket,
      dags_refresh:
        value.dagsRefresh != null
          ? DagsRefreshResponseSerializer.serialize(value.dagsRefresh)
          : value.dagsRefresh,
      egress:
        value.egress != null
          ? WorkloadEgressStatusSerializer.serialize(value.egress)
          : value.egress,
      message: value.message,
      network_mode: value.networkMode,
      phase: value.phase,
      public_host: value.publicHost,
      service_account: value.serviceAccount,
      spec_observed: value.specObserved,
      task_namespace: value.taskNamespace,
      ui_permissions:
        value.uiPermissions != null
          ? AirflowUiPermissionsResponseSerializer.serialize(value.uiPermissions)
          : value.uiPermissions,
      web_url: value.webUrl,
    };
  },
};
