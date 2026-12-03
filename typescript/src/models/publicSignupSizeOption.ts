// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** One size option as an anonymous visitor sees it: no plan information. */
export interface PublicSignupSizeOption {
  description: string;
  /** Stored on the request as `requested_size`; shown uppercased as a badge. */
  key: string;
  title: string;
}

/** Converts `PublicSignupSizeOption` values from (`parse`) and to (`serialize`) their JSON form. */
export const PublicSignupSizeOptionSerializer = {
  parse(json: any, path = "$"): PublicSignupSizeOption {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["description", "key", "title"]),
      description: decodeString(json["description"], path, "description"),
      key: decodeString(json["key"], path, "key"),
      title: decodeString(json["title"], path, "title"),
    };
  },

  serialize(value: PublicSignupSizeOption): any {
    return {
      ...extraProperties(value, ["description", "key", "title"]),
      description: value.description,
      key: value.key,
      title: value.title,
    };
  },
};
