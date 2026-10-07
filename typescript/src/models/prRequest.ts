// this file is @generated
import { extraProperties } from "../json.js";

export interface PrRequest {
  body?: string | undefined;
  title: string;
}

/** Converts `PrRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const PrRequestSerializer = {
  parse(json: any): PrRequest {
    return {
      ...extraProperties(json, ["body", "title"]),
      body: json["body"],
      title: json["title"],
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
