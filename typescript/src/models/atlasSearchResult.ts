// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface AtlasSearchResult {
  docId: string;
  excerpt: string;
  kind: string;
  locale: string;
  score: number;
  sectionId: string;
  summary: string;
  title: string;
}

/** Converts `AtlasSearchResult` values from (`parse`) and to (`serialize`) their JSON form. */
export const AtlasSearchResultSerializer = {
  parse(json: any, path = "$"): AtlasSearchResult {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "doc_id",
        "excerpt",
        "kind",
        "locale",
        "score",
        "section_id",
        "summary",
        "title",
      ]),
      docId: decodeString(json["doc_id"], path, "doc_id"),
      excerpt: decodeString(json["excerpt"], path, "excerpt"),
      kind: decodeString(json["kind"], path, "kind"),
      locale: decodeString(json["locale"], path, "locale"),
      score: decodeInteger(json["score"], path, "score"),
      sectionId: decodeString(json["section_id"], path, "section_id"),
      summary: decodeString(json["summary"], path, "summary"),
      title: decodeString(json["title"], path, "title"),
    };
  },

  serialize(value: AtlasSearchResult): any {
    return {
      ...extraProperties(value, [
        "docId",
        "excerpt",
        "kind",
        "locale",
        "score",
        "sectionId",
        "summary",
        "title",
      ]),
      doc_id: value.docId,
      excerpt: value.excerpt,
      kind: value.kind,
      locale: value.locale,
      score: value.score,
      section_id: value.sectionId,
      summary: value.summary,
      title: value.title,
    };
  },
};
