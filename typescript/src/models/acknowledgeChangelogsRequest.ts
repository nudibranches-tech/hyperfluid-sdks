// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/** Ids of the entries the caller has just read (the dialog's content). */
export interface AcknowledgeChangelogsRequest {
  /** 1 to 100 entry ids. Ids that are not published entries are ignored. */
  entryIds: string[];
}

/** Converts `AcknowledgeChangelogsRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const AcknowledgeChangelogsRequestSerializer = {
  parse(json: any, path = "$"): AcknowledgeChangelogsRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["entry_ids"]),
      entryIds: decodeList(
        json["entry_ids"],
        path,
        "entry_ids",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
    };
  },

  serialize(value: AcknowledgeChangelogsRequest): any {
    return {
      ...extraProperties(value, ["entryIds"]),
      entry_ids: value.entryIds,
    };
  },
};
