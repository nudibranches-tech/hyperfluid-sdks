// this file is @generated
import { decodeString } from "../decode.js";

export const DataNoteCode = {
  FieldAdded: "field_added",
  FieldAddedRequired: "field_added_required",
  FieldRemoved: "field_removed",
  EntityAdded: "entity_added",
  EntityRemoved: "entity_removed",
  StateRemoved: "state_removed",
  AppMissing: "app_missing",
  WillReset: "will_reset",
} as const;
export type DataNoteCode = (typeof DataNoteCode)[keyof typeof DataNoteCode];

/** Converts `DataNoteCode` values from (`parse`) and to (`serialize`) their JSON form. */
export const DataNoteCodeSerializer = {
  parse(json: any, path = "$"): DataNoteCode {
    return decodeString(json, path) as DataNoteCode;
  },

  serialize(value: DataNoteCode | (string & {})): any {
    return value;
  },
};
