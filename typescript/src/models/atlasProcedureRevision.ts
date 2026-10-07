// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
import { type AtlasSaveEntry, AtlasSaveEntrySerializer } from "./atlasSaveEntry.js";

export interface AtlasProcedureRevision {
  actorId?: string | null | undefined;
  content: AtlasSaveEntry;
  createdAt: Date;
  revision: number;
}

/** Converts `AtlasProcedureRevision` values from (`parse`) and to (`serialize`) their JSON form. */
export const AtlasProcedureRevisionSerializer = {
  parse(json: any): AtlasProcedureRevision {
    return {
      ...extraProperties(json, ["actor_id", "content", "created_at", "revision"]),
      actorId: json["actor_id"],
      content: AtlasSaveEntrySerializer.parse(json["content"]),
      createdAt: parseDateTime(json["created_at"]),
      revision: json["revision"],
    };
  },

  serialize(value: AtlasProcedureRevision): any {
    return {
      ...extraProperties(value, ["actorId", "content", "createdAt", "revision"]),
      actor_id: value.actorId,
      content: AtlasSaveEntrySerializer.serialize(value.content),
      created_at: value.createdAt,
      revision: value.revision,
    };
  },
};
