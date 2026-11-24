// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";

export interface BackupTargetVolumePointsResponse {
  /**
   * Completed volume restore points kept on this target, of every app and workstation of the
   * environment. Deleting the target makes them unrestorable from Hyperfluid; they stay in the
   * bucket.
   */
  restorablePoints: number;
}

/** Converts `BackupTargetVolumePointsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const BackupTargetVolumePointsResponseSerializer = {
  parse(json: any, path = "$"): BackupTargetVolumePointsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["restorable_points"]),
      restorablePoints: decodeInteger(
        json["restorable_points"],
        path,
        "restorable_points"
      ),
    };
  },

  serialize(value: BackupTargetVolumePointsResponse): any {
    return {
      ...extraProperties(value, ["restorablePoints"]),
      restorable_points: value.restorablePoints,
    };
  },
};
