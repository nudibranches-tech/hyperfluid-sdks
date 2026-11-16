// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
/**
 * Limits the agent enforces on its channels (`widget`, `matrix`, `slack`,
 * `discord`). Each unset field is the runtime's default and is never stored.
 */
export interface AiAgentChannelLimitsDto {
  /** Channel questions answered at once. Default 4. */
  maxConcurrent?: number | null | undefined;
  /** Longest channel question, in characters, at most 4000. Default 2000. */
  maxQuestionLength?: number | null | undefined;
  /** Questions one sender may ask back to back. Default 6. */
  perSenderBurst?: number | null | undefined;
  /** Seconds for one sender to earn one more question. Default 20. */
  perSenderRefillSeconds?: number | null | undefined;
  /** Questions answered per sliding 24 hours, per pool. Default 1000. */
  questionsPerDay?: number | null | undefined;
  /**
   * Questions answered per sliding hour, per pool (the widget's, and the chat
   * channels' together). Default 200.
   */
  questionsPerHour?: number | null | undefined;
}

/** Converts `AiAgentChannelLimitsDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentChannelLimitsDtoSerializer = {
  parse(json: any, path = "$"): AiAgentChannelLimitsDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "max_concurrent",
        "max_question_length",
        "per_sender_burst",
        "per_sender_refill_seconds",
        "questions_per_day",
        "questions_per_hour",
      ]),
      maxConcurrent:
        json["max_concurrent"] != null
          ? decodeInteger(json["max_concurrent"], path, "max_concurrent")
          : json["max_concurrent"],
      maxQuestionLength:
        json["max_question_length"] != null
          ? decodeInteger(json["max_question_length"], path, "max_question_length")
          : json["max_question_length"],
      perSenderBurst:
        json["per_sender_burst"] != null
          ? decodeInteger(json["per_sender_burst"], path, "per_sender_burst")
          : json["per_sender_burst"],
      perSenderRefillSeconds:
        json["per_sender_refill_seconds"] != null
          ? decodeInteger(
              json["per_sender_refill_seconds"],
              path,
              "per_sender_refill_seconds"
            )
          : json["per_sender_refill_seconds"],
      questionsPerDay:
        json["questions_per_day"] != null
          ? decodeInteger(json["questions_per_day"], path, "questions_per_day")
          : json["questions_per_day"],
      questionsPerHour:
        json["questions_per_hour"] != null
          ? decodeInteger(json["questions_per_hour"], path, "questions_per_hour")
          : json["questions_per_hour"],
    };
  },

  serialize(value: AiAgentChannelLimitsDto): any {
    return {
      ...extraProperties(value, [
        "maxConcurrent",
        "maxQuestionLength",
        "perSenderBurst",
        "perSenderRefillSeconds",
        "questionsPerDay",
        "questionsPerHour",
      ]),
      max_concurrent: value.maxConcurrent,
      max_question_length: value.maxQuestionLength,
      per_sender_burst: value.perSenderBurst,
      per_sender_refill_seconds: value.perSenderRefillSeconds,
      questions_per_day: value.questionsPerDay,
      questions_per_hour: value.questionsPerHour,
    };
  },
};
