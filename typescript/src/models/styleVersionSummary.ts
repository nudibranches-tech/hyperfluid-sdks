// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface StyleVersionSummary {
  note?: string | null | undefined;
  publishedAt: Date;
  publishedBy: string;
  publishedByName: string;
  themeSha256: string;
  version: number;
}

/** Converts `StyleVersionSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const StyleVersionSummarySerializer = {
  parse(json: any, path = "$"): StyleVersionSummary {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "note",
        "published_at",
        "published_by",
        "published_by_name",
        "theme_sha256",
        "version",
      ]),
      note:
        json["note"] != null ? decodeString(json["note"], path, "note") : json["note"],
      publishedAt: decodeDateTime(json["published_at"], path, "published_at"),
      publishedBy: decodeString(json["published_by"], path, "published_by"),
      publishedByName: decodeString(json["published_by_name"], path, "published_by_name"),
      themeSha256: decodeString(json["theme_sha256"], path, "theme_sha256"),
      version: decodeInteger(json["version"], path, "version"),
    };
  },

  serialize(value: StyleVersionSummary): any {
    return {
      ...extraProperties(value, [
        "note",
        "publishedAt",
        "publishedBy",
        "publishedByName",
        "themeSha256",
        "version",
      ]),
      note: value.note,
      published_at: value.publishedAt,
      published_by: value.publishedBy,
      published_by_name: value.publishedByName,
      theme_sha256: value.themeSha256,
      version: value.version,
    };
  },
};
