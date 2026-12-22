// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
/**
 * How many batches, async requests and files an organization has: the totals of the three
 * lists of the Deferred page, which show every row still stored (a row whose content is
 * deleted stays as metadata until the metadata retention ends, and still counts).
 */
export interface LlmAsyncCounts {
  batches: number;
  files: number;
  requests: number;
}

/** Converts `LlmAsyncCounts` values from (`parse`) and to (`serialize`) their JSON form. */
export const LlmAsyncCountsSerializer = {
  parse(json: any, path = "$"): LlmAsyncCounts {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["batches", "files", "requests"]),
      batches: decodeInteger(json["batches"], path, "batches"),
      files: decodeInteger(json["files"], path, "files"),
      requests: decodeInteger(json["requests"], path, "requests"),
    };
  },

  serialize(value: LlmAsyncCounts): any {
    return {
      ...extraProperties(value, ["batches", "files", "requests"]),
      batches: value.batches,
      files: value.files,
      requests: value.requests,
    };
  },
};
