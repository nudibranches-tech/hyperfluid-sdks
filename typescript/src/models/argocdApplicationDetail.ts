// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath } from "../decode.js";
import {
  type ArgocdApplicationSummary,
  ArgocdApplicationSummarySerializer,
} from "./argocdApplicationSummary.js";
import { type ArgocdLastSync, ArgocdLastSyncSerializer } from "./argocdLastSync.js";
import { type ArgocdNotice, ArgocdNoticeSerializer } from "./argocdNotice.js";
import {
  type ArgocdRevisionOverride,
  ArgocdRevisionOverrideSerializer,
} from "./argocdRevisionOverride.js";

export interface ArgocdApplicationDetail extends ArgocdApplicationSummary {
  /** Only a standalone application that is not read-only can be deleted. */
  canDelete: boolean;
  lastSync?: ArgocdLastSync | null | undefined;
  notice?: ArgocdNotice | null | undefined;
  revisionOverride?: ArgocdRevisionOverride | null | undefined;
}

/** Converts `ArgocdApplicationDetail` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdApplicationDetailSerializer = {
  parse(json: any, path = "$"): ArgocdApplicationDetail {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "can_delete",
        "last_sync",
        "notice",
        "revision_override",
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
      ...pickProperties(ArgocdApplicationSummarySerializer.parse(json, path), [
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
      canDelete: decodeBoolean(json["can_delete"], path, "can_delete"),
      lastSync:
        json["last_sync"] != null
          ? ArgocdLastSyncSerializer.parse(
              json["last_sync"],
              decodePath(path, "last_sync")
            )
          : json["last_sync"],
      notice:
        json["notice"] != null
          ? ArgocdNoticeSerializer.parse(json["notice"], decodePath(path, "notice"))
          : json["notice"],
      revisionOverride:
        json["revision_override"] != null
          ? ArgocdRevisionOverrideSerializer.parse(
              json["revision_override"],
              decodePath(path, "revision_override")
            )
          : json["revision_override"],
    };
  },

  serialize(value: ArgocdApplicationDetail): any {
    return {
      ...extraProperties(value, [
        "canDelete",
        "lastSync",
        "notice",
        "revisionOverride",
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
      ...pickProperties(ArgocdApplicationSummarySerializer.serialize(value), [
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
      can_delete: value.canDelete,
      last_sync:
        value.lastSync != null
          ? ArgocdLastSyncSerializer.serialize(value.lastSync)
          : value.lastSync,
      notice:
        value.notice != null
          ? ArgocdNoticeSerializer.serialize(value.notice)
          : value.notice,
      revision_override:
        value.revisionOverride != null
          ? ArgocdRevisionOverrideSerializer.serialize(value.revisionOverride)
          : value.revisionOverride,
    };
  },
};
