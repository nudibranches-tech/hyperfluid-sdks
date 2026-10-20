// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * Audit payload for a preview session opened while the organization is in
 * audit mode with `PreviewPosture::Record`.
 *
 * The preview forwards arbitrary HTTP and WebSocket traffic to a port the
 * user chose, so its contents are outside every tap this feature installs.
 * What is recordable, and what a reviewer needs, is that the channel was
 * opened at all.
 */
export interface WorkstationPreviewSessionLog {
  /** Port the preview was authorized for. */
  port: number;
  /** See [`WorkstationAgentRequestLog::resource_id`]. */
  resourceId: string;
  /**
   * Lifetime of the capability minted, in seconds. The preview cookie is
   * the capability and the proxy re-runs no live check, so this is how long
   * the unrecorded channel stayed open at most.
   */
  ttlSeconds: number;
  workstationId: string;
  workstationName: string;
}

/** Converts `WorkstationPreviewSessionLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkstationPreviewSessionLogSerializer = {
  parse(json: any, path = "$"): WorkstationPreviewSessionLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "port",
        "resource_id",
        "ttl_seconds",
        "workstation_id",
        "workstation_name",
      ]),
      port: decodeInteger(json["port"], path, "port"),
      resourceId: decodeString(json["resource_id"], path, "resource_id"),
      ttlSeconds: decodeInteger(json["ttl_seconds"], path, "ttl_seconds"),
      workstationId: decodeString(json["workstation_id"], path, "workstation_id"),
      workstationName: decodeString(json["workstation_name"], path, "workstation_name"),
    };
  },

  serialize(value: WorkstationPreviewSessionLog): any {
    return {
      ...extraProperties(value, [
        "port",
        "resourceId",
        "ttlSeconds",
        "workstationId",
        "workstationName",
      ]),
      port: value.port,
      resource_id: value.resourceId,
      ttl_seconds: value.ttlSeconds,
      workstation_id: value.workstationId,
      workstation_name: value.workstationName,
    };
  },
};
