// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type Platform, PlatformSerializer } from "./platform.js";

export interface VersionEntry {
  platforms: Platform[];
  protocols: string[];
  version: string;
}

/** Converts `VersionEntry` values from (`parse`) and to (`serialize`) their JSON form. */
export const VersionEntrySerializer = {
  parse(json: any, path = "$"): VersionEntry {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["platforms", "protocols", "version"]),
      platforms: decodeList(
        json["platforms"],
        path,
        "platforms",
        (item: any, p: string, i: number) =>
          PlatformSerializer.parse(item, decodePath(p, i))
      ),
      protocols: decodeList(
        json["protocols"],
        path,
        "protocols",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      version: decodeString(json["version"], path, "version"),
    };
  },

  serialize(value: VersionEntry): any {
    return {
      ...extraProperties(value, ["platforms", "protocols", "version"]),
      platforms: value.platforms.map((item: any) => PlatformSerializer.serialize(item)),
      protocols: value.protocols,
      version: value.version,
    };
  },
};
