// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type AtlasSaveEntry, AtlasSaveEntrySerializer } from "./atlasSaveEntry.js";

export interface AtlasProcedureRevision {
  actorId?: string | null | undefined;
  content: AtlasSaveEntry;
  createdAt: Date;
  revision: number;
}

/** Converts `AtlasProcedureRevision` values from (`parse`) and to (`serialize`) their JSON form. */
export const AtlasProcedureRevisionSerializer = {
  parse(json: any, path = "$"): AtlasProcedureRevision {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["actor_id", "content", "created_at", "revision"]),
      actorId:
        json["actor_id"] != null
          ? decodeString(json["actor_id"], path, "actor_id")
          : json["actor_id"],
      content: AtlasSaveEntrySerializer.parse(
        json["content"],
        decodePath(path, "content")
      ),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      revision: decodeInteger(json["revision"], path, "revision"),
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
