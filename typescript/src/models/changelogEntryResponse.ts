// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
/**
 * One release note as tenants see it. Deliberately narrower than the stored
 * row: `published` is always true here, and `created_at`/`updated_at` are
 * authoring metadata that would only invite the console to display an edit
 * date instead of the release date.
 */
export interface ChangelogEntryResponse {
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
  parse(json: any): ChangelogEntryResponse {
    return {
      ...extraProperties(json, [
        "announce",
        "body_markdown",
        "id",
        "published_at",
        "title",
        "version",
      ]),
      announce: json["announce"],
      bodyMarkdown: json["body_markdown"],
      id: json["id"],
      publishedAt: parseDateTime(json["published_at"]),
      title: json["title"],
      version: json["version"],
    };
  },

  serialize(value: ChangelogEntryResponse): any {
    return {
      ...extraProperties(value, [
        "announce",
        "bodyMarkdown",
        "id",
        "publishedAt",
        "title",
        "version",
      ]),
      announce: value.announce,
      body_markdown: value.bodyMarkdown,
      id: value.id,
      published_at: value.publishedAt,
      title: value.title,
      version: value.version,
    };
  },
};
