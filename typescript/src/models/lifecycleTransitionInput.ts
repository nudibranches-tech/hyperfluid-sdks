// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** "Move current versions" to another storage class of the zone. */
export interface LifecycleTransitionInput {
  /** RFC 3339, midnight UTC. */
  date?: string | null | undefined;
  days?: number | null | undefined;
  storageClass: string;
}

/** Converts `LifecycleTransitionInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const LifecycleTransitionInputSerializer = {
  parse(json: any, path = "$"): LifecycleTransitionInput {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["date", "days", "storage_class"]),
      date:
        json["date"] != null ? decodeString(json["date"], path, "date") : json["date"],
      days:
        json["days"] != null ? decodeInteger(json["days"], path, "days") : json["days"],
      storageClass: decodeString(json["storage_class"], path, "storage_class"),
    };
  },

  serialize(value: LifecycleTransitionInput): any {
    return {
      ...extraProperties(value, ["date", "days", "storageClass"]),
      date: value.date,
      days: value.days,
      storage_class: value.storageClass,
    };
  },
};
