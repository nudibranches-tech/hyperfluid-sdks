// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type ArgocdErrorCode, ArgocdErrorCodeSerializer } from "./argocdErrorCode.js";
import { type ArgocdOpenRecord, ArgocdOpenRecordSerializer } from "./argocdOpenRecord.js";
import {
  type ArgocdProjectWarning,
  ArgocdProjectWarningSerializer,
} from "./argocdProjectWarning.js";
import {
  type ArgocdVersionWarning,
  ArgocdVersionWarningSerializer,
} from "./argocdVersionWarning.js";

export interface ArgocdConnectionResponse {
  argoVersion?: string | null | undefined;
  /** SHA-256 of the CA the connection trusts; the CA itself is never returned. */
  caSha256?: string | null | undefined;
  destinationServer?: string | null | undefined;
  lastCheckAt?: Date | null | undefined;
  lastCheckError?: (ArgocdErrorCode | (string & {})) | null | undefined;
  openRecords: ArgocdOpenRecord[];
  project: string;
  projectCheckedAt?: Date | null | undefined;
  projectWarnings: ArgocdProjectWarning[];
  tokenExpiresAt?: Date | null | undefined;
  tokenLast4: string;
  updatedAt: Date;
  url: string;
  versionWarning?: (ArgocdVersionWarning | (string & {})) | null | undefined;
}

/** Converts `ArgocdConnectionResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdConnectionResponseSerializer = {
  parse(json: any, path = "$"): ArgocdConnectionResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "argo_version",
        "ca_sha256",
        "destination_server",
        "last_check_at",
        "last_check_error",
        "open_records",
        "project",
        "project_checked_at",
        "project_warnings",
        "token_expires_at",
        "token_last4",
        "updated_at",
        "url",
        "version_warning",
      ]),
      argoVersion:
        json["argo_version"] != null
          ? decodeString(json["argo_version"], path, "argo_version")
          : json["argo_version"],
      caSha256:
        json["ca_sha256"] != null
          ? decodeString(json["ca_sha256"], path, "ca_sha256")
          : json["ca_sha256"],
      destinationServer:
        json["destination_server"] != null
          ? decodeString(json["destination_server"], path, "destination_server")
          : json["destination_server"],
      lastCheckAt:
        json["last_check_at"] != null
          ? decodeDateTime(json["last_check_at"], path, "last_check_at")
          : json["last_check_at"],
      lastCheckError:
        json["last_check_error"] != null
          ? ArgocdErrorCodeSerializer.parse(
              json["last_check_error"],
              decodePath(path, "last_check_error")
            )
          : json["last_check_error"],
      openRecords: decodeList(
        json["open_records"],
        path,
        "open_records",
        (item: any, p: string, i: number) =>
          ArgocdOpenRecordSerializer.parse(item, decodePath(p, i))
      ),
      project: decodeString(json["project"], path, "project"),
      projectCheckedAt:
        json["project_checked_at"] != null
          ? decodeDateTime(json["project_checked_at"], path, "project_checked_at")
          : json["project_checked_at"],
      projectWarnings: decodeList(
        json["project_warnings"],
        path,
        "project_warnings",
        (item: any, p: string, i: number) =>
          ArgocdProjectWarningSerializer.parse(item, decodePath(p, i))
      ),
      tokenExpiresAt:
        json["token_expires_at"] != null
          ? decodeDateTime(json["token_expires_at"], path, "token_expires_at")
          : json["token_expires_at"],
      tokenLast4: decodeString(json["token_last4"], path, "token_last4"),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
      url: decodeString(json["url"], path, "url"),
      versionWarning:
        json["version_warning"] != null
          ? ArgocdVersionWarningSerializer.parse(
              json["version_warning"],
              decodePath(path, "version_warning")
            )
          : json["version_warning"],
    };
  },

  serialize(value: ArgocdConnectionResponse): any {
    return {
      ...extraProperties(value, [
        "argoVersion",
        "caSha256",
        "destinationServer",
        "lastCheckAt",
        "lastCheckError",
        "openRecords",
        "project",
        "projectCheckedAt",
        "projectWarnings",
        "tokenExpiresAt",
        "tokenLast4",
        "updatedAt",
        "url",
        "versionWarning",
      ]),
      argo_version: value.argoVersion,
      ca_sha256: value.caSha256,
      destination_server: value.destinationServer,
      last_check_at: value.lastCheckAt,
      last_check_error:
        value.lastCheckError != null
          ? ArgocdErrorCodeSerializer.serialize(value.lastCheckError)
          : value.lastCheckError,
      open_records: value.openRecords.map((item: any) =>
        ArgocdOpenRecordSerializer.serialize(item)
      ),
      project: value.project,
      project_checked_at: value.projectCheckedAt,
      project_warnings: value.projectWarnings.map((item: any) =>
        ArgocdProjectWarningSerializer.serialize(item)
      ),
      token_expires_at: value.tokenExpiresAt,
      token_last4: value.tokenLast4,
      updated_at: value.updatedAt,
      url: value.url,
      version_warning:
        value.versionWarning != null
          ? ArgocdVersionWarningSerializer.serialize(value.versionWarning)
          : value.versionWarning,
    };
  },
};
