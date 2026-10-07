// this file is @generated
import { extraProperties } from "../json.js";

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
  parse(json: any): AtlasSearchResult {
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
      docId: json["doc_id"],
      excerpt: json["excerpt"],
      kind: json["kind"],
      locale: json["locale"],
      score: json["score"],
      sectionId: json["section_id"],
      summary: json["summary"],
      title: json["title"],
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
