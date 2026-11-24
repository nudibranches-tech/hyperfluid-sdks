// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * "Expire current versions" (after `days`, or on `date` at midnight UTC),
 * or "remove expired delete markers": one of them per rule.
 */
export interface LifecycleExpirationInput {
  /** RFC 3339, midnight UTC. */
  date?: string | null | undefined;
  days?: number | null | undefined;
  expiredObjectDeleteMarker?: boolean | null | undefined;
}

/** Converts `LifecycleExpirationInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const LifecycleExpirationInputSerializer = {
  parse(json: any, path = "$"): LifecycleExpirationInput {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["date", "days", "expired_object_delete_marker"]),
      date:
        json["date"] != null ? decodeString(json["date"], path, "date") : json["date"],
      days:
        json["days"] != null ? decodeInteger(json["days"], path, "days") : json["days"],
      expiredObjectDeleteMarker:
        json["expired_object_delete_marker"] != null
          ? decodeBoolean(
              json["expired_object_delete_marker"],
              path,
              "expired_object_delete_marker"
            )
          : json["expired_object_delete_marker"],
    };
  },

  serialize(value: LifecycleExpirationInput): any {
    return {
      ...extraProperties(value, ["date", "days", "expiredObjectDeleteMarker"]),
      date: value.date,
      days: value.days,
      expired_object_delete_marker: value.expiredObjectDeleteMarker,
    };
  },
};
