// this file is @generated
import { extraProperties } from "../json.js";

export interface AtlasAssistantRequest {
  articleId?: string | null | undefined;
  locale?: string | null | undefined;
  question: string;
}

/** Converts `AtlasAssistantRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const AtlasAssistantRequestSerializer = {
  parse(json: any): AtlasAssistantRequest {
    return {
      ...extraProperties(json, ["article_id", "locale", "question"]),
      articleId: json["article_id"],
      locale: json["locale"],
      question: json["question"],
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
