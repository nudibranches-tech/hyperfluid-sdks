// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties, pickProperties } from "../json.js";
import { type AtlasSaveEntry, AtlasSaveEntrySerializer } from "./atlasSaveEntry.js";

export interface AtlasEntry extends AtlasSaveEntry {
  id: string;
  ownerId: string;
  revision: number;
  updatedAt: Date;
}

/** Converts `AtlasEntry` values from (`parse`) and to (`serialize`) their JSON form. */
export const AtlasEntrySerializer = {
  parse(json: any): AtlasEntry {
    return {
      ...extraProperties(json, [
        "id",
        "owner_id",
        "revision",
        "updated_at",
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
      ...pickProperties(AtlasSaveEntrySerializer.parse(json), [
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
      id: json["id"],
      ownerId: json["owner_id"],
      revision: json["revision"],
      updatedAt: parseDateTime(json["updated_at"]),
    };
  },

  serialize(value: AtlasEntry): any {
    return {
      ...extraProperties(value, [
        "id",
        "ownerId",
        "revision",
        "updatedAt",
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
      ...pickProperties(AtlasSaveEntrySerializer.serialize(value), [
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
      id: value.id,
      owner_id: value.ownerId,
      revision: value.revision,
      updated_at: value.updatedAt,
    };
  },
};
