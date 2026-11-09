// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeDateTime, decodeObject, decodeString } from "../decode.js";
/**
 * One release note as tenants see it. Deliberately narrower than the stored
 * row: `published` is always true here, and `created_at`/`updated_at` are
 * authoring metadata that would only invite the console to display an edit
 * date instead of the release date.
 */
export interface ChangelogEntryResponse {
  /**
   * Whether the calling user has already read this entry, on any browser.
   * Always false for a service account, which has no read state.
   */
  acknowledged: boolean;
  /**
   * False for entries that belong in the history without popping the
   * what's-new dialog (a small patch note).
   */
  announce: boolean;
  bodyMarkdown: string;
  /**
   * Stable identity, and the console's "already seen" key — unchanged by
   * edits to the body, so amending a note does not re-notify every user.
   */
  id: string;
  publishedAt: Date;
  title: string;
  version: string;
}

/** Converts `ChangelogEntryResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ChangelogEntryResponseSerializer = {
  parse(json: any, path = "$"): ChangelogEntryResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "acknowledged",
        "announce",
        "body_markdown",
        "id",
        "published_at",
        "title",
        "version",
      ]),
      acknowledged: decodeBoolean(json["acknowledged"], path, "acknowledged"),
      announce: decodeBoolean(json["announce"], path, "announce"),
      bodyMarkdown: decodeString(json["body_markdown"], path, "body_markdown"),
      id: decodeString(json["id"], path, "id"),
      publishedAt: decodeDateTime(json["published_at"], path, "published_at"),
      title: decodeString(json["title"], path, "title"),
      version: decodeString(json["version"], path, "version"),
    };
  },

  serialize(value: ChangelogEntryResponse): any {
    return {
      ...extraProperties(value, [
        "acknowledged",
        "announce",
        "bodyMarkdown",
        "id",
        "publishedAt",
        "title",
        "version",
      ]),
      acknowledged: value.acknowledged,
      announce: value.announce,
      body_markdown: value.bodyMarkdown,
      id: value.id,
      published_at: value.publishedAt,
      title: value.title,
      version: value.version,
    };
  },
};
