// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * A tenant reply. Deliberately just a body: there is no field a tenant could
 * set that would make this message invisible to themselves.
 */
export interface CreateSupportMessageRequest {
  bodyMarkdown: string;
}

/** Converts `CreateSupportMessageRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateSupportMessageRequestSerializer = {
  parse(json: any, path = "$"): CreateSupportMessageRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["body_markdown"]),
      bodyMarkdown: decodeString(json["body_markdown"], path, "body_markdown"),
    };
  },

  serialize(value: CreateSupportMessageRequest): any {
    return {
      ...extraProperties(value, ["bodyMarkdown"]),
      body_markdown: value.bodyMarkdown,
    };
  },
};
