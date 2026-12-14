// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";
/** A volume of the app, as read from it. */
export interface RunningVolume {
  /**
   * Whether anything backs the volume up. A container-app volume has no backup today: always
   * false, shown as "Backups: none".
   */
  backups: boolean;
  mountPath: string;
  name: string;
  size: string;
}

/** Converts `RunningVolume` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunningVolumeSerializer = {
  parse(json: any, path = "$"): RunningVolume {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["backups", "mount_path", "name", "size"]),
      backups: decodeBoolean(json["backups"], path, "backups"),
      mountPath: decodeString(json["mount_path"], path, "mount_path"),
      name: decodeString(json["name"], path, "name"),
      size: decodeString(json["size"], path, "size"),
    };
  },

  serialize(value: RunningVolume): any {
    return {
      ...extraProperties(value, ["backups", "mountPath", "name", "size"]),
      backups: value.backups,
      mount_path: value.mountPath,
      name: value.name,
      size: value.size,
    };
  },
};
