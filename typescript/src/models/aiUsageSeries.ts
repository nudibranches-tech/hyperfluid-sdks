// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type AiUsagePoint, AiUsagePointSerializer } from "./aiUsagePoint.js";

export interface AiUsageSeries {
  /**
   * Organization id, model name or `{principal_type}:{principal_id}`;
   * `__other__` for the folded remainder.
   */
  key: string;
  label: string;
  /** One point per step of the window, ascending, zero-filled. */
  points: AiUsagePoint[];
}

/** Converts `AiUsageSeries` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiUsageSeriesSerializer = {
  parse(json: any, path = "$"): AiUsageSeries {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["key", "label", "points"]),
      key: decodeString(json["key"], path, "key"),
      label: decodeString(json["label"], path, "label"),
      points: decodeList(
        json["points"],
        path,
        "points",
        (item: any, p: string, i: number) =>
          AiUsagePointSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: AiUsageSeries): any {
    return {
      ...extraProperties(value, ["key", "label", "points"]),
      key: value.key,
      label: value.label,
      points: value.points.map((item: any) => AiUsagePointSerializer.serialize(item)),
    };
  },
};
