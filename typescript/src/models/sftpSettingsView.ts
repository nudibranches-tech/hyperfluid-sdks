// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type SftpZoneView, SftpZoneViewSerializer } from "./sftpZoneView.js";
/** The organization's SFTP settings, one entry per storage zone. */
export interface SftpSettingsView {
  zones: SftpZoneView[];
}

/** Converts `SftpSettingsView` values from (`parse`) and to (`serialize`) their JSON form. */
export const SftpSettingsViewSerializer = {
  parse(json: any, path = "$"): SftpSettingsView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["zones"]),
      zones: decodeList(json["zones"], path, "zones", (item: any, p: string, i: number) =>
        SftpZoneViewSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: SftpSettingsView): any {
    return {
      ...extraProperties(value, ["zones"]),
      zones: value.zones.map((item: any) => SftpZoneViewSerializer.serialize(item)),
    };
  },
};
