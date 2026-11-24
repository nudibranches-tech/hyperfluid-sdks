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
  type VolumeBackupCoverageState,
  VolumeBackupCoverageStateSerializer,
} from "./volumeBackupCoverageState.js";
import {
  type VolumeBackupLocationKind,
  VolumeBackupLocationKindSerializer,
} from "./volumeBackupLocationKind.js";
import {
  type VolumeBackupSourceKind,
  VolumeBackupSourceKindSerializer,
} from "./volumeBackupSourceKind.js";
import {
  type VolumeBackupUncoveredReason,
  VolumeBackupUncoveredReasonSerializer,
} from "./volumeBackupUncoveredReason.js";
/** Backup state of one volume. */
export interface VolumeBackupCoverageResponse {
  /** The backup target's name while the points go to the one the app or workstation picked. */
  backupTarget?: string | null | undefined;
  claimName: string;
  /** Scheduled runs that failed in a row. */
  consecutiveFailures: number;
  coverage?: (VolumeBackupCoverageState | (string & {})) | null | undefined;
  /** A point of this volume is being taken. */
  inFlight: boolean;
  lastSuccessAt?: Date | null | undefined;
  locationKind?: (VolumeBackupLocationKind | (string & {})) | null | undefined;
  nextRunAt?: Date | null | undefined;
  /** Completed points of this volume name, deleted ones of earlier volumes included. */
  pointCount: number;
  sourceKind: VolumeBackupSourceKind | (string & {});
  sourceName: string;
  uncoveredReason?: (VolumeBackupUncoveredReason | (string & {})) | null | undefined;
  /** A workstation's volume: only its owner sees it. */
  workspace: boolean;
}

/** Converts `VolumeBackupCoverageResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const VolumeBackupCoverageResponseSerializer = {
  parse(json: any, path = "$"): VolumeBackupCoverageResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "backup_target",
        "claim_name",
        "consecutive_failures",
        "coverage",
        "in_flight",
        "last_success_at",
        "location_kind",
        "next_run_at",
        "point_count",
        "source_kind",
        "source_name",
        "uncovered_reason",
        "workspace",
      ]),
      backupTarget:
        json["backup_target"] != null
          ? decodeString(json["backup_target"], path, "backup_target")
          : json["backup_target"],
      claimName: decodeString(json["claim_name"], path, "claim_name"),
      consecutiveFailures: decodeInteger(
        json["consecutive_failures"],
        path,
        "consecutive_failures"
      ),
      coverage:
        json["coverage"] != null
          ? VolumeBackupCoverageStateSerializer.parse(
              json["coverage"],
              decodePath(path, "coverage")
            )
          : json["coverage"],
      inFlight: decodeBoolean(json["in_flight"], path, "in_flight"),
      lastSuccessAt:
        json["last_success_at"] != null
          ? decodeDateTime(json["last_success_at"], path, "last_success_at")
          : json["last_success_at"],
      locationKind:
        json["location_kind"] != null
          ? VolumeBackupLocationKindSerializer.parse(
              json["location_kind"],
              decodePath(path, "location_kind")
            )
          : json["location_kind"],
      nextRunAt:
        json["next_run_at"] != null
          ? decodeDateTime(json["next_run_at"], path, "next_run_at")
          : json["next_run_at"],
      pointCount: decodeInteger(json["point_count"], path, "point_count"),
      sourceKind: VolumeBackupSourceKindSerializer.parse(
        json["source_kind"],
        decodePath(path, "source_kind")
      ),
      sourceName: decodeString(json["source_name"], path, "source_name"),
      uncoveredReason:
        json["uncovered_reason"] != null
          ? VolumeBackupUncoveredReasonSerializer.parse(
              json["uncovered_reason"],
              decodePath(path, "uncovered_reason")
            )
          : json["uncovered_reason"],
      workspace: decodeBoolean(json["workspace"], path, "workspace"),
    };
  },

  serialize(value: VolumeBackupCoverageResponse): any {
    return {
      ...extraProperties(value, [
        "backupTarget",
        "claimName",
        "consecutiveFailures",
        "coverage",
        "inFlight",
        "lastSuccessAt",
        "locationKind",
        "nextRunAt",
        "pointCount",
        "sourceKind",
        "sourceName",
        "uncoveredReason",
        "workspace",
      ]),
      backup_target: value.backupTarget,
      claim_name: value.claimName,
      consecutive_failures: value.consecutiveFailures,
      coverage:
        value.coverage != null
          ? VolumeBackupCoverageStateSerializer.serialize(value.coverage)
          : value.coverage,
      in_flight: value.inFlight,
      last_success_at: value.lastSuccessAt,
      location_kind:
        value.locationKind != null
          ? VolumeBackupLocationKindSerializer.serialize(value.locationKind)
          : value.locationKind,
      next_run_at: value.nextRunAt,
      point_count: value.pointCount,
      source_kind: VolumeBackupSourceKindSerializer.serialize(value.sourceKind),
      source_name: value.sourceName,
      uncovered_reason:
        value.uncoveredReason != null
          ? VolumeBackupUncoveredReasonSerializer.serialize(value.uncoveredReason)
          : value.uncoveredReason,
      workspace: value.workspace,
    };
  },
};
