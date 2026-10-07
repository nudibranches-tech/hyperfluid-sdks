// this file is @generated
import { extraProperties } from "../json.js";

export interface SetBindingsBody {
  /** Channels that receive this signal. Empty = every enabled channel. */
  channelIds: string[];
}

/** Converts `SetBindingsBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetBindingsBodySerializer = {
  parse(json: any): SetBindingsBody {
    return {
      ...extraProperties(json, ["channel_ids"]),
      channelIds: json["channel_ids"],
    };
  },

  serialize(value: SetBindingsBody): any {
    return {
      ...extraProperties(value, ["channelIds"]),
      channel_ids: value.channelIds,
    };
  },
};
