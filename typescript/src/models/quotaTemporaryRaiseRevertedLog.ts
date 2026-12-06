// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * The job ended a time-limited quota raise (ADR-0077 cycle 2, D-C2-11).
 * `outcome` is `reverted` when the limit went back to what it was, `settled`
 * when it already was, `needs_review` when someone changed it in the meantime
 * (nothing was written; a platform administrator decides).
 */
export interface QuotaTemporaryRaiseRevertedLog {
  /** The limit, by its name in the organization's custom limits. */
  field: string;
  organizationId: string;
  outcome: string;
  raisedTo: number;
  requestId: string;
  /** The override it goes back to; absent when it had none (the plan applies). */
  revertedTo?: number | null | undefined;
}

/** Converts `QuotaTemporaryRaiseRevertedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const QuotaTemporaryRaiseRevertedLogSerializer = {
  parse(json: any, path = "$"): QuotaTemporaryRaiseRevertedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "field",
        "organization_id",
        "outcome",
        "raised_to",
        "request_id",
        "reverted_to",
      ]),
      field: decodeString(json["field"], path, "field"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      outcome: decodeString(json["outcome"], path, "outcome"),
      raisedTo: decodeInteger(json["raised_to"], path, "raised_to"),
      requestId: decodeString(json["request_id"], path, "request_id"),
      revertedTo:
        json["reverted_to"] != null
          ? decodeInteger(json["reverted_to"], path, "reverted_to")
          : json["reverted_to"],
    };
  },

  serialize(value: QuotaTemporaryRaiseRevertedLog): any {
    return {
      ...extraProperties(value, [
        "field",
        "organizationId",
        "outcome",
        "raisedTo",
        "requestId",
        "revertedTo",
      ]),
      field: value.field,
      organization_id: value.organizationId,
      outcome: value.outcome,
      raised_to: value.raisedTo,
      request_id: value.requestId,
      reverted_to: value.revertedTo,
    };
  },
};
