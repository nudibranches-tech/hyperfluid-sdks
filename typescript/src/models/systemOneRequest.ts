// this file is @generated
import { extraProperties } from "../json.js";
import { decodeMap, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type SystemOneQuestion,
  SystemOneQuestionSerializer,
} from "./systemOneQuestion.js";
/** TypeSafe's `SystemOneRequest`: named questions about one state. */
export interface SystemOneRequest {
  /** Not supported: a request carrying assets is refused. */
  assets?: unknown | undefined;
  /** Required on the org-scoped surface; ignored on per-model routes. */
  model?: string | null | undefined;
  /** Question name → question, asked and answered in this order. */
  questions: { [key: string]: SystemOneQuestion };
  /** A string, or an object or array sent to the model as its JSON text. */
  state: unknown;
}

/** Converts `SystemOneRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const SystemOneRequestSerializer = {
  parse(json: any, path = "$"): SystemOneRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["assets", "model", "questions", "state"]),
      assets: json["assets"],
      model:
        json["model"] != null
          ? decodeString(json["model"], path, "model")
          : json["model"],
      questions: decodeMap(
        json["questions"],
        path,
        "questions",
        (entry: any, p: string, key: string) =>
          SystemOneQuestionSerializer.parse(entry, decodePath(p, key))
      ),
      state: json["state"],
    };
  },

  serialize(value: SystemOneRequest): any {
    return {
      ...extraProperties(value, ["assets", "model", "questions", "state"]),
      assets: value.assets,
      model: value.model,
      questions: Object.fromEntries(
        Object.entries(value.questions).map(([key, entry]) => [
          key,
          SystemOneQuestionSerializer.serialize(entry),
        ])
      ),
      state: value.state,
    };
  },
};
