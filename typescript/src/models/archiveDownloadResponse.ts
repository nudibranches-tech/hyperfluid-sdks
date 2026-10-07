// this file is @generated
import { extraProperties } from "../json.js";

export interface ArchiveDownloadResponse {
  expiresInSeconds: number;
  url: string;
}

/** Converts `ArchiveDownloadResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArchiveDownloadResponseSerializer = {
  parse(json: any): ArchiveDownloadResponse {
    return {
      ...extraProperties(json, ["expires_in_seconds", "url"]),
      expiresInSeconds: json["expires_in_seconds"],
      url: json["url"],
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
