// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** An Interface file, `interfaces/<file>`. */
export interface DescribeProposalInterfaceVariant {
  content: string;
  file: string;
  type: "interface";
}

/** Converts `DescribeProposalInterfaceVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const DescribeProposalInterfaceVariantSerializer = {
  parse(json: any, path = "$"): DescribeProposalInterfaceVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["content", "file", "type"]),
      content: decodeString(json["content"], path, "content"),
      file: decodeString(json["file"], path, "file"),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "interface")
          : "interface",
    };
  },

  serialize(value: DescribeProposalInterfaceVariant): any {
    return {
      ...extraProperties(value, ["content", "file", "type"]),
      content: value.content,
      file: value.file,
      type: value.type ?? "interface",
    };
  },
};
