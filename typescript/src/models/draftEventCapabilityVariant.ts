// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** A capability begins: its section appears. */
export interface DraftEventCapabilityVariant {
  purpose: string;
  slug: string;
  title: string;
  type: "capability";
}

/** Converts `DraftEventCapabilityVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const DraftEventCapabilityVariantSerializer = {
  parse(json: any, path = "$"): DraftEventCapabilityVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["purpose", "slug", "title", "type"]),
      purpose: decodeString(json["purpose"], path, "purpose"),
      slug: decodeString(json["slug"], path, "slug"),
      title: decodeString(json["title"], path, "title"),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "capability")
          : "capability",
    };
  },

  serialize(value: DraftEventCapabilityVariant): any {
    return {
      ...extraProperties(value, ["purpose", "slug", "title", "type"]),
      purpose: value.purpose,
      slug: value.slug,
      title: value.title,
      type: value.type ?? "capability",
    };
  },
};
