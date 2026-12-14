// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * The screen (and the element of it) a comment points at; neither for a comment on the whole app
 * ("add a success screen", "make the buttons green").
 */
export interface DraftFocus {
  /** The element of the screen as the sketch names it (`field:freezer`, `action:create`). */
  element?: string | null | undefined;
  /** The id of a Screen of the current draft (`s2`); absent for the whole app. */
  screen?: string | null | undefined;
}

/** Converts `DraftFocus` values from (`parse`) and to (`serialize`) their JSON form. */
export const DraftFocusSerializer = {
  parse(json: any, path = "$"): DraftFocus {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["element", "screen"]),
      element:
        json["element"] != null
          ? decodeString(json["element"], path, "element")
          : json["element"],
      screen:
        json["screen"] != null
          ? decodeString(json["screen"], path, "screen")
          : json["screen"],
    };
  },

  serialize(value: DraftFocus): any {
    return {
      ...extraProperties(value, ["element", "screen"]),
      element: value.element,
      screen: value.screen,
    };
  },
};
