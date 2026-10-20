// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type ObjectDeleteFailure,
  ObjectDeleteFailureSerializer,
} from "./objectDeleteFailure.js";
/**
 * What a folder delete actually did. A partial delete is reported, never
 * rounded up to success.
 */
export interface DeletePrefixResult {
  /** Objects removed under the prefix, nested folders included. */
  deleted: number;
  /**
   * Objects the store refused to delete (object lock, policy, …), at most
   * the first 1000 of them.
   */
  failed: ObjectDeleteFailure[];
  /** How many objects the store refused in total, listed or not. */
  failedCount: number;
  prefix: string;
}

/** Converts `DeletePrefixResult` values from (`parse`) and to (`serialize`) their JSON form. */
export const DeletePrefixResultSerializer = {
  parse(json: any, path = "$"): DeletePrefixResult {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["deleted", "failed", "failed_count", "prefix"]),
      deleted: decodeInteger(json["deleted"], path, "deleted"),
      failed: decodeList(
        json["failed"],
        path,
        "failed",
        (item: any, p: string, i: number) =>
          ObjectDeleteFailureSerializer.parse(item, decodePath(p, i))
      ),
      failedCount: decodeInteger(json["failed_count"], path, "failed_count"),
      prefix: decodeString(json["prefix"], path, "prefix"),
    };
  },

  serialize(value: DeletePrefixResult): any {
    return {
      ...extraProperties(value, ["deleted", "failed", "failedCount", "prefix"]),
      deleted: value.deleted,
      failed: value.failed.map((item: any) =>
        ObjectDeleteFailureSerializer.serialize(item)
      ),
      failed_count: value.failedCount,
      prefix: value.prefix,
    };
  },
};
