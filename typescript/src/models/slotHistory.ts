// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeList,
  decodeObject,
  decodePath,
} from "../decode.js";
import { type SlotUsage, SlotUsageSerializer } from "./slotUsage.js";
/** `GET .../sapience/budgets/slots` answer. */
export interface SlotHistory {
  from: Date;
  /** Oldest first. Cut at 20 000 rows: `truncated` says so. */
  slots: SlotUsage[];
  to: Date;
  truncated: boolean;
}

/** Converts `SlotHistory` values from (`parse`) and to (`serialize`) their JSON form. */
export const SlotHistorySerializer = {
  parse(json: any, path = "$"): SlotHistory {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["from", "slots", "to", "truncated"]),
      from: decodeDateTime(json["from"], path, "from"),
      slots: decodeList(json["slots"], path, "slots", (item: any, p: string, i: number) =>
        SlotUsageSerializer.parse(item, decodePath(p, i))
      ),
      to: decodeDateTime(json["to"], path, "to"),
      truncated: decodeBoolean(json["truncated"], path, "truncated"),
    };
  },

  serialize(value: SlotHistory): any {
    return {
      ...extraProperties(value, ["from", "slots", "to", "truncated"]),
      from: value.from,
      slots: value.slots.map((item: any) => SlotUsageSerializer.serialize(item)),
      to: value.to,
      truncated: value.truncated,
    };
  },
};
