// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type ItemEdit, ItemEditSerializer } from "./itemEdit.js";
/** A Spec item, written like a person's edit. */
export interface DescribeProposalItemVariant {
  edit: ItemEdit;
  type: "item";
}

/** Converts `DescribeProposalItemVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const DescribeProposalItemVariantSerializer = {
  parse(json: any, path = "$"): DescribeProposalItemVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["edit", "type"]),
      edit: ItemEditSerializer.parse(json["edit"], decodePath(path, "edit")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "item")
          : "item",
    };
  },

  serialize(value: DescribeProposalItemVariant): any {
    return {
      ...extraProperties(value, ["edit", "type"]),
      edit: ItemEditSerializer.serialize(value.edit),
      type: value.type ?? "item",
    };
  },
};
