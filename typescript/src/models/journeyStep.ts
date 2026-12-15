// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface JourneyStep {
  /** `create`, `update` or a transition of the Screen's entity. */
  action?: string | null | undefined;
  /** The Example that proves the step. */
  example?: string | null | undefined;
  need?: string | null | undefined;
  screen?: string | null | undefined;
  text: string;
}

/** Converts `JourneyStep` values from (`parse`) and to (`serialize`) their JSON form. */
export const JourneyStepSerializer = {
  parse(json: any, path = "$"): JourneyStep {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["action", "example", "need", "screen", "text"]),
      action:
        json["action"] != null
          ? decodeString(json["action"], path, "action")
          : json["action"],
      example:
        json["example"] != null
          ? decodeString(json["example"], path, "example")
          : json["example"],
      need:
        json["need"] != null ? decodeString(json["need"], path, "need") : json["need"],
      screen:
        json["screen"] != null
          ? decodeString(json["screen"], path, "screen")
          : json["screen"],
      text: decodeString(json["text"], path, "text"),
    };
  },

  serialize(value: JourneyStep): any {
    return {
      ...extraProperties(value, ["action", "example", "need", "screen", "text"]),
      action: value.action,
      example: value.example,
      need: value.need,
      screen: value.screen,
      text: value.text,
    };
  },
};
