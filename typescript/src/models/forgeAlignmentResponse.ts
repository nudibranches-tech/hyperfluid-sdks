// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeList, decodeObject, decodeString } from "../decode.js";
/** `GET /volume-backup-alignment`: which of the forge's points its database can come back to. */
export interface ForgeAlignmentResponse {
  /** The completed points of the forge's volume whose time the archive reaches. */
  covered: string[];
  databaseName: string;
  /** The newest of them. */
  proposed?: string | null | undefined;
  /** The latest: now while archiving is healthy, else the last base backup. */
  windowEnd?: Date | null | undefined;
  /** The earliest instant the database's archive replays to; `null` when it holds nothing. */
  windowStart?: Date | null | undefined;
}

/** Converts `ForgeAlignmentResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ForgeAlignmentResponseSerializer = {
  parse(json: any, path = "$"): ForgeAlignmentResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "covered",
        "database_name",
        "proposed",
        "window_end",
        "window_start",
      ]),
      covered: decodeList(
        json["covered"],
        path,
        "covered",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      databaseName: decodeString(json["database_name"], path, "database_name"),
      proposed:
        json["proposed"] != null
          ? decodeString(json["proposed"], path, "proposed")
          : json["proposed"],
      windowEnd:
        json["window_end"] != null
          ? decodeDateTime(json["window_end"], path, "window_end")
          : json["window_end"],
      windowStart:
        json["window_start"] != null
          ? decodeDateTime(json["window_start"], path, "window_start")
          : json["window_start"],
    };
  },

  serialize(value: ForgeAlignmentResponse): any {
    return {
      ...extraProperties(value, [
        "covered",
        "databaseName",
        "proposed",
        "windowEnd",
        "windowStart",
      ]),
      covered: value.covered,
      database_name: value.databaseName,
      proposed: value.proposed,
      window_end: value.windowEnd,
      window_start: value.windowStart,
    };
  },
};
