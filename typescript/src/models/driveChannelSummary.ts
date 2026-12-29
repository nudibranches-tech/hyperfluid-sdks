// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import { type ChannelState, ChannelStateSerializer } from "./channelState.js";
/** Shared folder part of the summary. */
export interface DriveChannelSummary {
  read: ChannelState | (string & {});
  write: ChannelState | (string & {});
}

/** Converts `DriveChannelSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const DriveChannelSummarySerializer = {
  parse(json: any, path = "$"): DriveChannelSummary {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["read", "write"]),
      read: ChannelStateSerializer.parse(json["read"], decodePath(path, "read")),
      write: ChannelStateSerializer.parse(json["write"], decodePath(path, "write")),
    };
  },

  serialize(value: DriveChannelSummary): any {
    return {
      ...extraProperties(value, ["read", "write"]),
      read: ChannelStateSerializer.serialize(value.read),
      write: ChannelStateSerializer.serialize(value.write),
    };
  },
};
