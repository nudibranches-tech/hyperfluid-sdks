// this file is @generated
import { extraProperties } from "../json.js";
import { decodeMap, decodeObject, decodeString } from "../decode.js";

export interface EditedProposal {
  body: { [key: string]: unknown };
  id: string;
}

/** Converts `EditedProposal` values from (`parse`) and to (`serialize`) their JSON form. */
export const EditedProposalSerializer = {
  parse(json: any, path = "$"): EditedProposal {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["body", "id"]),
      body: decodeMap(json["body"], path, "body", (entry: any) => entry),
      id: decodeString(json["id"], path, "id"),
    };
  },

  serialize(value: EditedProposal): any {
    return {
      ...extraProperties(value, ["body", "id"]),
      body: value.body,
      id: value.id,
    };
  },
};
