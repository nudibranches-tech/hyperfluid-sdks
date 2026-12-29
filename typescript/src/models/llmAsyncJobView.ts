// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeMap,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type LlmAsyncJobKind, LlmAsyncJobKindSerializer } from "./llmAsyncJobKind.js";
import { type LlmAsyncJobState, LlmAsyncJobStateSerializer } from "./llmAsyncJobState.js";
import {
  type LlmAsyncRunWindow,
  LlmAsyncRunWindowSerializer,
} from "./llmAsyncRunWindow.js";
import { type ValidationError, ValidationErrorSerializer } from "./validationError.js";
/** A batch or an async request of an organization. */
export interface LlmAsyncJobView {
  apiKeyId: string;
  /** The key's name; absent once the key is deleted. */
  apiKeyName?: string | null | undefined;
  cancelRequestedAt?: Date | null | undefined;
  cancelledItems: number;
  completedItems: number;
  completionWindowSecs: number;
  createdAt: Date;
  dataTags: string[];
  /** Registry path without the leading slash, for example `v1/chat/completions`. */
  endpoint: string;
  /** Job-level failure code (`invalid_batch_file`, `validation_failed`, ...). */
  errorCode?: string | null | undefined;
  errorFileId?: string | null | undefined;
  expiredItems: number;
  expiresAt: Date;
  failedItems: number;
  finalizingAt?: Date | null | undefined;
  finishedAt?: Date | null | undefined;
  id: string;
  inProgressAt?: Date | null | undefined;
  inputFileId?: string | null | undefined;
  inputTokens: number;
  kind: LlmAsyncJobKind | (string & {});
  /** The batch's `metadata`: at most 16 string pairs. */
  metadata?: { [key: string]: unknown } | null | undefined;
  /**
   * The metadata is sealed (a job that requires `hds`): only the gateway can open it, so
   * `metadata` is absent and the console shows it as protected.
   */
  metadataSealed?: boolean | undefined;
  organizationId: string;
  outputFileId?: string | null | undefined;
  outputTokens: number;
  /** The id the public API shows: `batch_<hex>` or `async_<hex>`. */
  publicId: string;
  /** When the content is deleted from the payload store. */
  purgeAfter?: Date | null | undefined;
  /** Set once the content is gone; the row stays as metadata until the retention ends. */
  purgedAt?: Date | null | undefined;
  requiredCertifications: string[];
  runWindow: LlmAsyncRunWindow | (string & {});
  site: string;
  state: LlmAsyncJobState | (string & {});
  terminalState?: (LlmAsyncJobState | (string & {})) | null | undefined;
  totalItems: number;
  /**
   * When a batch passed validation and was queued. Absent for an async request (never
   * validated), a batch still validating or rejected, and batches validated before the
   * console recorded it.
   */
  validatedAt?: Date | null | undefined;
  /** At most 100 file-level or line-level errors of a rejected batch; `line` is 0-based. */
  validationErrors: ValidationError[];
}

/** Converts `LlmAsyncJobView` values from (`parse`) and to (`serialize`) their JSON form. */
export const LlmAsyncJobViewSerializer = {
  parse(json: any, path = "$"): LlmAsyncJobView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "api_key_id",
        "api_key_name",
        "cancel_requested_at",
        "cancelled_items",
        "completed_items",
        "completion_window_secs",
        "created_at",
        "data_tags",
        "endpoint",
        "error_code",
        "error_file_id",
        "expired_items",
        "expires_at",
        "failed_items",
        "finalizing_at",
        "finished_at",
        "id",
        "in_progress_at",
        "input_file_id",
        "input_tokens",
        "kind",
        "metadata",
        "metadata_sealed",
        "organization_id",
        "output_file_id",
        "output_tokens",
        "public_id",
        "purge_after",
        "purged_at",
        "required_certifications",
        "run_window",
        "site",
        "state",
        "terminal_state",
        "total_items",
        "validated_at",
        "validation_errors",
      ]),
      apiKeyId: decodeString(json["api_key_id"], path, "api_key_id"),
      apiKeyName:
        json["api_key_name"] != null
          ? decodeString(json["api_key_name"], path, "api_key_name")
          : json["api_key_name"],
      cancelRequestedAt:
        json["cancel_requested_at"] != null
          ? decodeDateTime(json["cancel_requested_at"], path, "cancel_requested_at")
          : json["cancel_requested_at"],
      cancelledItems: decodeInteger(json["cancelled_items"], path, "cancelled_items"),
      completedItems: decodeInteger(json["completed_items"], path, "completed_items"),
      completionWindowSecs: decodeInteger(
        json["completion_window_secs"],
        path,
        "completion_window_secs"
      ),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      dataTags: decodeList(
        json["data_tags"],
        path,
        "data_tags",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      endpoint: decodeString(json["endpoint"], path, "endpoint"),
      errorCode:
        json["error_code"] != null
          ? decodeString(json["error_code"], path, "error_code")
          : json["error_code"],
      errorFileId:
        json["error_file_id"] != null
          ? decodeString(json["error_file_id"], path, "error_file_id")
          : json["error_file_id"],
      expiredItems: decodeInteger(json["expired_items"], path, "expired_items"),
      expiresAt: decodeDateTime(json["expires_at"], path, "expires_at"),
      failedItems: decodeInteger(json["failed_items"], path, "failed_items"),
      finalizingAt:
        json["finalizing_at"] != null
          ? decodeDateTime(json["finalizing_at"], path, "finalizing_at")
          : json["finalizing_at"],
      finishedAt:
        json["finished_at"] != null
          ? decodeDateTime(json["finished_at"], path, "finished_at")
          : json["finished_at"],
      id: decodeString(json["id"], path, "id"),
      inProgressAt:
        json["in_progress_at"] != null
          ? decodeDateTime(json["in_progress_at"], path, "in_progress_at")
          : json["in_progress_at"],
      inputFileId:
        json["input_file_id"] != null
          ? decodeString(json["input_file_id"], path, "input_file_id")
          : json["input_file_id"],
      inputTokens: decodeInteger(json["input_tokens"], path, "input_tokens"),
      kind: LlmAsyncJobKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      metadata:
        json["metadata"] != null
          ? decodeMap(json["metadata"], path, "metadata", (entry: any) => entry)
          : json["metadata"],
      metadataSealed:
        json["metadata_sealed"] != null
          ? decodeBoolean(json["metadata_sealed"], path, "metadata_sealed")
          : undefined,
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      outputFileId:
        json["output_file_id"] != null
          ? decodeString(json["output_file_id"], path, "output_file_id")
          : json["output_file_id"],
      outputTokens: decodeInteger(json["output_tokens"], path, "output_tokens"),
      publicId: decodeString(json["public_id"], path, "public_id"),
      purgeAfter:
        json["purge_after"] != null
          ? decodeDateTime(json["purge_after"], path, "purge_after")
          : json["purge_after"],
      purgedAt:
        json["purged_at"] != null
          ? decodeDateTime(json["purged_at"], path, "purged_at")
          : json["purged_at"],
      requiredCertifications: decodeList(
        json["required_certifications"],
        path,
        "required_certifications",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      runWindow: LlmAsyncRunWindowSerializer.parse(
        json["run_window"],
        decodePath(path, "run_window")
      ),
      site: decodeString(json["site"], path, "site"),
      state: LlmAsyncJobStateSerializer.parse(json["state"], decodePath(path, "state")),
      terminalState:
        json["terminal_state"] != null
          ? LlmAsyncJobStateSerializer.parse(
              json["terminal_state"],
              decodePath(path, "terminal_state")
            )
          : json["terminal_state"],
      totalItems: decodeInteger(json["total_items"], path, "total_items"),
      validatedAt:
        json["validated_at"] != null
          ? decodeDateTime(json["validated_at"], path, "validated_at")
          : json["validated_at"],
      validationErrors: decodeList(
        json["validation_errors"],
        path,
        "validation_errors",
        (item: any, p: string, i: number) =>
          ValidationErrorSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: LlmAsyncJobView): any {
    return {
      ...extraProperties(value, [
        "apiKeyId",
        "apiKeyName",
        "cancelRequestedAt",
        "cancelledItems",
        "completedItems",
        "completionWindowSecs",
        "createdAt",
        "dataTags",
        "endpoint",
        "errorCode",
        "errorFileId",
        "expiredItems",
        "expiresAt",
        "failedItems",
        "finalizingAt",
        "finishedAt",
        "id",
        "inProgressAt",
        "inputFileId",
        "inputTokens",
        "kind",
        "metadata",
        "metadataSealed",
        "organizationId",
        "outputFileId",
        "outputTokens",
        "publicId",
        "purgeAfter",
        "purgedAt",
        "requiredCertifications",
        "runWindow",
        "site",
        "state",
        "terminalState",
        "totalItems",
        "validatedAt",
        "validationErrors",
      ]),
      api_key_id: value.apiKeyId,
      api_key_name: value.apiKeyName,
      cancel_requested_at: value.cancelRequestedAt,
      cancelled_items: value.cancelledItems,
      completed_items: value.completedItems,
      completion_window_secs: value.completionWindowSecs,
      created_at: value.createdAt,
      data_tags: value.dataTags,
      endpoint: value.endpoint,
      error_code: value.errorCode,
      error_file_id: value.errorFileId,
      expired_items: value.expiredItems,
      expires_at: value.expiresAt,
      failed_items: value.failedItems,
      finalizing_at: value.finalizingAt,
      finished_at: value.finishedAt,
      id: value.id,
      in_progress_at: value.inProgressAt,
      input_file_id: value.inputFileId,
      input_tokens: value.inputTokens,
      kind: LlmAsyncJobKindSerializer.serialize(value.kind),
      metadata: value.metadata,
      metadata_sealed: value.metadataSealed,
      organization_id: value.organizationId,
      output_file_id: value.outputFileId,
      output_tokens: value.outputTokens,
      public_id: value.publicId,
      purge_after: value.purgeAfter,
      purged_at: value.purgedAt,
      required_certifications: value.requiredCertifications,
      run_window: LlmAsyncRunWindowSerializer.serialize(value.runWindow),
      site: value.site,
      state: LlmAsyncJobStateSerializer.serialize(value.state),
      terminal_state:
        value.terminalState != null
          ? LlmAsyncJobStateSerializer.serialize(value.terminalState)
          : value.terminalState,
      total_items: value.totalItems,
      validated_at: value.validatedAt,
      validation_errors: value.validationErrors.map((item: any) =>
        ValidationErrorSerializer.serialize(item)
      ),
    };
  },
};
