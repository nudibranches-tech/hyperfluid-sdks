// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ArgocdGeneratorKind,
  ArgocdGeneratorKindSerializer,
} from "./argocdGeneratorKind.js";

export interface ArgocdNoticeAutoSyncReenabledOutsideVariant {
  kind: "auto_sync_reenabled_outside";
  origin: ArgocdGeneratorKind | (string & {});
}

/** Converts `ArgocdNoticeAutoSyncReenabledOutsideVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdNoticeAutoSyncReenabledOutsideVariantSerializer = {
  parse(json: any, path = "$"): ArgocdNoticeAutoSyncReenabledOutsideVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "origin"]),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "auto_sync_reenabled_outside")
          : "auto_sync_reenabled_outside",
      origin: ArgocdGeneratorKindSerializer.parse(
        json["origin"],
        decodePath(path, "origin")
      ),
    };
  },

  serialize(value: ArgocdNoticeAutoSyncReenabledOutsideVariant): any {
    return {
      ...extraProperties(value, ["kind", "origin"]),
      kind: value.kind ?? "auto_sync_reenabled_outside",
      origin: ArgocdGeneratorKindSerializer.serialize(value.origin),
    };
  },
};
