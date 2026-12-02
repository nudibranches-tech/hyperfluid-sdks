// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type ArgocdNoticeAutoSyncReenabledOutsideVariant,
  ArgocdNoticeAutoSyncReenabledOutsideVariantSerializer,
} from "./argocdNoticeAutoSyncReenabledOutsideVariant.js";
import {
  type ArgocdNoticePausedOutsideHyperfluidVariant,
  ArgocdNoticePausedOutsideHyperfluidVariantSerializer,
} from "./argocdNoticePausedOutsideHyperfluidVariant.js";
import {
  type ArgocdNoticeRevisionRevertedVariant,
  ArgocdNoticeRevisionRevertedVariantSerializer,
} from "./argocdNoticeRevisionRevertedVariant.js";
import {
  type ArgocdNoticeSyncDeferredVariant,
  ArgocdNoticeSyncDeferredVariantSerializer,
} from "./argocdNoticeSyncDeferredVariant.js";

export interface ArgocdNoticeAutoSyncReenabledOutside
  extends ArgocdNoticeAutoSyncReenabledOutsideVariant {
  kind: "auto_sync_reenabled_outside";
}
export interface ArgocdNoticeRevisionReverted
  extends ArgocdNoticeRevisionRevertedVariant {
  kind: "revision_reverted";
}
export interface ArgocdNoticePausedOutsideHyperfluid
  extends ArgocdNoticePausedOutsideHyperfluidVariant {
  kind: "paused_outside_hyperfluid";
}
export interface ArgocdNoticeSyncDeferred extends ArgocdNoticeSyncDeferredVariant {
  kind: "sync_deferred";
}

export type ArgocdNotice =
  | ArgocdNoticeAutoSyncReenabledOutside
  | ArgocdNoticeRevisionReverted
  | ArgocdNoticePausedOutsideHyperfluid
  | ArgocdNoticeSyncDeferred;

/** Converts `ArgocdNotice` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdNoticeSerializer = {
  parse(json: any, path = "$"): ArgocdNotice {
    decodeObject(json, path);
    switch (json["kind"]) {
      case "auto_sync_reenabled_outside":
        return {
          ...ArgocdNoticeAutoSyncReenabledOutsideVariantSerializer.parse(json, path),
          kind: "auto_sync_reenabled_outside",
        };
      case "revision_reverted":
        return {
          ...ArgocdNoticeRevisionRevertedVariantSerializer.parse(json, path),
          kind: "revision_reverted",
        };
      case "paused_outside_hyperfluid":
        return {
          ...ArgocdNoticePausedOutsideHyperfluidVariantSerializer.parse(json, path),
          kind: "paused_outside_hyperfluid",
        };
      case "sync_deferred":
        return {
          ...ArgocdNoticeSyncDeferredVariantSerializer.parse(json, path),
          kind: "sync_deferred",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: ArgocdNotice): any {
    switch (value.kind) {
      case "auto_sync_reenabled_outside":
        return {
          ...ArgocdNoticeAutoSyncReenabledOutsideVariantSerializer.serialize(value),
          kind: "auto_sync_reenabled_outside",
        };
      case "revision_reverted":
        return {
          ...ArgocdNoticeRevisionRevertedVariantSerializer.serialize(value),
          kind: "revision_reverted",
        };
      case "paused_outside_hyperfluid":
        return {
          ...ArgocdNoticePausedOutsideHyperfluidVariantSerializer.serialize(value),
          kind: "paused_outside_hyperfluid",
        };
      case "sync_deferred":
        return {
          ...ArgocdNoticeSyncDeferredVariantSerializer.serialize(value),
          kind: "sync_deferred",
        };
      default:
        return value;
    }
  },
};
