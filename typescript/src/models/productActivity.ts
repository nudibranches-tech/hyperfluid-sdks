// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodePath } from "../decode.js";
import { type ActivityEvent, ActivityEventSerializer } from "./activityEvent.js";
/** What `GET products/{id}/events` returns. */
export interface ProductActivity {
  /** The newest first. */
  events: ActivityEvent[];
  /** Older Change events exist than the 500 read. */
  truncated: boolean;
}

/** Converts `ProductActivity` values from (`parse`) and to (`serialize`) their JSON form. */
export const ProductActivitySerializer = {
  parse(json: any, path = "$"): ProductActivity {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["events", "truncated"]),
      events: decodeList(
        json["events"],
        path,
        "events",
        (item: any, p: string, i: number) =>
          ActivityEventSerializer.parse(item, decodePath(p, i))
      ),
      truncated: decodeBoolean(json["truncated"], path, "truncated"),
    };
  },

  serialize(value: ProductActivity): any {
    return {
      ...extraProperties(value, ["events", "truncated"]),
      events: value.events.map((item: any) => ActivityEventSerializer.serialize(item)),
      truncated: value.truncated,
    };
  },
};
