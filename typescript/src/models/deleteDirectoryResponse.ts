// this file is @generated
import { extraProperties } from "../json.js";

export interface DeleteDirectoryResponse {
  /** Number of secrets deleted under the prefix. */
  deleted: number;
}

/** Converts `DeleteDirectoryResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const DeleteDirectoryResponseSerializer = {
  parse(json: any): DeleteDirectoryResponse {
    return {
      ...extraProperties(json, ["deleted"]),
      deleted: json["deleted"],
    };
  },

  serialize(value: DeleteDirectoryResponse): any {
    return {
      ...extraProperties(value, ["deleted"]),
      deleted: value.deleted,
    };
  },
};
