// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ContainerAppImageSyncedLog,
  ContainerAppImageSyncedLogSerializer,
} from "./containerAppImageSyncedLog.js";
/**
 * A ContainerApp's Git source resolved a new image and rolled it out
 * (ADR-0052 §7): pushing to the tracked branch or tag is deploy access, so
 * every such change is attributed to the commit and its author.
 */
export interface AuditLogEventContainerAppImageSyncedVariant {
  data: ContainerAppImageSyncedLog;
  type: "container_app_image_synced";
}

/** Converts `AuditLogEventContainerAppImageSyncedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventContainerAppImageSyncedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventContainerAppImageSyncedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: ContainerAppImageSyncedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "container_app_image_synced")
          : "container_app_image_synced",
    };
  },

  serialize(value: AuditLogEventContainerAppImageSyncedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: ContainerAppImageSyncedLogSerializer.serialize(value.data),
      type: value.type ?? "container_app_image_synced",
    };
  },
};
