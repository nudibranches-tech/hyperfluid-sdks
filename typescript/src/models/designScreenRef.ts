// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** A Screen as a row of Change › Design names it. */
export interface DesignScreenRef {
  feature?: string | null | undefined;
  id: string;
  key: string;
  title: string;
}

/** Converts `DesignScreenRef` values from (`parse`) and to (`serialize`) their JSON form. */
export const DesignScreenRefSerializer = {
  parse(json: any, path = "$"): DesignScreenRef {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["feature", "id", "key", "title"]),
      feature:
        json["feature"] != null
          ? decodeString(json["feature"], path, "feature")
          : json["feature"],
      id: decodeString(json["id"], path, "id"),
      key: decodeString(json["key"], path, "key"),
      title: decodeString(json["title"], path, "title"),
    };
  },

  serialize(value: DesignScreenRef): any {
    return {
      ...extraProperties(value, ["feature", "id", "key", "title"]),
      feature: value.feature,
      id: value.id,
      key: value.key,
      title: value.title,
    };
  },
};
