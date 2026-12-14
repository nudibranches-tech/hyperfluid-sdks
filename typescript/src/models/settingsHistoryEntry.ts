// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type SettingsChange, SettingsChangeSerializer } from "./settingsChange.js";
/** A line of the settings history: who, when, from → to. */
export interface SettingsHistoryEntry {
  at: Date;
  /** Absent on a recovered line that did not name the person. */
  by?: string | null | undefined;
  changes: SettingsChange[];
  id: string;
  recovered: boolean;
}

/** Converts `SettingsHistoryEntry` values from (`parse`) and to (`serialize`) their JSON form. */
export const SettingsHistoryEntrySerializer = {
  parse(json: any, path = "$"): SettingsHistoryEntry {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["at", "by", "changes", "id", "recovered"]),
      at: decodeDateTime(json["at"], path, "at"),
      by: json["by"] != null ? decodeString(json["by"], path, "by") : json["by"],
      changes: decodeList(
        json["changes"],
        path,
        "changes",
        (item: any, p: string, i: number) =>
          SettingsChangeSerializer.parse(item, decodePath(p, i))
      ),
      id: decodeString(json["id"], path, "id"),
      recovered: decodeBoolean(json["recovered"], path, "recovered"),
    };
  },

  serialize(value: SettingsHistoryEntry): any {
    return {
      ...extraProperties(value, ["at", "by", "changes", "id", "recovered"]),
      at: value.at,
      by: value.by,
      changes: value.changes.map((item: any) => SettingsChangeSerializer.serialize(item)),
      id: value.id,
      recovered: value.recovered,
    };
  },
};
