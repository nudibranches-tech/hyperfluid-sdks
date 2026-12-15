// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath, decodeString } from "../decode.js";
import { type BackupState, BackupStateSerializer } from "./backupState.js";
/** A final backup as the Environments page shows it. */
export interface FinalBackupView {
  clusterName: string;
  detail?: string | null | undefined;
  finishedAt?: Date | null | undefined;
  key: string;
  state: BackupState | (string & {});
}

/** Converts `FinalBackupView` values from (`parse`) and to (`serialize`) their JSON form. */
export const FinalBackupViewSerializer = {
  parse(json: any, path = "$"): FinalBackupView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["cluster_name", "detail", "finished_at", "key", "state"]),
      clusterName: decodeString(json["cluster_name"], path, "cluster_name"),
      detail:
        json["detail"] != null
          ? decodeString(json["detail"], path, "detail")
          : json["detail"],
      finishedAt:
        json["finished_at"] != null
          ? decodeDateTime(json["finished_at"], path, "finished_at")
          : json["finished_at"],
      key: decodeString(json["key"], path, "key"),
      state: BackupStateSerializer.parse(json["state"], decodePath(path, "state")),
    };
  },

  serialize(value: FinalBackupView): any {
    return {
      ...extraProperties(value, ["clusterName", "detail", "finishedAt", "key", "state"]),
      cluster_name: value.clusterName,
      detail: value.detail,
      finished_at: value.finishedAt,
      key: value.key,
      state: BackupStateSerializer.serialize(value.state),
    };
  },
};
