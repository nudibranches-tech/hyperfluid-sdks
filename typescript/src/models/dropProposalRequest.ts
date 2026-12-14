// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/** "Drop": some proposed edits, or the whole proposal with its instruction. */
export interface DropProposalRequest {
  /** The edits to drop; the whole proposal when absent. */
  ids?: string[] | null | undefined;
  /** The items to drop, by the key their delta names; added to `ids`. */
  keys?: string[] | null | undefined;
}

/** Converts `DropProposalRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const DropProposalRequestSerializer = {
  parse(json: any, path = "$"): DropProposalRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["ids", "keys"]),
      ids:
        json["ids"] != null
          ? decodeList(json["ids"], path, "ids", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : json["ids"],
      keys:
        json["keys"] != null
          ? decodeList(json["keys"], path, "keys", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : json["keys"],
    };
  },

  serialize(value: DropProposalRequest): any {
    return {
      ...extraProperties(value, ["ids", "keys"]),
      ids: value.ids,
      keys: value.keys,
    };
  },
};
