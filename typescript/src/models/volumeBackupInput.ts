// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";
/**
 * Whether the volumes of an app or a workstation are backed up. At creation, omitting it
 * creates the resource without backups (with them while the `volume_backups_required` rule is
 * on); on an edit, omitting it leaves the choice unchanged.
 */
export interface VolumeBackupInput {
  /**
   * A backup target of the same environment the points go to: ready, the organization's own
   * (not the environment's default or the platform's), with TLS verified, and on port 443 or
   * 80 for an explicit endpoint. Omitted: the platform's placement. The whole choice is
   * replaced on an edit, so omitting it there moves the points back to the platform.
   */
  backupTargetId?: string | null | undefined;
  /**
   * `true` backs the volumes up. `false` is refused while the organization's
   * `volume_backups_required` security rule is on.
   */
  enabled: boolean;
}

/** Converts `VolumeBackupInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const VolumeBackupInputSerializer = {
  parse(json: any, path = "$"): VolumeBackupInput {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["backup_target_id", "enabled"]),
      backupTargetId:
        json["backup_target_id"] != null
          ? decodeString(json["backup_target_id"], path, "backup_target_id")
          : json["backup_target_id"],
      enabled: decodeBoolean(json["enabled"], path, "enabled"),
    };
  },

  serialize(value: VolumeBackupInput): any {
    return {
      ...extraProperties(value, ["backupTargetId", "enabled"]),
      backup_target_id: value.backupTargetId,
      enabled: value.enabled,
    };
  },
};
