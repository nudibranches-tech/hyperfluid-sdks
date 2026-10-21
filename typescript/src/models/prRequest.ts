// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface PrRequest {
  body?: string | undefined;
  title: string;
}

/** Converts `PrRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const PrRequestSerializer = {
  parse(json: any, path = "$"): PrRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["body", "title"]),
      body: json["body"] != null ? decodeString(json["body"], path, "body") : undefined,
      title: decodeString(json["title"], path, "title"),
    };
  },

  serialize(value: PrRequest): any {
    return {
      ...extraProperties(value, ["body", "title"]),
      body: value.body,
      title: value.title,
    };
  },
};
