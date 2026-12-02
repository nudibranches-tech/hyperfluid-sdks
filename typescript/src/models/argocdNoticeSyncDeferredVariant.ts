// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface ArgocdNoticeSyncDeferredVariant {
  kind: "sync_deferred";
}

/** Converts `ArgocdNoticeSyncDeferredVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdNoticeSyncDeferredVariantSerializer = {
  parse(json: any, path = "$"): ArgocdNoticeSyncDeferredVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind"]),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "sync_deferred")
          : "sync_deferred",
    };
  },

  serialize(value: ArgocdNoticeSyncDeferredVariant): any {
    return {
      ...extraProperties(value, ["kind"]),
      kind: value.kind ?? "sync_deferred",
    };
  },
};
