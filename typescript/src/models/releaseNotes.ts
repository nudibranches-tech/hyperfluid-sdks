// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type Line, LineSerializer } from "./line.js";
import {
  type RequirementsTally,
  RequirementsTallySerializer,
} from "./requirementsTally.js";
/**
 * The notes of a release (ADR-0060 D13.5), drafted from the Spec deltas of the Changes it
 * carries, never from commit messages; editable, outside `content_hash`.
 */
export interface ReleaseNotes {
  /** Items modified. */
  changed: Line[];
  /** What the release does to the data, from the migration ledger, in words (editable). */
  database: string;
  /**
   * What `describe` Changes wrote into the Spec of what was already built: never New, since
   * users already had it (UX revision 9.8). Absent in notes kept before it existed.
   */
  described?: Line[] | undefined;
  /** The Examples `fix` Changes made pass. */
  fixed: Line[];
  /** What each Change's author wants users to know. */
  forUsers: Line[];
  /**
   * The migrations the release runs, by file name: empty for none. Absent in notes recorded
   * before it was kept, which read "not recorded", never "no migration".
   */
  migrations?: string[] | null | undefined;
  /** Needs and Screens added by `feature` Changes. */
  new: Line[];
  requirements: RequirementsTally;
  /** `revert` Changes. */
  withdrawn: Line[];
}

/** Converts `ReleaseNotes` values from (`parse`) and to (`serialize`) their JSON form. */
export const ReleaseNotesSerializer = {
  parse(json: any, path = "$"): ReleaseNotes {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "changed",
        "database",
        "described",
        "fixed",
        "for_users",
        "migrations",
        "new",
        "requirements",
        "withdrawn",
      ]),
      changed: decodeList(
        json["changed"],
        path,
        "changed",
        (item: any, p: string, i: number) => LineSerializer.parse(item, decodePath(p, i))
      ),
      database: decodeString(json["database"], path, "database"),
      described:
        json["described"] != null
          ? decodeList(
              json["described"],
              path,
              "described",
              (item: any, p: string, i: number) =>
                LineSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      fixed: decodeList(json["fixed"], path, "fixed", (item: any, p: string, i: number) =>
        LineSerializer.parse(item, decodePath(p, i))
      ),
      forUsers: decodeList(
        json["for_users"],
        path,
        "for_users",
        (item: any, p: string, i: number) => LineSerializer.parse(item, decodePath(p, i))
      ),
      migrations:
        json["migrations"] != null
          ? decodeList(
              json["migrations"],
              path,
              "migrations",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["migrations"],
      new: decodeList(json["new"], path, "new", (item: any, p: string, i: number) =>
        LineSerializer.parse(item, decodePath(p, i))
      ),
      requirements: RequirementsTallySerializer.parse(
        json["requirements"],
        decodePath(path, "requirements")
      ),
      withdrawn: decodeList(
        json["withdrawn"],
        path,
        "withdrawn",
        (item: any, p: string, i: number) => LineSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: ReleaseNotes): any {
    return {
      ...extraProperties(value, [
        "changed",
        "database",
        "described",
        "fixed",
        "forUsers",
        "migrations",
        "new",
        "requirements",
        "withdrawn",
      ]),
      changed: value.changed.map((item: any) => LineSerializer.serialize(item)),
      database: value.database,
      described:
        value.described != null
          ? value.described.map((item: any) => LineSerializer.serialize(item))
          : undefined,
      fixed: value.fixed.map((item: any) => LineSerializer.serialize(item)),
      for_users: value.forUsers.map((item: any) => LineSerializer.serialize(item)),
      migrations: value.migrations,
      new: value.new.map((item: any) => LineSerializer.serialize(item)),
      requirements: RequirementsTallySerializer.serialize(value.requirements),
      withdrawn: value.withdrawn.map((item: any) => LineSerializer.serialize(item)),
    };
  },
};
