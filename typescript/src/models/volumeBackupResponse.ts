// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type VolumeBackupLocationKind,
  VolumeBackupLocationKindSerializer,
} from "./volumeBackupLocationKind.js";
import {
  type VolumeBackupPointOrigin,
  VolumeBackupPointOriginSerializer,
} from "./volumeBackupPointOrigin.js";
import {
  type VolumeBackupPointPhase,
  VolumeBackupPointPhaseSerializer,
} from "./volumeBackupPointPhase.js";
import {
  type VolumeBackupSourceKind,
  VolumeBackupSourceKindSerializer,
} from "./volumeBackupSourceKind.js";
/** One restore point. */
export interface VolumeBackupResponse {
  /**
   * The volume (`PersistentVolumeClaim`) it was taken from. Points of a volume deleted and
   * re-created under the same name share it.
   */
  claimName: string;
  completedAt?: Date | null | undefined;
  createdAt?: Date | null | undefined;
  /** Why a failed point failed, in plain words. */
  error?: string | null | undefined;
  /** The point is not finished yet. */
  inFlight: boolean;
  locationKind?: (VolumeBackupLocationKind | (string & {})) | null | undefined;
  /** External points cannot be deleted before this time. */
  lockedUntil?: Date | null | undefined;
  /** The point's name, unique in its environment. */
  name: string;
  origin: VolumeBackupPointOrigin | (string & {});
  phase?: (VolumeBackupPointPhase | (string & {})) | null | undefined;
  /** Size of the volume a restore needs. */
  restoreSizeBytes?: number | null | undefined;
  /** Bytes the point holds. */
  sizeBytes?: number | null | undefined;
  /** When the volume was captured. */
  snapshotTime?: Date | null | undefined;
  sourceKind: VolumeBackupSourceKind | (string & {});
  /** The app or workstation, which may no longer exist. */
  sourceName: string;
  /** A workstation's point: only its owner sees it. */
  workspace: boolean;
}

/** Converts `VolumeBackupResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const VolumeBackupResponseSerializer = {
  parse(json: any, path = "$"): VolumeBackupResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "claim_name",
        "completed_at",
        "created_at",
        "error",
        "in_flight",
        "location_kind",
        "locked_until",
        "name",
        "origin",
        "phase",
        "restore_size_bytes",
        "size_bytes",
        "snapshot_time",
        "source_kind",
        "source_name",
        "workspace",
      ]),
      claimName: decodeString(json["claim_name"], path, "claim_name"),
      completedAt:
        json["completed_at"] != null
          ? decodeDateTime(json["completed_at"], path, "completed_at")
          : json["completed_at"],
      createdAt:
        json["created_at"] != null
          ? decodeDateTime(json["created_at"], path, "created_at")
          : json["created_at"],
      error:
        json["error"] != null
          ? decodeString(json["error"], path, "error")
          : json["error"],
      inFlight: decodeBoolean(json["in_flight"], path, "in_flight"),
      locationKind:
        json["location_kind"] != null
          ? VolumeBackupLocationKindSerializer.parse(
              json["location_kind"],
              decodePath(path, "location_kind")
            )
          : json["location_kind"],
      lockedUntil:
        json["locked_until"] != null
          ? decodeDateTime(json["locked_until"], path, "locked_until")
          : json["locked_until"],
      name: decodeString(json["name"], path, "name"),
      origin: VolumeBackupPointOriginSerializer.parse(
        json["origin"],
        decodePath(path, "origin")
      ),
      phase:
        json["phase"] != null
          ? VolumeBackupPointPhaseSerializer.parse(
              json["phase"],
              decodePath(path, "phase")
            )
          : json["phase"],
      restoreSizeBytes:
        json["restore_size_bytes"] != null
          ? decodeInteger(json["restore_size_bytes"], path, "restore_size_bytes")
          : json["restore_size_bytes"],
      sizeBytes:
        json["size_bytes"] != null
          ? decodeInteger(json["size_bytes"], path, "size_bytes")
          : json["size_bytes"],
      snapshotTime:
        json["snapshot_time"] != null
          ? decodeDateTime(json["snapshot_time"], path, "snapshot_time")
          : json["snapshot_time"],
      sourceKind: VolumeBackupSourceKindSerializer.parse(
        json["source_kind"],
        decodePath(path, "source_kind")
      ),
      sourceName: decodeString(json["source_name"], path, "source_name"),
      workspace: decodeBoolean(json["workspace"], path, "workspace"),
    };
  },

  serialize(value: VolumeBackupResponse): any {
    return {
      ...extraProperties(value, [
        "claimName",
        "completedAt",
        "createdAt",
        "error",
        "inFlight",
        "locationKind",
        "lockedUntil",
        "name",
        "origin",
        "phase",
        "restoreSizeBytes",
        "sizeBytes",
        "snapshotTime",
        "sourceKind",
        "sourceName",
        "workspace",
      ]),
      claim_name: value.claimName,
      completed_at: value.completedAt,
      created_at: value.createdAt,
      error: value.error,
      in_flight: value.inFlight,
      location_kind:
        value.locationKind != null
          ? VolumeBackupLocationKindSerializer.serialize(value.locationKind)
          : value.locationKind,
      locked_until: value.lockedUntil,
      name: value.name,
      origin: VolumeBackupPointOriginSerializer.serialize(value.origin),
      phase:
        value.phase != null
          ? VolumeBackupPointPhaseSerializer.serialize(value.phase)
          : value.phase,
      restore_size_bytes: value.restoreSizeBytes,
      size_bytes: value.sizeBytes,
      snapshot_time: value.snapshotTime,
      source_kind: VolumeBackupSourceKindSerializer.serialize(value.sourceKind),
      source_name: value.sourceName,
      workspace: value.workspace,
    };
  },
};
