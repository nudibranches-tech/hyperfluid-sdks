// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import {
  type SftpAccessSetting,
  SftpAccessSettingSerializer,
} from "./sftpAccessSetting.js";
/** An account's access, before and after a change. */
export interface SftpAccessChange {
  current: SftpAccessSetting | (string & {});
  previous: SftpAccessSetting | (string & {});
}

/** Converts `SftpAccessChange` values from (`parse`) and to (`serialize`) their JSON form. */
export const SftpAccessChangeSerializer = {
  parse(json: any, path = "$"): SftpAccessChange {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["current", "previous"]),
      current: SftpAccessSettingSerializer.parse(
        json["current"],
        decodePath(path, "current")
      ),
      previous: SftpAccessSettingSerializer.parse(
        json["previous"],
        decodePath(path, "previous")
      ),
    };
  },

  serialize(value: SftpAccessChange): any {
    return {
      ...extraProperties(value, ["current", "previous"]),
      current: SftpAccessSettingSerializer.serialize(value.current),
      previous: SftpAccessSettingSerializer.serialize(value.previous),
    };
  },
};
