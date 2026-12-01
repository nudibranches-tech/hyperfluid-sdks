// this file is @generated
import { decodeString } from "../decode.js";
/** The connection-level event kinds of the SFTP front (s0 ADR-014 D13). */
export const SftpSessionEventKind = {
  PreauthRejected: "preauth_rejected",
  AuthFailed: "auth_failed",
  Banned: "banned",
  AuthSucceeded: "auth_succeeded",
  Disconnected: "disconnected",
} as const;
export type SftpSessionEventKind =
  (typeof SftpSessionEventKind)[keyof typeof SftpSessionEventKind];

/** Converts `SftpSessionEventKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const SftpSessionEventKindSerializer = {
  parse(json: any, path = "$"): SftpSessionEventKind {
    return decodeString(json, path) as SftpSessionEventKind;
  },

  serialize(value: SftpSessionEventKind | (string & {})): any {
    return value;
  },
};
