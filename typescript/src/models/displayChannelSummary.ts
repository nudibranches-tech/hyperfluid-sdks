// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import { type ChannelState, ChannelStateSerializer } from "./channelState.js";
/** Display part of the summary. */
export interface DisplayChannelSummary {
  resize: ChannelState | (string & {});
}

/** Converts `DisplayChannelSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const DisplayChannelSummarySerializer = {
  parse(json: any, path = "$"): DisplayChannelSummary {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["resize"]),
      resize: ChannelStateSerializer.parse(json["resize"], decodePath(path, "resize")),
    };
  },

  serialize(value: DisplayChannelSummary): any {
    return {
      ...extraProperties(value, ["resize"]),
      resize: ChannelStateSerializer.serialize(value.resize),
    };
  },
};
