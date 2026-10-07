// this file is @generated
import { extraProperties } from "../json.js";

export interface SignalBindingsDto {
  channelIds: string[];
  signal: string;
}

/** Converts `SignalBindingsDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const SignalBindingsDtoSerializer = {
  parse(json: any): SignalBindingsDto {
    return {
      ...extraProperties(json, ["channel_ids", "signal"]),
      channelIds: json["channel_ids"],
      signal: json["signal"],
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
