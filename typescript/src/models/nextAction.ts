// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type NextActionKeepDiggingVariant,
  NextActionKeepDiggingVariantSerializer,
} from "./nextActionKeepDiggingVariant.js";
import {
  type NextActionWidenWindowVariant,
  NextActionWidenWindowVariantSerializer,
} from "./nextActionWidenWindowVariant.js";

export interface NextActionWidenWindow extends NextActionWidenWindowVariant {
  kind: "widen_window";
}
export interface NextActionKeepDigging extends NextActionKeepDiggingVariant {
  kind: "keep_digging";
}

export type NextAction = NextActionWidenWindow | NextActionKeepDigging;

/** Converts `NextAction` values from (`parse`) and to (`serialize`) their JSON form. */
export const NextActionSerializer = {
  parse(json: any, path = "$"): NextAction {
    decodeObject(json, path);
    switch (json["kind"]) {
      case "widen_window":
        return {
          ...NextActionWidenWindowVariantSerializer.parse(json, path),
          kind: "widen_window",
        };
      case "keep_digging":
        return {
          ...NextActionKeepDiggingVariantSerializer.parse(json, path),
          kind: "keep_digging",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: NextAction): any {
    switch (value.kind) {
      case "widen_window":
        return {
          ...NextActionWidenWindowVariantSerializer.serialize(value),
          kind: "widen_window",
        };
      case "keep_digging":
        return {
          ...NextActionKeepDiggingVariantSerializer.serialize(value),
          kind: "keep_digging",
        };
      default:
        return value;
    }
  },
};
