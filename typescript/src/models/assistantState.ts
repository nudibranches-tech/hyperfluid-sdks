// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type AssistantStateKind,
  AssistantStateKindSerializer,
} from "./assistantStateKind.js";
/** The Assistant's part of a describe Change, as the page shows it at work. */
export interface AssistantState {
  error?: string | null | undefined;
  /** The files it reads, from the repository root. */
  files?: string[] | undefined;
  /** What it proposed so far. */
  proposals?: number | undefined;
  /** Lines it wrote that are no proposal, each with why. */
  refused?: string[] | undefined;
  since?: Date | null | undefined;
  state: AssistantStateKind | (string & {});
}

/** Converts `AssistantState` values from (`parse`) and to (`serialize`) their JSON form. */
export const AssistantStateSerializer = {
  parse(json: any, path = "$"): AssistantState {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "error",
        "files",
        "proposals",
        "refused",
        "since",
        "state",
      ]),
      error:
        json["error"] != null
          ? decodeString(json["error"], path, "error")
          : json["error"],
      files:
        json["files"] != null
          ? decodeList(json["files"], path, "files", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : undefined,
      proposals:
        json["proposals"] != null
          ? decodeInteger(json["proposals"], path, "proposals")
          : undefined,
      refused:
        json["refused"] != null
          ? decodeList(
              json["refused"],
              path,
              "refused",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      since:
        json["since"] != null
          ? decodeDateTime(json["since"], path, "since")
          : json["since"],
      state: AssistantStateKindSerializer.parse(json["state"], decodePath(path, "state")),
    };
  },

  serialize(value: AssistantState): any {
    return {
      ...extraProperties(value, [
        "error",
        "files",
        "proposals",
        "refused",
        "since",
        "state",
      ]),
      error: value.error,
      files: value.files,
      proposals: value.proposals,
      refused: value.refused,
      since: value.since,
      state: AssistantStateKindSerializer.serialize(value.state),
    };
  },
};
