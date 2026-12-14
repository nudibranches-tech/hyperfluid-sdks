// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type InstructionBuild, InstructionBuildSerializer } from "./instructionBuild.js";
import { type InstructionFile, InstructionFileSerializer } from "./instructionFile.js";
import { type RunError, RunErrorSerializer } from "./runError.js";
import { type YggRunStatus, YggRunStatusSerializer } from "./yggRunStatus.js";
/** The run an instruction started, as its reply shows it. */
export interface InstructionRun {
  build?: InstructionBuild | null | undefined;
  createdAt: Date;
  error?: RunError | null | undefined;
  /** The files it changed; absent when not known (no push yet, or the forge did not say). */
  files?: InstructionFile[] | null | undefined;
  finishedAt?: Date | null | undefined;
  headAfter?: string | null | undefined;
  headBefore?: string | null | undefined;
  id: string;
  nothingToChange: boolean;
  /** Its number in the Change, the first run being 1: "Run 3". */
  number: number;
  status: YggRunStatus | (string & {});
  /** What the Builder says it did, and the assumptions it made. */
  summary?: string | null | undefined;
  /** The Tasks it carries, by key (`t1`); absent when it carries none the current Plan names. */
  tasks?: string[] | undefined;
}

/** Converts `InstructionRun` values from (`parse`) and to (`serialize`) their JSON form. */
export const InstructionRunSerializer = {
  parse(json: any, path = "$"): InstructionRun {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "build",
        "created_at",
        "error",
        "files",
        "finished_at",
        "head_after",
        "head_before",
        "id",
        "nothing_to_change",
        "number",
        "status",
        "summary",
        "tasks",
      ]),
      build:
        json["build"] != null
          ? InstructionBuildSerializer.parse(json["build"], decodePath(path, "build"))
          : json["build"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      error:
        json["error"] != null
          ? RunErrorSerializer.parse(json["error"], decodePath(path, "error"))
          : json["error"],
      files:
        json["files"] != null
          ? decodeList(json["files"], path, "files", (item: any, p: string, i: number) =>
              InstructionFileSerializer.parse(item, decodePath(p, i))
            )
          : json["files"],
      finishedAt:
        json["finished_at"] != null
          ? decodeDateTime(json["finished_at"], path, "finished_at")
          : json["finished_at"],
      headAfter:
        json["head_after"] != null
          ? decodeString(json["head_after"], path, "head_after")
          : json["head_after"],
      headBefore:
        json["head_before"] != null
          ? decodeString(json["head_before"], path, "head_before")
          : json["head_before"],
      id: decodeString(json["id"], path, "id"),
      nothingToChange: decodeBoolean(
        json["nothing_to_change"],
        path,
        "nothing_to_change"
      ),
      number: decodeInteger(json["number"], path, "number"),
      status: YggRunStatusSerializer.parse(json["status"], decodePath(path, "status")),
      summary:
        json["summary"] != null
          ? decodeString(json["summary"], path, "summary")
          : json["summary"],
      tasks:
        json["tasks"] != null
          ? decodeList(json["tasks"], path, "tasks", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : undefined,
    };
  },

  serialize(value: InstructionRun): any {
    return {
      ...extraProperties(value, [
        "build",
        "createdAt",
        "error",
        "files",
        "finishedAt",
        "headAfter",
        "headBefore",
        "id",
        "nothingToChange",
        "number",
        "status",
        "summary",
        "tasks",
      ]),
      build:
        value.build != null
          ? InstructionBuildSerializer.serialize(value.build)
          : value.build,
      created_at: value.createdAt,
      error:
        value.error != null ? RunErrorSerializer.serialize(value.error) : value.error,
      files:
        value.files != null
          ? value.files.map((item: any) => InstructionFileSerializer.serialize(item))
          : value.files,
      finished_at: value.finishedAt,
      head_after: value.headAfter,
      head_before: value.headBefore,
      id: value.id,
      nothing_to_change: value.nothingToChange,
      number: value.number,
      status: YggRunStatusSerializer.serialize(value.status),
      summary: value.summary,
      tasks: value.tasks,
    };
  },
};
