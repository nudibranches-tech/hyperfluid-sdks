// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodeString,
} from "../decode.js";
/**
 * A widget configuration. Unset optional fields stay unset on the agent: their
 * defaults are applied where they are used, never stored.
 */
export interface AiAgentWidgetConfig {
  /** Accept any origin. Deliberately explicit; the console flags it. */
  allowAnyOrigin?: boolean | undefined;
  /**
   * Origins allowed to embed the widget, each `https://host[:port]`
   * (`http://` only for localhost). Required unless `allow_any_origin`.
   */
  allowedOrigins?: string[] | undefined;
  /** `#rrggbb`. Refused when neither dark nor white text reaches WCAG AA on it. */
  colour?: string | null | undefined;
  greeting?: string | null | undefined;
  /** `fr` or `en`. */
  lang?: string | null | undefined;
  /** Longest visitor question, 1-4000 characters. Unset: 800. */
  maxQuestionLength?: number | null | undefined;
  /** The customer's privacy notice, `https://`. Required. */
  privacyUrl: string;
  /** Idle widget conversations are kept this long, 1-720 hours. Unset: 24. */
  sessionRetentionHours?: number | null | undefined;
  /** Up to 6 suggestion chips, 200 characters each. */
  suggestions?: string[] | undefined;
  title?: string | null | undefined;
}

/** Converts `AiAgentWidgetConfig` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentWidgetConfigSerializer = {
  parse(json: any, path = "$"): AiAgentWidgetConfig {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "allow_any_origin",
        "allowed_origins",
        "colour",
        "greeting",
        "lang",
        "max_question_length",
        "privacy_url",
        "session_retention_hours",
        "suggestions",
        "title",
      ]),
      allowAnyOrigin:
        json["allow_any_origin"] != null
          ? decodeBoolean(json["allow_any_origin"], path, "allow_any_origin")
          : undefined,
      allowedOrigins:
        json["allowed_origins"] != null
          ? decodeList(
              json["allowed_origins"],
              path,
              "allowed_origins",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      colour:
        json["colour"] != null
          ? decodeString(json["colour"], path, "colour")
          : json["colour"],
      greeting:
        json["greeting"] != null
          ? decodeString(json["greeting"], path, "greeting")
          : json["greeting"],
      lang:
        json["lang"] != null ? decodeString(json["lang"], path, "lang") : json["lang"],
      maxQuestionLength:
        json["max_question_length"] != null
          ? decodeInteger(json["max_question_length"], path, "max_question_length")
          : json["max_question_length"],
      privacyUrl: decodeString(json["privacy_url"], path, "privacy_url"),
      sessionRetentionHours:
        json["session_retention_hours"] != null
          ? decodeInteger(
              json["session_retention_hours"],
              path,
              "session_retention_hours"
            )
          : json["session_retention_hours"],
      suggestions:
        json["suggestions"] != null
          ? decodeList(
              json["suggestions"],
              path,
              "suggestions",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      title:
        json["title"] != null
          ? decodeString(json["title"], path, "title")
          : json["title"],
    };
  },

  serialize(value: AiAgentWidgetConfig): any {
    return {
      ...extraProperties(value, [
        "allowAnyOrigin",
        "allowedOrigins",
        "colour",
        "greeting",
        "lang",
        "maxQuestionLength",
        "privacyUrl",
        "sessionRetentionHours",
        "suggestions",
        "title",
      ]),
      allow_any_origin: value.allowAnyOrigin,
      allowed_origins: value.allowedOrigins,
      colour: value.colour,
      greeting: value.greeting,
      lang: value.lang,
      max_question_length: value.maxQuestionLength,
      privacy_url: value.privacyUrl,
      session_retention_hours: value.sessionRetentionHours,
      suggestions: value.suggestions,
      title: value.title,
    };
  },
};
