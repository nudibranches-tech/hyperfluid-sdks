// this file is @generated
import { extraProperties } from "../json.js";

export interface AtlasAssistantSource {
  documentId: string;
  excerpt: string;
  sectionId: string;
  title: string;
}

/** Converts `AtlasAssistantSource` values from (`parse`) and to (`serialize`) their JSON form. */
export const AtlasAssistantSourceSerializer = {
  parse(json: any): AtlasAssistantSource {
    return {
      ...extraProperties(json, ["document_id", "excerpt", "section_id", "title"]),
      documentId: json["document_id"],
      excerpt: json["excerpt"],
      sectionId: json["section_id"],
      title: json["title"],
    };
  },

  serialize(value: AtlasAssistantSource): any {
    return {
      ...extraProperties(value, ["documentId", "excerpt", "sectionId", "title"]),
      document_id: value.documentId,
      excerpt: value.excerpt,
      section_id: value.sectionId,
      title: value.title,
    };
  },
};
