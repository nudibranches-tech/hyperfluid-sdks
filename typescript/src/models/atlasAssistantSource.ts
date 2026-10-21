// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface AtlasAssistantSource {
  documentId: string;
  excerpt: string;
  sectionId: string;
  title: string;
}

/** Converts `AtlasAssistantSource` values from (`parse`) and to (`serialize`) their JSON form. */
export const AtlasAssistantSourceSerializer = {
  parse(json: any, path = "$"): AtlasAssistantSource {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["document_id", "excerpt", "section_id", "title"]),
      documentId: decodeString(json["document_id"], path, "document_id"),
      excerpt: decodeString(json["excerpt"], path, "excerpt"),
      sectionId: decodeString(json["section_id"], path, "section_id"),
      title: decodeString(json["title"], path, "title"),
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
