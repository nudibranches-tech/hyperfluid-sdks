// this file is @generated
import { extraProperties } from "../json.js";
import { type VersionEntry, VersionEntrySerializer } from "./versionEntry.js";

export interface VersionsResponse {
  versions: VersionEntry[];
}

/** Converts `VersionsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const VersionsResponseSerializer = {
  parse(json: any): VersionsResponse {
    return {
      ...extraProperties(json, ["versions"]),
      versions: json["versions"].map((item: any) => VersionEntrySerializer.parse(item)),
    };
  },

  serialize(value: VersionsResponse): any {
    return {
      ...extraProperties(value, ["versions"]),
      versions: value.versions.map((item: any) => VersionEntrySerializer.serialize(item)),
    };
  },
};
