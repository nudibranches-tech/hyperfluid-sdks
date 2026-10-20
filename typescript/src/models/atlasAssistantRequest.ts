// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface AtlasAssistantRequest {
  articleId?: string | null | undefined;
  locale?: string | null | undefined;
  question: string;
}

/** Converts `AtlasAssistantRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const AtlasAssistantRequestSerializer = {
  parse(json: any, path = "$"): AtlasAssistantRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["article_id", "locale", "question"]),
      articleId:
        json["article_id"] != null
          ? decodeString(json["article_id"], path, "article_id")
          : json["article_id"],
      locale:
        json["locale"] != null
          ? decodeString(json["locale"], path, "locale")
          : json["locale"],
      question: decodeString(json["question"], path, "question"),
    };
  },

  serialize(value: AtlasAssistantRequest): any {
    return {
      ...extraProperties(value, ["articleId", "locale", "question"]),
      article_id: value.articleId,
      locale: value.locale,
      question: value.question,
    };
  },
};
