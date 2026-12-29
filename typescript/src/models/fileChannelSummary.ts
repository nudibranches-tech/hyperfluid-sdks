// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type ChannelState, ChannelStateSerializer } from "./channelState.js";
/** File transfer part of the summary. */
export interface FileChannelSummary {
  /** Allowed extensions; absent: any. */
  extensions?: string[] | null | undefined;
  fromDesktop: ChannelState | (string & {});
  /**
   * Largest file the token allows a file transfer, bytes (with a file
   * grant). The shared folder has no size or type limit.
   */
  maxBytes?: number | null | undefined;
  toDesktop: ChannelState | (string & {});
}

/** Converts `FileChannelSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const FileChannelSummarySerializer = {
  parse(json: any, path = "$"): FileChannelSummary {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["extensions", "from_desktop", "max_bytes", "to_desktop"]),
      extensions:
        json["extensions"] != null
          ? decodeList(
              json["extensions"],
              path,
              "extensions",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["extensions"],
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

  serialize(value: FileChannelSummary): any {
    return {
      ...extraProperties(value, ["extensions", "fromDesktop", "maxBytes", "toDesktop"]),
      extensions: value.extensions,
      from_desktop: ChannelStateSerializer.serialize(value.fromDesktop),
      max_bytes: value.maxBytes,
      to_desktop: ChannelStateSerializer.serialize(value.toDesktop),
    };
  },
};
