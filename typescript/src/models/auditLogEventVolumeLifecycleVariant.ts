// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type VolumeLifecycleLog,
  VolumeLifecycleLogSerializer,
} from "./volumeLifecycleLog.js";
/**
 * A tenant volume was created, resized, attached to or detached from a
 * virtual machine, or deleted (ADR-0060 D-K). The decision log records
 * who called which route; this records what happened to the data.
 */
export interface AuditLogEventVolumeLifecycleVariant {
  data: VolumeLifecycleLog;
  type: "volume_lifecycle";
}

/** Converts `AuditLogEventVolumeLifecycleVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventVolumeLifecycleVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventVolumeLifecycleVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: VolumeLifecycleLogSerializer.parse(json["data"], decodePath(path, "data")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "volume_lifecycle")
          : "volume_lifecycle",
    };
  },

  serialize(value: AuditLogEventVolumeLifecycleVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: VolumeLifecycleLogSerializer.serialize(value.data),
      type: value.type ?? "volume_lifecycle",
    };
  },
};
