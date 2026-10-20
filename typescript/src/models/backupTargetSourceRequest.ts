// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type BackupTargetSourceRequestExternalVariant,
  BackupTargetSourceRequestExternalVariantSerializer,
} from "./backupTargetSourceRequestExternalVariant.js";
import {
  type BackupTargetSourceRequestInternalVariant,
  BackupTargetSourceRequestInternalVariantSerializer,
} from "./backupTargetSourceRequestInternalVariant.js";

export interface BackupTargetSourceRequestInternal
  extends BackupTargetSourceRequestInternalVariant {
  mode: "internal";
}
export interface BackupTargetSourceRequestExternal
  extends BackupTargetSourceRequestExternalVariant {
  mode: "external";
}

/** Where the backup target writes to. */
export type BackupTargetSourceRequest =
  | BackupTargetSourceRequestInternal
  | BackupTargetSourceRequestExternal;

/** Converts `BackupTargetSourceRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const BackupTargetSourceRequestSerializer = {
  parse(json: any, path = "$"): BackupTargetSourceRequest {
    decodeObject(json, path);
    switch (json["mode"]) {
      case "internal":
        return {
          ...BackupTargetSourceRequestInternalVariantSerializer.parse(json, path),
          mode: "internal",
        };
      case "external":
        return {
          ...BackupTargetSourceRequestExternalVariantSerializer.parse(json, path),
          mode: "external",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: BackupTargetSourceRequest): any {
    switch (value.mode) {
      case "internal":
        return {
          ...BackupTargetSourceRequestInternalVariantSerializer.serialize(value),
          mode: "internal",
        };
      case "external":
        return {
          ...BackupTargetSourceRequestExternalVariantSerializer.serialize(value),
          mode: "external",
        };
      default:
        return value;
    }
  },
};
