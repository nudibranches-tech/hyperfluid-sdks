// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath } from "../decode.js";
import { type ChannelState, ChannelStateSerializer } from "./channelState.js";
/** Clipboard part of the summary. */
export interface ClipboardChannelSummary {
  fromDesktop: ChannelState | (string & {});
  /** Largest transfer the token allows, bytes (with a clipboard grant). */
  maxBytes?: number | null | undefined;
  toDesktop: ChannelState | (string & {});
}

/** Converts `ClipboardChannelSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const ClipboardChannelSummarySerializer = {
  parse(json: any, path = "$"): ClipboardChannelSummary {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["from_desktop", "max_bytes", "to_desktop"]),
      fromDesktop: ChannelStateSerializer.parse(
        json["from_desktop"],
        decodePath(path, "from_desktop")
      ),
      maxBytes:
        json["max_bytes"] != null
          ? decodeInteger(json["max_bytes"], path, "max_bytes")
          : json["max_bytes"],
      toDesktop: ChannelStateSerializer.parse(
        json["to_desktop"],
        decodePath(path, "to_desktop")
      ),
    };
  },

  serialize(value: ClipboardChannelSummary): any {
    return {
      ...extraProperties(value, ["fromDesktop", "maxBytes", "toDesktop"]),
      from_desktop: ChannelStateSerializer.serialize(value.fromDesktop),
      max_bytes: value.maxBytes,
      to_desktop: ChannelStateSerializer.serialize(value.toDesktop),
    };
  },
};
