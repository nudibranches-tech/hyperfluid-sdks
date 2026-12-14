// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type EditedProposal, EditedProposalSerializer } from "./editedProposal.js";
/** "Keep" proposals (as proposed, or with the person's words), or "Keep all from files". */
export interface KeepDescribeRequest {
  /**
   * Proposals kept with the person's words: the item's body, the Part, or `{content}` of an
   * Interface file.
   */
  edits?: EditedProposal[] | undefined;
  /** Every proposal read from files and still proposed. */
  fromFiles?: boolean | undefined;
  ids?: string[] | undefined;
}

/** Converts `KeepDescribeRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const KeepDescribeRequestSerializer = {
  parse(json: any, path = "$"): KeepDescribeRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["edits", "from_files", "ids"]),
      edits:
        json["edits"] != null
          ? decodeList(json["edits"], path, "edits", (item: any, p: string, i: number) =>
              EditedProposalSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      fromFiles:
        json["from_files"] != null
          ? decodeBoolean(json["from_files"], path, "from_files")
          : undefined,
      ids:
        json["ids"] != null
          ? decodeList(json["ids"], path, "ids", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : undefined,
    };
  },

  serialize(value: KeepDescribeRequest): any {
    return {
      ...extraProperties(value, ["edits", "fromFiles", "ids"]),
      edits:
        value.edits != null
          ? value.edits.map((item: any) => EditedProposalSerializer.serialize(item))
          : undefined,
      from_files: value.fromFiles,
      ids: value.ids,
    };
  },
};
