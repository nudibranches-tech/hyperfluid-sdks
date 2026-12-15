// this file is @generated
import { decodeString } from "../decode.js";
/** What a Task is for. */
export const TaskKind = {
  Implement: "implement",
  UpdateConsumer: "update_consumer",
  Migrate: "migrate",
  Infra: "infra",
  Review: "review",
} as const;
export type TaskKind = (typeof TaskKind)[keyof typeof TaskKind];

/** Converts `TaskKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const TaskKindSerializer = {
  parse(json: any, path = "$"): TaskKind {
    return decodeString(json, path) as TaskKind;
  },

  serialize(value: TaskKind | (string & {})): any {
    return value;
  },
};
