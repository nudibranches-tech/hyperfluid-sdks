// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type ArgocdAutoSync, ArgocdAutoSyncSerializer } from "./argocdAutoSync.js";
import {
  type ArgocdDeployedContainerApp,
  ArgocdDeployedContainerAppSerializer,
} from "./argocdDeployedContainerApp.js";
import {
  type ArgocdHealthStatus,
  ArgocdHealthStatusSerializer,
} from "./argocdHealthStatus.js";
import {
  type ArgocdOperationInfo,
  ArgocdOperationInfoSerializer,
} from "./argocdOperationInfo.js";
import { type ArgocdOrigin, ArgocdOriginSerializer } from "./argocdOrigin.js";
import {
  type ArgocdReadOnlyReason,
  ArgocdReadOnlyReasonSerializer,
} from "./argocdReadOnlyReason.js";
import {
  type ArgocdRevisionLockedReason,
  ArgocdRevisionLockedReasonSerializer,
} from "./argocdRevisionLockedReason.js";
import { type ArgocdSourceInfo, ArgocdSourceInfoSerializer } from "./argocdSourceInfo.js";
import { type ArgocdSyncStatus, ArgocdSyncStatusSerializer } from "./argocdSyncStatus.js";

export interface ArgocdApplicationSummary {
  appNamespace?: string | null | undefined;
  autoSync: ArgocdAutoSync;
  containerApps: ArgocdDeployedContainerApp[];
  health: ArgocdHealthStatus | (string & {});
  /** Argo CD's instance name: `name`, or `<namespace>_<name>`. */
  instance: string;
  name: string;
  operation?: ArgocdOperationInfo | null | undefined;
  origin: ArgocdOrigin;
  readOnlyReason?: (ArgocdReadOnlyReason | (string & {})) | null | undefined;
  revisionLockedReason?: (ArgocdRevisionLockedReason | (string & {})) | null | undefined;
  source: ArgocdSourceInfo;
  sync: ArgocdSyncStatus | (string & {});
  /** Link to the application in the Argo CD UI. */
  uiUrl: string;
}

/** Converts `ArgocdApplicationSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdApplicationSummarySerializer = {
  parse(json: any, path = "$"): ArgocdApplicationSummary {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "app_namespace",
        "auto_sync",
        "container_apps",
        "health",
        "instance",
        "name",
        "operation",
        "origin",
        "read_only_reason",
        "revision_locked_reason",
        "source",
        "sync",
        "ui_url",
      ]),
      appNamespace:
        json["app_namespace"] != null
          ? decodeString(json["app_namespace"], path, "app_namespace")
          : json["app_namespace"],
      autoSync: ArgocdAutoSyncSerializer.parse(
        json["auto_sync"],
        decodePath(path, "auto_sync")
      ),
      containerApps: decodeList(
        json["container_apps"],
        path,
        "container_apps",
        (item: any, p: string, i: number) =>
          ArgocdDeployedContainerAppSerializer.parse(item, decodePath(p, i))
      ),
      health: ArgocdHealthStatusSerializer.parse(
        json["health"],
        decodePath(path, "health")
      ),
      instance: decodeString(json["instance"], path, "instance"),
      name: decodeString(json["name"], path, "name"),
      operation:
        json["operation"] != null
          ? ArgocdOperationInfoSerializer.parse(
              json["operation"],
              decodePath(path, "operation")
            )
          : json["operation"],
      origin: ArgocdOriginSerializer.parse(json["origin"], decodePath(path, "origin")),
      readOnlyReason:
        json["read_only_reason"] != null
          ? ArgocdReadOnlyReasonSerializer.parse(
              json["read_only_reason"],
              decodePath(path, "read_only_reason")
            )
          : json["read_only_reason"],
      revisionLockedReason:
        json["revision_locked_reason"] != null
          ? ArgocdRevisionLockedReasonSerializer.parse(
              json["revision_locked_reason"],
              decodePath(path, "revision_locked_reason")
            )
          : json["revision_locked_reason"],
      source: ArgocdSourceInfoSerializer.parse(
        json["source"],
        decodePath(path, "source")
      ),
      sync: ArgocdSyncStatusSerializer.parse(json["sync"], decodePath(path, "sync")),
      uiUrl: decodeString(json["ui_url"], path, "ui_url"),
    };
  },

  serialize(value: ArgocdApplicationSummary): any {
    return {
      ...extraProperties(value, [
        "appNamespace",
        "autoSync",
        "containerApps",
        "health",
        "instance",
        "name",
        "operation",
        "origin",
        "readOnlyReason",
        "revisionLockedReason",
        "source",
        "sync",
        "uiUrl",
      ]),
      app_namespace: value.appNamespace,
      auto_sync: ArgocdAutoSyncSerializer.serialize(value.autoSync),
      container_apps: value.containerApps.map((item: any) =>
        ArgocdDeployedContainerAppSerializer.serialize(item)
      ),
      health: ArgocdHealthStatusSerializer.serialize(value.health),
      instance: value.instance,
      name: value.name,
      operation:
        value.operation != null
          ? ArgocdOperationInfoSerializer.serialize(value.operation)
          : value.operation,
      origin: ArgocdOriginSerializer.serialize(value.origin),
      read_only_reason:
        value.readOnlyReason != null
          ? ArgocdReadOnlyReasonSerializer.serialize(value.readOnlyReason)
          : value.readOnlyReason,
      revision_locked_reason:
        value.revisionLockedReason != null
          ? ArgocdRevisionLockedReasonSerializer.serialize(value.revisionLockedReason)
          : value.revisionLockedReason,
      source: ArgocdSourceInfoSerializer.serialize(value.source),
      sync: ArgocdSyncStatusSerializer.serialize(value.sync),
      ui_url: value.uiUrl,
    };
  },
};
