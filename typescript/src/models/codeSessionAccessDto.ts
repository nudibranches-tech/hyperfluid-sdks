// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject } from "../decode.js";
/** What the caller may do on this session. */
export interface CodeSessionAccessDto {
  canDelete: boolean;
  canFork: boolean;
  /** Rename, share, suspend, open a pull request or a terminal. */
  canManage: boolean;
  /** Prompt, answer permissions and questions, abort, compact. */
  canPrompt: boolean;
  /** Read the conversation, files and changes, and follow the events. */
  canReadTranscript: boolean;
}

/** Converts `CodeSessionAccessDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeSessionAccessDtoSerializer = {
  parse(json: any, path = "$"): CodeSessionAccessDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "can_delete",
        "can_fork",
        "can_manage",
        "can_prompt",
        "can_read_transcript",
      ]),
      canDelete: decodeBoolean(json["can_delete"], path, "can_delete"),
      canFork: decodeBoolean(json["can_fork"], path, "can_fork"),
      canManage: decodeBoolean(json["can_manage"], path, "can_manage"),
      canPrompt: decodeBoolean(json["can_prompt"], path, "can_prompt"),
      canReadTranscript: decodeBoolean(
        json["can_read_transcript"],
        path,
        "can_read_transcript"
      ),
    };
  },

  serialize(value: CodeSessionAccessDto): any {
    return {
      ...extraProperties(value, [
        "canDelete",
        "canFork",
        "canManage",
        "canPrompt",
        "canReadTranscript",
      ]),
      can_delete: value.canDelete,
      can_fork: value.canFork,
      can_manage: value.canManage,
      can_prompt: value.canPrompt,
      can_read_transcript: value.canReadTranscript,
    };
  },
};
