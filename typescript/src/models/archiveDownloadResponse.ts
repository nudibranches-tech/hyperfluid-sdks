// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface ArchiveDownloadResponse {
  expiresInSeconds: number;
  url: string;
}

/** Converts `ArchiveDownloadResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArchiveDownloadResponseSerializer = {
  parse(json: any, path = "$"): ArchiveDownloadResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["expires_in_seconds", "url"]),
      expiresInSeconds: decodeInteger(
        json["expires_in_seconds"],
        path,
        "expires_in_seconds"
      ),
      url: decodeString(json["url"], path, "url"),
    };
  },

  serialize(value: ArchiveDownloadResponse): any {
    return {
      ...extraProperties(value, ["expiresInSeconds", "url"]),
      expires_in_seconds: value.expiresInSeconds,
      url: value.url,
    };
  },
};
