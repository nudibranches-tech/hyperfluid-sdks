// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type VersionEntry, VersionEntrySerializer } from "./versionEntry.js";

export interface VersionsResponse {
  versions: VersionEntry[];
}

/** Converts `VersionsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const VersionsResponseSerializer = {
  parse(json: any, path = "$"): VersionsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["versions"]),
      versions: decodeList(
        json["versions"],
        path,
        "versions",
        (item: any, p: string, i: number) =>
          VersionEntrySerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: VersionsResponse): any {
    return {
      ...extraProperties(value, ["versions"]),
      versions: value.versions.map((item: any) => VersionEntrySerializer.serialize(item)),
    };
  },
};
