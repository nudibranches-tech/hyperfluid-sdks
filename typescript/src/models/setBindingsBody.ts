// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";

export interface SetBindingsBody {
  /**
   * Channels that receive this signal. Empty = every enabled channel. An
   * alert rule that names its own channels ignores these.
   */
  channelIds: string[];
}

/** Converts `SetBindingsBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetBindingsBodySerializer = {
  parse(json: any, path = "$"): SetBindingsBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["channel_ids"]),
      channelIds: decodeList(
        json["channel_ids"],
        path,
        "channel_ids",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
    };
  },

  serialize(value: SetBindingsBody): any {
    return {
      ...extraProperties(value, ["channelIds"]),
      channel_ids: value.channelIds,
    };
  },
};
