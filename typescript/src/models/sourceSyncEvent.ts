// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type SourceSyncKind, SourceSyncKindSerializer } from "./sourceSyncKind.js";
/** One row of the sync history. */
export interface SourceSyncEvent {
  /** How many consecutive checks reported this same event. */
  attempts: number;
  commitAuthor?: string | null | undefined;
  commitMessage?: string | null | undefined;
  entryHash?: string | null | undefined;
  /** Why a `failed` or `warning` event was recorded. */
  error?: string | null | undefined;
  firstSeenAt: Date;
  id: string;
  /**
   * Image reference an `applied` event rolled out, or an `available` one
   * found.
   */
  image?: string | null | undefined;
  kind: SourceSyncKind | (string & {});
  lastSeenAt: Date;
  /** Image reference running before an `applied` event. */
  previousImage?: string | null | undefined;
  /** Commit the event is about, when there is one. */
  revision?: string | null | undefined;
}

/** Converts `SourceSyncEvent` values from (`parse`) and to (`serialize`) their JSON form. */
export const SourceSyncEventSerializer = {
  parse(json: any, path = "$"): SourceSyncEvent {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "attempts",
        "commit_author",
        "commit_message",
        "entry_hash",
        "error",
        "first_seen_at",
        "id",
        "image",
        "kind",
        "last_seen_at",
        "previous_image",
        "revision",
      ]),
      attempts: decodeInteger(json["attempts"], path, "attempts"),
      commitAuthor:
        json["commit_author"] != null
          ? decodeString(json["commit_author"], path, "commit_author")
          : json["commit_author"],
      commitMessage:
        json["commit_message"] != null
          ? decodeString(json["commit_message"], path, "commit_message")
          : json["commit_message"],
      entryHash:
        json["entry_hash"] != null
          ? decodeString(json["entry_hash"], path, "entry_hash")
          : json["entry_hash"],
      error:
        json["error"] != null
          ? decodeString(json["error"], path, "error")
          : json["error"],
      firstSeenAt: decodeDateTime(json["first_seen_at"], path, "first_seen_at"),
      id: decodeString(json["id"], path, "id"),
      image:
        json["image"] != null
          ? decodeString(json["image"], path, "image")
          : json["image"],
      kind: SourceSyncKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      lastSeenAt: decodeDateTime(json["last_seen_at"], path, "last_seen_at"),
      previousImage:
        json["previous_image"] != null
          ? decodeString(json["previous_image"], path, "previous_image")
          : json["previous_image"],
      revision:
        json["revision"] != null
          ? decodeString(json["revision"], path, "revision")
          : json["revision"],
    };
  },

  serialize(value: SourceSyncEvent): any {
    return {
      ...extraProperties(value, [
        "attempts",
        "commitAuthor",
        "commitMessage",
        "entryHash",
        "error",
        "firstSeenAt",
        "id",
        "image",
        "kind",
        "lastSeenAt",
        "previousImage",
        "revision",
      ]),
      attempts: value.attempts,
      commit_author: value.commitAuthor,
      commit_message: value.commitMessage,
      entry_hash: value.entryHash,
      error: value.error,
      first_seen_at: value.firstSeenAt,
      id: value.id,
      image: value.image,
      kind: SourceSyncKindSerializer.serialize(value.kind),
      last_seen_at: value.lastSeenAt,
      previous_image: value.previousImage,
      revision: value.revision,
    };
  },
};
