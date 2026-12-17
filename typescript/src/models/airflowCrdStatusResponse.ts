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
  type AirflowUiPermissionsResponse,
  AirflowUiPermissionsResponseSerializer,
} from "./airflowUiPermissionsResponse.js";
import {
  type DagsRefreshResponse,
  DagsRefreshResponseSerializer,
} from "./dagsRefreshResponse.js";
import {
  type ExternalEgressPathResponse,
  ExternalEgressPathResponseSerializer,
} from "./externalEgressPathResponse.js";
/**
 * Operator-owned runtime state read straight off the `Airflow` CR status —
 * the fields the console DB does not cache (task namespace, network mode,
 * public host) travel through here.
 */
export interface AirflowCrdStatusResponse {
  dagBucket?: string | null | undefined;
  dagsRefresh?: DagsRefreshResponse | null | undefined;
  /**
   * The network paths of the environment's custom egress hosts, as the
   * operator last rendered them (`status.externalEgress`). Empty when there
   * is none.
   *
   * Not `required` in the schema: a client generated from this spec must
   * still decode the body of a console that predates the field. Absent
   * means empty.
   */
  externalEgress?: ExternalEgressPathResponse[] | undefined;
  /**
   * Whether `external_egress` was planned from the spec as it is now (C31):
   * `false` only for an environment with host entries (in the spec or
   * published) whose `status.externalEgressGeneration` is absent or differs
   * from `metadata.generation`. While `false`, every spec entry reads
   * pending, and a published entry the spec no longer carries may still be
   * open (an operator that does not plan host entries, or has not yet).
   *
   * Not `required` in the schema, like `external_egress`; absent means
   * current.
   */
  externalEgressCurrent?: boolean | undefined;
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
  uiPermissions?: AirflowUiPermissionsResponse | null | undefined;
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
  parse(json: any, path = "$"): AirflowCrdStatusResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "dag_bucket",
        "dags_refresh",
        "external_egress",
        "external_egress_current",
        "message",
        "network_mode",
        "phase",
        "public_host",
        "service_account",
        "spec_observed",
        "task_namespace",
        "ui_permissions",
        "unresolved_allowlists",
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
      externalEgress:
        json["external_egress"] != null
          ? decodeList(
              json["external_egress"],
              path,
              "external_egress",
              (item: any, p: string, i: number) =>
                ExternalEgressPathResponseSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      externalEgressCurrent:
        json["external_egress_current"] != null
          ? decodeBoolean(
              json["external_egress_current"],
              path,
              "external_egress_current"
            )
          : undefined,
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
      unresolvedAllowlists: decodeList(
        json["unresolved_allowlists"],
        path,
        "unresolved_allowlists",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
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
        "externalEgress",
        "externalEgressCurrent",
        "message",
        "networkMode",
        "phase",
        "publicHost",
        "serviceAccount",
        "specObserved",
        "taskNamespace",
        "uiPermissions",
        "unresolvedAllowlists",
        "webUrl",
      ]),
      dag_bucket: value.dagBucket,
      dags_refresh:
        value.dagsRefresh != null
          ? DagsRefreshResponseSerializer.serialize(value.dagsRefresh)
          : value.dagsRefresh,
      external_egress:
        value.externalEgress != null
          ? value.externalEgress.map((item: any) =>
              ExternalEgressPathResponseSerializer.serialize(item)
            )
          : undefined,
      external_egress_current: value.externalEgressCurrent,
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
      unresolved_allowlists: value.unresolvedAllowlists,
      web_url: value.webUrl,
    };
  },
};
