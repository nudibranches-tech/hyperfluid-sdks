// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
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
  parse(json: any, path = "$"): AtlasSaveEntry {
    decodeObject(json, path);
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
      body: json["body"] != null ? decodeString(json["body"], path, "body") : undefined,
      docId:
        json["doc_id"] != null ? decodeString(json["doc_id"], path, "doc_id") : undefined,
      docIds:
        json["doc_ids"] != null
          ? decodeList(
              json["doc_ids"],
              path,
              "doc_ids",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      expectedRevision: decodeInteger(
        json["expected_revision"],
        path,
        "expected_revision"
      ),
      kind: AtlasEntryKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      sectionId:
        json["section_id"] != null
          ? decodeString(json["section_id"], path, "section_id")
          : undefined,
      status:
        json["status"] != null
          ? AtlasStatusSerializer.parse(json["status"], decodePath(path, "status"))
          : undefined,
      title:
        json["title"] != null ? decodeString(json["title"], path, "title") : undefined,
      visibility:
        json["visibility"] != null
          ? AtlasVisibilitySerializer.parse(
              json["visibility"],
              decodePath(path, "visibility")
            )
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
