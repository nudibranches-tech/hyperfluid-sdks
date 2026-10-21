// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeDateTime, decodeObject, decodeString } from "../decode.js";
/**
 * Optional restore descriptor: bootstrap the new database from an existing
 * backup, or from a source database's continuous archive, instead of
 * initializing it empty.
 *
 * Exactly one source must be named, because the two answer different
 * questions:
 * - `backup_id` — restore that one backup, as it was taken.
 * - `source_instance_id` — restore that database's continuous archive. This is
 *   the route a `target_time` needs: CNPG selects the base backup itself from
 *   the target, so naming one alongside would be naming a backup CNPG may not
 *   use.
 */
export interface RestoreFromBackup {
  /**
   * ID of the `ManagedPostgreSQLBackup` to restore. Must be `Completed` and
   * live in the same harbor as the new database. Mutually exclusive with
   * `source_instance_id`.
   */
  backupId?: string | null | undefined;
  /**
   * Stop immediately *before* `target_time` rather than at it. Only
   * meaningful with `target_time`.
   */
  exclusive?: boolean | null | undefined;
  /**
   * ID of the database whose continuous archive to restore from. Must live
   * in the same harbor as the new database. Mutually exclusive with
   * `backup_id`.
   */
  sourceInstanceId?: string | null | undefined;
  /**
   * Point in time to recover to. Requires `source_instance_id`, and must
   * fall inside the source's recovery window
   * (`first_recoverability_point` .. now). When absent, recovery replays to
   * the latest archived WAL.
   */
  targetTime?: Date | null | undefined;
}

/** Converts `RestoreFromBackup` values from (`parse`) and to (`serialize`) their JSON form. */
export const RestoreFromBackupSerializer = {
  parse(json: any, path = "$"): RestoreFromBackup {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "backup_id",
        "exclusive",
        "source_instance_id",
        "target_time",
      ]),
      backupId:
        json["backup_id"] != null
          ? decodeString(json["backup_id"], path, "backup_id")
          : json["backup_id"],
      exclusive:
        json["exclusive"] != null
          ? decodeBoolean(json["exclusive"], path, "exclusive")
          : json["exclusive"],
      sourceInstanceId:
        json["source_instance_id"] != null
          ? decodeString(json["source_instance_id"], path, "source_instance_id")
          : json["source_instance_id"],
      targetTime:
        json["target_time"] != null
          ? decodeDateTime(json["target_time"], path, "target_time")
          : json["target_time"],
    };
  },

  serialize(value: RestoreFromBackup): any {
    return {
      ...extraProperties(value, [
        "backupId",
        "exclusive",
        "sourceInstanceId",
        "targetTime",
      ]),
      backup_id: value.backupId,
      exclusive: value.exclusive,
      source_instance_id: value.sourceInstanceId,
      target_time: value.targetTime,
    };
  },
};
