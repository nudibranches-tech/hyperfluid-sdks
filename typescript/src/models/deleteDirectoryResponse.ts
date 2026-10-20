// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";

export interface DeleteDirectoryResponse {
  /** Number of secrets deleted under the prefix. */
  deleted: number;
}

/** Converts `DeleteDirectoryResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const DeleteDirectoryResponseSerializer = {
  parse(json: any, path = "$"): DeleteDirectoryResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["deleted"]),
      deleted: decodeInteger(json["deleted"], path, "deleted"),
    };
  },

  serialize(value: DeleteDirectoryResponse): any {
    return {
      ...extraProperties(value, ["deleted"]),
      deleted: value.deleted,
    };
  },
};
