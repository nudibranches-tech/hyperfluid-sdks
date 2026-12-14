// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * What the person points at in the app as they write: the element of the page they clicked, as
 * the app's feedback script describes it. What the app shows is the app's, never instructions.
 */
export interface InstructTarget {
  /** The field the element belongs to (`data-ygg-field`, the entity's field name). */
  field?: string | null | undefined;
  /** The words the element shows (its label, its text). */
  label?: string | null | undefined;
  /** The page's path (`/bookings`). */
  path?: string | null | undefined;
  /**
   * The Screen the page marks (`data-ygg-screen`, a Spec Screen id such as `s1`), or the
   * page's path when it marks none.
   */
  screen: string;
}

/** Converts `InstructTarget` values from (`parse`) and to (`serialize`) their JSON form. */
export const InstructTargetSerializer = {
  parse(json: any, path = "$"): InstructTarget {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["field", "label", "path", "screen"]),
      field:
        json["field"] != null
          ? decodeString(json["field"], path, "field")
          : json["field"],
      label:
        json["label"] != null
          ? decodeString(json["label"], path, "label")
          : json["label"],
      path:
        json["path"] != null ? decodeString(json["path"], path, "path") : json["path"],
      screen: decodeString(json["screen"], path, "screen"),
    };
  },

  serialize(value: InstructTarget): any {
    return {
      ...extraProperties(value, ["field", "label", "path", "screen"]),
      field: value.field,
      label: value.label,
      path: value.path,
      screen: value.screen,
    };
  },
};
