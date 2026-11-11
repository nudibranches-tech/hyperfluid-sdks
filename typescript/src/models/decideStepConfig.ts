// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeMap,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type SystemOneQuestion,
  SystemOneQuestionSerializer,
} from "./systemOneQuestion.js";
/** A rows-mode decide step added after a document pipeline's text extraction. */
export interface DecideStepConfig {
  /** Cap on the row content sent as the decision state, in characters. */
  maxContentChars?: number | null | undefined;
  /** System One questions keyed by question id `[a-z0-9_]{1,32}`. */
  questions: { [key: string]: SystemOneQuestion };
  /**
   * Id of a `choice` question whose label becomes the row's category, so a
   * category router downstream files the document by it.
   */
  routeBy?: string | null | undefined;
  /**
   * Per-model gateway URL `<gw>/v1/organizations/<org>/(models|shared-models)/<model>`.
   * The operator mints the pipeline's gateway key for it.
   */
  url: string;
}

/** Converts `DecideStepConfig` values from (`parse`) and to (`serialize`) their JSON form. */
export const DecideStepConfigSerializer = {
  parse(json: any, path = "$"): DecideStepConfig {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["max_content_chars", "questions", "route_by", "url"]),
      maxContentChars:
        json["max_content_chars"] != null
          ? decodeInteger(json["max_content_chars"], path, "max_content_chars")
          : json["max_content_chars"],
      questions: decodeMap(
        json["questions"],
        path,
        "questions",
        (entry: any, p: string, key: string) =>
          SystemOneQuestionSerializer.parse(entry, decodePath(p, key))
      ),
      routeBy:
        json["route_by"] != null
          ? decodeString(json["route_by"], path, "route_by")
          : json["route_by"],
      url: decodeString(json["url"], path, "url"),
    };
  },

  serialize(value: DecideStepConfig): any {
    return {
      ...extraProperties(value, ["maxContentChars", "questions", "routeBy", "url"]),
      max_content_chars: value.maxContentChars,
      questions: Object.fromEntries(
        Object.entries(value.questions).map(([key, entry]) => [
          key,
          SystemOneQuestionSerializer.serialize(entry),
        ])
      ),
      route_by: value.routeBy,
      url: value.url,
    };
  },
};
