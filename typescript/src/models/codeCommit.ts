// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodeString,
} from "../decode.js";
/** One commit, with who wrote it and for whom. */
export interface CodeCommit {
  /** Lines it added and removed; `None` when the forge does not count them. */
  additions?: number | null | undefined;
  authorEmail: string;
  /** Empty when the forge does not say. */
  authorName: string;
  authoredAt?: Date | null | undefined;
  /** The console wrote it for the person who is its author (a Spec edit, a merge of `main`). */
  consoleWrite: boolean;
  deletions?: number | null | undefined;
  message: string;
  /** The person a Builder run wrote it for, from its `On-Behalf-Of` trailer. */
  onBehalfOf?: string | null | undefined;
  /** The Builder run that wrote it, from its `Yggdrasil-Run` trailer. */
  runId?: string | null | undefined;
  sha: string;
  /** The first line of the message. */
  subject: string;
}

/** Converts `CodeCommit` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeCommitSerializer = {
  parse(json: any, path = "$"): CodeCommit {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "additions",
        "author_email",
        "author_name",
        "authored_at",
        "console_write",
        "deletions",
        "message",
        "on_behalf_of",
        "run_id",
        "sha",
        "subject",
      ]),
      additions:
        json["additions"] != null
          ? decodeInteger(json["additions"], path, "additions")
          : json["additions"],
      authorEmail: decodeString(json["author_email"], path, "author_email"),
      authorName: decodeString(json["author_name"], path, "author_name"),
      authoredAt:
        json["authored_at"] != null
          ? decodeDateTime(json["authored_at"], path, "authored_at")
          : json["authored_at"],
      consoleWrite: decodeBoolean(json["console_write"], path, "console_write"),
      deletions:
        json["deletions"] != null
          ? decodeInteger(json["deletions"], path, "deletions")
          : json["deletions"],
      message: decodeString(json["message"], path, "message"),
      onBehalfOf:
        json["on_behalf_of"] != null
          ? decodeString(json["on_behalf_of"], path, "on_behalf_of")
          : json["on_behalf_of"],
      runId:
        json["run_id"] != null
          ? decodeString(json["run_id"], path, "run_id")
          : json["run_id"],
      sha: decodeString(json["sha"], path, "sha"),
      subject: decodeString(json["subject"], path, "subject"),
    };
  },

  serialize(value: CodeCommit): any {
    return {
      ...extraProperties(value, [
        "additions",
        "authorEmail",
        "authorName",
        "authoredAt",
        "consoleWrite",
        "deletions",
        "message",
        "onBehalfOf",
        "runId",
        "sha",
        "subject",
      ]),
      additions: value.additions,
      author_email: value.authorEmail,
      author_name: value.authorName,
      authored_at: value.authoredAt,
      console_write: value.consoleWrite,
      deletions: value.deletions,
      message: value.message,
      on_behalf_of: value.onBehalfOf,
      run_id: value.runId,
      sha: value.sha,
      subject: value.subject,
    };
  },
};
