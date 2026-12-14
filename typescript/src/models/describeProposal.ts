// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type DescribeProposalInterfaceVariant,
  DescribeProposalInterfaceVariantSerializer,
} from "./describeProposalInterfaceVariant.js";
import {
  type DescribeProposalItemVariant,
  DescribeProposalItemVariantSerializer,
} from "./describeProposalItemVariant.js";
import {
  type DescribeProposalPartVariant,
  DescribeProposalPartVariantSerializer,
} from "./describeProposalPartVariant.js";

export interface DescribeProposalItem extends DescribeProposalItemVariant {
  type: "item";
}
export interface DescribeProposalPart extends DescribeProposalPartVariant {
  type: "part";
}
export interface DescribeProposalInterface extends DescribeProposalInterfaceVariant {
  type: "interface";
}

/** What keeping a proposal writes. */
export type DescribeProposal =
  | DescribeProposalItem
  | DescribeProposalPart
  | DescribeProposalInterface;

/** Converts `DescribeProposal` values from (`parse`) and to (`serialize`) their JSON form. */
export const DescribeProposalSerializer = {
  parse(json: any, path = "$"): DescribeProposal {
    decodeObject(json, path);
    switch (json["type"]) {
      case "item":
        return {
          ...DescribeProposalItemVariantSerializer.parse(json, path),
          type: "item",
        };
      case "part":
        return {
          ...DescribeProposalPartVariantSerializer.parse(json, path),
          type: "part",
        };
      case "interface":
        return {
          ...DescribeProposalInterfaceVariantSerializer.parse(json, path),
          type: "interface",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: DescribeProposal): any {
    switch (value.type) {
      case "item":
        return {
          ...DescribeProposalItemVariantSerializer.serialize(value),
          type: "item",
        };
      case "part":
        return {
          ...DescribeProposalPartVariantSerializer.serialize(value),
          type: "part",
        };
      case "interface":
        return {
          ...DescribeProposalInterfaceVariantSerializer.serialize(value),
          type: "interface",
        };
      default:
        return value;
    }
  },
};
