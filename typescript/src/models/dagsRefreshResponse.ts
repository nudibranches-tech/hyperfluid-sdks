// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * One on-demand DAG refresh. `requested_at` is the stamp of the request this
 * verdict answers.
 */
export interface DagsRefreshResponse {
  /** When the run ended (RFC 3339); absent while it runs. */
  completedAt?: string | null | undefined;
  /** What the run did, or why it failed (a trimmed tail of the error output). */
  message?: string | null | undefined;
  /** `Running` | `Succeeded` | `Failed`. */
  phase: string;
  requestedAt: string;
}

/** Converts `DagsRefreshResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const DagsRefreshResponseSerializer = {
  parse(json: any, path = "$"): DagsRefreshResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["completed_at", "message", "phase", "requested_at"]),
      completedAt:
        json["completed_at"] != null
          ? decodeString(json["completed_at"], path, "completed_at")
          : json["completed_at"],
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      phase: decodeString(json["phase"], path, "phase"),
      requestedAt: decodeString(json["requested_at"], path, "requested_at"),
    };
  },

  serialize(value: DagsRefreshResponse): any {
    return {
      ...extraProperties(value, ["completedAt", "message", "phase", "requestedAt"]),
      completed_at: value.completedAt,
      message: value.message,
      phase: value.phase,
      requested_at: value.requestedAt,
    };
  },
};
