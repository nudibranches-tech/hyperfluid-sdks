// this file is @generated
import { extraProperties } from "../json.js";
import { type AtlasEntryKind, AtlasEntryKindSerializer } from "./atlasEntryKind.js";
import { type AtlasStatus, AtlasStatusSerializer } from "./atlasStatus.js";
import { type AtlasVisibility, AtlasVisibilitySerializer } from "./atlasVisibility.js";

export interface AtlasSaveEntry {
  body?: string | undefined;
  docId?: string | undefined;
  docIds?: string[] | undefined;
  expectedRevision: number;
  kind: AtlasEntryKind;
  sectionId?: string | undefined;
  status?: AtlasStatus | undefined;
  title?: string | undefined;
  visibility?: AtlasVisibility | undefined;
}

/** Converts `AtlasSaveEntry` values from (`parse`) and to (`serialize`) their JSON form. */
export const AtlasSaveEntrySerializer = {
  parse(json: any): AtlasSaveEntry {
    return {
      ...extraProperties(json, [
        "body",
        "doc_id",
        "doc_ids",
        "expected_revision",
        "kind",
        "section_id",
        "status",
        "title",
        "visibility",
      ]),
      body: json["body"],
      docId: json["doc_id"],
      docIds: json["doc_ids"],
      expectedRevision: json["expected_revision"],
      kind: AtlasEntryKindSerializer.parse(json["kind"]),
      sectionId: json["section_id"],
      status:
        json["status"] != null ? AtlasStatusSerializer.parse(json["status"]) : undefined,
      title: json["title"],
      visibility:
        json["visibility"] != null
          ? AtlasVisibilitySerializer.parse(json["visibility"])
          : undefined,
    };
  },

  serialize(value: AtlasSaveEntry): any {
    return {
      ...extraProperties(value, [
        "body",
        "docId",
        "docIds",
        "expectedRevision",
        "kind",
        "sectionId",
        "status",
        "title",
        "visibility",
      ]),
      body: value.body,
      doc_id: value.docId,
      doc_ids: value.docIds,
      expected_revision: value.expectedRevision,
      kind: AtlasEntryKindSerializer.serialize(value.kind),
      section_id: value.sectionId,
      status:
        value.status != null ? AtlasStatusSerializer.serialize(value.status) : undefined,
      title: value.title,
      visibility:
        value.visibility != null
          ? AtlasVisibilitySerializer.serialize(value.visibility)
          : undefined,
    };
  },
};
