// this file is @generated
import { extraProperties } from "../json.js";
import { type SigningKeys, SigningKeysSerializer } from "./signingKeys.js";

export interface DownloadResponse {
  arch: string;
  /** Root-relative; Terraform resolves it against the registry host it queried. */
  downloadUrl: string;
  filename: string;
  os: string;
  protocols: string[];
  shasum: string;
  shasumsSignatureUrl: string;
  shasumsUrl: string;
  signingKeys: SigningKeys;
}

/** Converts `DownloadResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const DownloadResponseSerializer = {
  parse(json: any): DownloadResponse {
    return {
      ...extraProperties(json, [
        "arch",
        "download_url",
        "filename",
        "os",
        "protocols",
        "shasum",
        "shasums_signature_url",
        "shasums_url",
        "signing_keys",
      ]),
      arch: json["arch"],
      downloadUrl: json["download_url"],
      filename: json["filename"],
      os: json["os"],
      protocols: json["protocols"],
      shasum: json["shasum"],
      shasumsSignatureUrl: json["shasums_signature_url"],
      shasumsUrl: json["shasums_url"],
      signingKeys: SigningKeysSerializer.parse(json["signing_keys"]),
    };
  },

  serialize(value: DownloadResponse): any {
    return {
      ...extraProperties(value, [
        "arch",
        "downloadUrl",
        "filename",
        "os",
        "protocols",
        "shasum",
        "shasumsSignatureUrl",
        "shasumsUrl",
        "signingKeys",
      ]),
      arch: value.arch,
      download_url: value.downloadUrl,
      filename: value.filename,
      os: value.os,
      protocols: value.protocols,
      shasum: value.shasum,
      shasums_signature_url: value.shasumsSignatureUrl,
      shasums_url: value.shasumsUrl,
      signing_keys: SigningKeysSerializer.serialize(value.signingKeys),
    };
  },
};
