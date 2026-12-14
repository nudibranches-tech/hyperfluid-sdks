// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type PartDecl, PartDeclSerializer } from "./partDecl.js";
/** A Part, added to `nodes.yaml`. */
export interface DescribeProposalPartVariant {
  part: PartDecl;
  type: "part";
}

/** Converts `DescribeProposalPartVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const DescribeProposalPartVariantSerializer = {
  parse(json: any, path = "$"): DescribeProposalPartVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["part", "type"]),
      part: PartDeclSerializer.parse(json["part"], decodePath(path, "part")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "part")
          : "part",
    };
  },

  serialize(value: DescribeProposalPartVariant): any {
    return {
      ...extraProperties(value, ["part", "type"]),
      part: PartDeclSerializer.serialize(value.part),
      type: value.type ?? "part",
    };
  },
};
