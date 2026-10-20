// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";

export interface SignalBindingsDto {
  channelIds: string[];
  signal: string;
}

/** Converts `SignalBindingsDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const SignalBindingsDtoSerializer = {
  parse(json: any, path = "$"): SignalBindingsDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["channel_ids", "signal"]),
      channelIds: decodeList(
        json["channel_ids"],
        path,
        "channel_ids",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      signal: decodeString(json["signal"], path, "signal"),
    };
  },

  serialize(value: SignalBindingsDto): any {
    return {
      ...extraProperties(value, ["channelIds", "signal"]),
      channel_ids: value.channelIds,
      signal: value.signal,
    };
  },
};
