// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import { type ChannelState, ChannelStateSerializer } from "./channelState.js";
/** Sound part of the summary. */
export interface AudioChannelSummary {
  in: ChannelState | (string & {});
  out: ChannelState | (string & {});
}

/** Converts `AudioChannelSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const AudioChannelSummarySerializer = {
  parse(json: any, path = "$"): AudioChannelSummary {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["in", "out"]),
      in: ChannelStateSerializer.parse(json["in"], decodePath(path, "in")),
      out: ChannelStateSerializer.parse(json["out"], decodePath(path, "out")),
    };
  },

  serialize(value: AudioChannelSummary): any {
    return {
      ...extraProperties(value, ["in", "out"]),
      in: ChannelStateSerializer.serialize(value.in),
      out: ChannelStateSerializer.serialize(value.out),
    };
  },
};
