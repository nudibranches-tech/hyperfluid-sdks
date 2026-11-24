// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/**
 * Audit payload for a use of `volume_backup:manage_workspaces`. The actor is the enclosing
 * request's `oauth_id`; the owners are the workstation owners whose points were reached.
 */
export interface VolumeBackupWorkspaceAccessedLog {
  /** `list`, `read` or `create`. */
  action: string;
  /** The restore points read or created, when the request named them. */
  backups?: string[] | undefined;
  harborId: string;
  ownerUserIds: string[];
  /** The workstations whose points were reached. */
  workstations: string[];
}

/** Converts `VolumeBackupWorkspaceAccessedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const VolumeBackupWorkspaceAccessedLogSerializer = {
  parse(json: any, path = "$"): VolumeBackupWorkspaceAccessedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "action",
        "backups",
        "harbor_id",
        "owner_user_ids",
        "workstations",
      ]),
      action: decodeString(json["action"], path, "action"),
      backups:
        json["backups"] != null
          ? decodeList(
              json["backups"],
              path,
              "backups",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      ownerUserIds: decodeList(
        json["owner_user_ids"],
        path,
        "owner_user_ids",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      workstations: decodeList(
        json["workstations"],
        path,
        "workstations",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
    };
  },

  serialize(value: VolumeBackupWorkspaceAccessedLog): any {
    return {
      ...extraProperties(value, [
        "action",
        "backups",
        "harborId",
        "ownerUserIds",
        "workstations",
      ]),
      action: value.action,
      backups: value.backups,
      harbor_id: value.harborId,
      owner_user_ids: value.ownerUserIds,
      workstations: value.workstations,
    };
  },
};
