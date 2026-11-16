// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type AiAgentWidgetConfig,
  AiAgentWidgetConfigSerializer,
} from "./aiAgentWidgetConfig.js";
import {
  type AiAgentWidgetPhaseDto,
  AiAgentWidgetPhaseDtoSerializer,
} from "./aiAgentWidgetPhaseDto.js";
import {
  type AiAgentWidgetScript,
  AiAgentWidgetScriptSerializer,
} from "./aiAgentWidgetScript.js";

export interface AiAgentWidgetResponse {
  config?: AiAgentWidgetConfig | null | undefined;
  /** The question cap visitors get, with the default applied. */
  effectiveMaxQuestionLength: number;
  enabled: boolean;
  /**
   * Why this agent cannot have a widget (a capability, no explicit tool list,
   * general hfctl), when it cannot: enabling is refused with this message.
   */
  ineligibleReason?: string | null | undefined;
  phase: AiAgentWidgetPhaseDto | (string & {});
  script?: AiAgentWidgetScript | null | undefined;
  /**
   * What the owner should know before exposing this agent to anonymous visitors:
   * what it can read, its service account's rights, and a proxy configuration
   * that makes every visitor share one rate limit. Never blocks on its own.
   */
  warnings: string[];
  /** `wa_…`, the snippet's `data-agent`. Absent until the first enable. */
  widgetId?: string | null | undefined;
}

/** Converts `AiAgentWidgetResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentWidgetResponseSerializer = {
  parse(json: any, path = "$"): AiAgentWidgetResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "config",
        "effective_max_question_length",
        "enabled",
        "ineligible_reason",
        "phase",
        "script",
        "warnings",
        "widget_id",
      ]),
      config:
        json["config"] != null
          ? AiAgentWidgetConfigSerializer.parse(
              json["config"],
              decodePath(path, "config")
            )
          : json["config"],
      effectiveMaxQuestionLength: decodeInteger(
        json["effective_max_question_length"],
        path,
        "effective_max_question_length"
      ),
      enabled: decodeBoolean(json["enabled"], path, "enabled"),
      ineligibleReason:
        json["ineligible_reason"] != null
          ? decodeString(json["ineligible_reason"], path, "ineligible_reason")
          : json["ineligible_reason"],
      phase: AiAgentWidgetPhaseDtoSerializer.parse(
        json["phase"],
        decodePath(path, "phase")
      ),
      script:
        json["script"] != null
          ? AiAgentWidgetScriptSerializer.parse(
              json["script"],
              decodePath(path, "script")
            )
          : json["script"],
      warnings: decodeList(
        json["warnings"],
        path,
        "warnings",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      widgetId:
        json["widget_id"] != null
          ? decodeString(json["widget_id"], path, "widget_id")
          : json["widget_id"],
    };
  },

  serialize(value: AiAgentWidgetResponse): any {
    return {
      ...extraProperties(value, [
        "config",
        "effectiveMaxQuestionLength",
        "enabled",
        "ineligibleReason",
        "phase",
        "script",
        "warnings",
        "widgetId",
      ]),
      config:
        value.config != null
          ? AiAgentWidgetConfigSerializer.serialize(value.config)
          : value.config,
      effective_max_question_length: value.effectiveMaxQuestionLength,
      enabled: value.enabled,
      ineligible_reason: value.ineligibleReason,
      phase: AiAgentWidgetPhaseDtoSerializer.serialize(value.phase),
      script:
        value.script != null
          ? AiAgentWidgetScriptSerializer.serialize(value.script)
          : value.script,
      warnings: value.warnings,
      widget_id: value.widgetId,
    };
  },
};
