// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type DataDeletionGate, DataDeletionGateSerializer } from "./dataDeletionGate.js";
import { type FinalBackupView, FinalBackupViewSerializer } from "./finalBackupView.js";
import {
  type PlaceResourceView,
  PlaceResourceViewSerializer,
} from "./placeResourceView.js";
/** A Staging or Production place that stopped running, with what it left behind. */
export interface DecommissionView {
  backups: FinalBackupView[];
  /** What to type to confirm: `<product slug>/<environment>`. */
  confirmText: string;
  dataDeletedAt?: Date | null | undefined;
  dataDeletedBy?: string | null | undefined;
  decommissionedAt: Date;
  decommissionedBy: string;
  deletion: DataDeletionGate;
  /** The databases, buckets and secrets it keeps, detached, until "Delete data". */
  detached: PlaceResourceView[];
  /** The release it ran when it stopped. */
  releaseId?: string | null | undefined;
}

/** Converts `DecommissionView` values from (`parse`) and to (`serialize`) their JSON form. */
export const DecommissionViewSerializer = {
  parse(json: any, path = "$"): DecommissionView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "backups",
        "confirm_text",
        "data_deleted_at",
        "data_deleted_by",
        "decommissioned_at",
        "decommissioned_by",
        "deletion",
        "detached",
        "release_id",
      ]),
      backups: decodeList(
        json["backups"],
        path,
        "backups",
        (item: any, p: string, i: number) =>
          FinalBackupViewSerializer.parse(item, decodePath(p, i))
      ),
      confirmText: decodeString(json["confirm_text"], path, "confirm_text"),
      dataDeletedAt:
        json["data_deleted_at"] != null
          ? decodeDateTime(json["data_deleted_at"], path, "data_deleted_at")
          : json["data_deleted_at"],
      dataDeletedBy:
        json["data_deleted_by"] != null
          ? decodeString(json["data_deleted_by"], path, "data_deleted_by")
          : json["data_deleted_by"],
      decommissionedAt: decodeDateTime(
        json["decommissioned_at"],
        path,
        "decommissioned_at"
      ),
      decommissionedBy: decodeString(
        json["decommissioned_by"],
        path,
        "decommissioned_by"
      ),
      deletion: DataDeletionGateSerializer.parse(
        json["deletion"],
        decodePath(path, "deletion")
      ),
      detached: decodeList(
        json["detached"],
        path,
        "detached",
        (item: any, p: string, i: number) =>
          PlaceResourceViewSerializer.parse(item, decodePath(p, i))
      ),
      releaseId:
        json["release_id"] != null
          ? decodeString(json["release_id"], path, "release_id")
          : json["release_id"],
    };
  },

  serialize(value: DecommissionView): any {
    return {
      ...extraProperties(value, [
        "backups",
        "confirmText",
        "dataDeletedAt",
        "dataDeletedBy",
        "decommissionedAt",
        "decommissionedBy",
        "deletion",
        "detached",
        "releaseId",
      ]),
      backups: value.backups.map((item: any) =>
        FinalBackupViewSerializer.serialize(item)
      ),
      confirm_text: value.confirmText,
      data_deleted_at: value.dataDeletedAt,
      data_deleted_by: value.dataDeletedBy,
      decommissioned_at: value.decommissionedAt,
      decommissioned_by: value.decommissionedBy,
      deletion: DataDeletionGateSerializer.serialize(value.deletion),
      detached: value.detached.map((item: any) =>
        PlaceResourceViewSerializer.serialize(item)
      ),
      release_id: value.releaseId,
    };
  },
};
