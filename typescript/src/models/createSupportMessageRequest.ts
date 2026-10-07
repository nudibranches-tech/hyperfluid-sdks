// this file is @generated
import { extraProperties } from "../json.js";
/**
 * A tenant reply. Deliberately just a body: there is no field a tenant could
 * set that would make this message invisible to themselves.
 */
export interface CreateSupportMessageRequest {
  bodyMarkdown: string;
}

/** Converts `CreateSupportMessageRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateSupportMessageRequestSerializer = {
  parse(json: any): CreateSupportMessageRequest {
    return {
      ...extraProperties(json, ["body_markdown"]),
      bodyMarkdown: json["body_markdown"],
    };
  },

  serialize(value: CreateSupportMessageRequest): any {
    return {
      ...extraProperties(value, ["bodyMarkdown"]),
      body_markdown: value.bodyMarkdown,
    };
  },
};
