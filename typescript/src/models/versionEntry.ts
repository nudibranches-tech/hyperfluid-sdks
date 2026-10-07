// this file is @generated
import { extraProperties } from "../json.js";
import { type Platform, PlatformSerializer } from "./platform.js";

export interface VersionEntry {
  platforms: Platform[];
  protocols: string[];
  version: string;
}

/** Converts `VersionEntry` values from (`parse`) and to (`serialize`) their JSON form. */
export const VersionEntrySerializer = {
  parse(json: any): VersionEntry {
    return {
      ...extraProperties(json, ["platforms", "protocols", "version"]),
      platforms: json["platforms"].map((item: any) => PlatformSerializer.parse(item)),
      protocols: json["protocols"],
      version: json["version"],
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
