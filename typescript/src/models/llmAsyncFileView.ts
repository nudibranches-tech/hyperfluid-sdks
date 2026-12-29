// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type LlmAsyncFilePurpose,
  LlmAsyncFilePurposeSerializer,
} from "./llmAsyncFilePurpose.js";
import {
  type LlmAsyncFileState,
  LlmAsyncFileStateSerializer,
} from "./llmAsyncFileState.js";
/** A file of an organization: an uploaded batch input, or a batch's output or error file. */
export interface LlmAsyncFileView {
  apiKeyId: string;
  apiKeyName?: string | null | undefined;
  /** Plaintext size; zero while the file is uploading. */
  bytes: number;
  createdAt: Date;
  deletedAt?: Date | null | undefined;
  expiresAt: Date;
  /** Empty when `filename_sealed`. */
  filename: string;
  /**
   * The name is sealed (a file that requires `hds`): only the gateway can open it, so `filename`
   * is empty and the console shows it as protected.
   */
  filenameSealed?: boolean | undefined;
  id: string;
  /** Output and error files: the batch that wrote them. */
  jobId?: string | null | undefined;
  lineCount?: number | null | undefined;
  organizationId: string;
  /** The id the public API shows: `file-<hex>`. */
  publicId: string;
  purgedAt?: Date | null | undefined;
  purpose: LlmAsyncFilePurpose | (string & {});
  site: string;
  state: LlmAsyncFileState | (string & {});
  uploadedAt?: Date | null | undefined;
}

/** Converts `LlmAsyncFileView` values from (`parse`) and to (`serialize`) their JSON form. */
export const LlmAsyncFileViewSerializer = {
  parse(json: any, path = "$"): LlmAsyncFileView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "api_key_id",
        "api_key_name",
        "bytes",
        "created_at",
        "deleted_at",
        "expires_at",
        "filename",
        "filename_sealed",
        "id",
        "job_id",
        "line_count",
        "organization_id",
        "public_id",
        "purged_at",
        "purpose",
        "site",
        "state",
        "uploaded_at",
      ]),
      apiKeyId: decodeString(json["api_key_id"], path, "api_key_id"),
      apiKeyName:
        json["api_key_name"] != null
          ? decodeString(json["api_key_name"], path, "api_key_name")
          : json["api_key_name"],
      bytes: decodeInteger(json["bytes"], path, "bytes"),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      deletedAt:
        json["deleted_at"] != null
          ? decodeDateTime(json["deleted_at"], path, "deleted_at")
          : json["deleted_at"],
      expiresAt: decodeDateTime(json["expires_at"], path, "expires_at"),
      filename: decodeString(json["filename"], path, "filename"),
      filenameSealed:
        json["filename_sealed"] != null
          ? decodeBoolean(json["filename_sealed"], path, "filename_sealed")
          : undefined,
      id: decodeString(json["id"], path, "id"),
      jobId:
        json["job_id"] != null
          ? decodeString(json["job_id"], path, "job_id")
          : json["job_id"],
      lineCount:
        json["line_count"] != null
          ? decodeInteger(json["line_count"], path, "line_count")
          : json["line_count"],
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      publicId: decodeString(json["public_id"], path, "public_id"),
      purgedAt:
        json["purged_at"] != null
          ? decodeDateTime(json["purged_at"], path, "purged_at")
          : json["purged_at"],
      purpose: LlmAsyncFilePurposeSerializer.parse(
        json["purpose"],
        decodePath(path, "purpose")
      ),
      site: decodeString(json["site"], path, "site"),
      state: LlmAsyncFileStateSerializer.parse(json["state"], decodePath(path, "state")),
      uploadedAt:
        json["uploaded_at"] != null
          ? decodeDateTime(json["uploaded_at"], path, "uploaded_at")
          : json["uploaded_at"],
    };
  },

  serialize(value: LlmAsyncFileView): any {
    return {
      ...extraProperties(value, [
        "apiKeyId",
        "apiKeyName",
        "bytes",
        "createdAt",
        "deletedAt",
        "expiresAt",
        "filename",
        "filenameSealed",
        "id",
        "jobId",
        "lineCount",
        "organizationId",
        "publicId",
        "purgedAt",
        "purpose",
        "site",
        "state",
        "uploadedAt",
      ]),
      api_key_id: value.apiKeyId,
      api_key_name: value.apiKeyName,
      bytes: value.bytes,
      created_at: value.createdAt,
      deleted_at: value.deletedAt,
      expires_at: value.expiresAt,
      filename: value.filename,
      filename_sealed: value.filenameSealed,
      id: value.id,
      job_id: value.jobId,
      line_count: value.lineCount,
      organization_id: value.organizationId,
      public_id: value.publicId,
      purged_at: value.purgedAt,
      purpose: LlmAsyncFilePurposeSerializer.serialize(value.purpose),
      site: value.site,
      state: LlmAsyncFileStateSerializer.serialize(value.state),
      uploaded_at: value.uploadedAt,
    };
  },
};
