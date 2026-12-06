// this file is @generated
import { decodeString } from "../decode.js";

export const UserMessageKind = {
  Question: "question",
  Steer: "steer",
  FollowUp: "follow_up",
} as const;
export type UserMessageKind = (typeof UserMessageKind)[keyof typeof UserMessageKind];

/** Converts `UserMessageKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const UserMessageKindSerializer = {
  parse(json: any, path = "$"): UserMessageKind {
    return decodeString(json, path) as UserMessageKind;
  },

  serialize(value: UserMessageKind | (string & {})): any {
    return value;
  },
};
