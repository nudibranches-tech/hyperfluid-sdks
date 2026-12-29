// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type ChannelFamilyCeiling,
  ChannelFamilyCeilingSerializer,
} from "./channelFamilyCeiling.js";
/** What the organization may allow at most (layers 1 and 2). */
export interface ChannelCeilingView {
  /** Largest clipboard limit the organization may set, bytes. */
  clipboardMaxBytes: number;
  families: ChannelFamilyCeiling[];
  /**
   * Largest file limit the organization may set, bytes. File transfer only:
   * the shared folder has no size limit.
   */
  fileMaxBytes: number;
}

/** Converts `ChannelCeilingView` values from (`parse`) and to (`serialize`) their JSON form. */
export const ChannelCeilingViewSerializer = {
  parse(json: any, path = "$"): ChannelCeilingView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["clipboard_max_bytes", "families", "file_max_bytes"]),
      clipboardMaxBytes: decodeInteger(
        json["clipboard_max_bytes"],
        path,
        "clipboard_max_bytes"
      ),
      families: decodeList(
        json["families"],
        path,
        "families",
        (item: any, p: string, i: number) =>
          ChannelFamilyCeilingSerializer.parse(item, decodePath(p, i))
      ),
      fileMaxBytes: decodeInteger(json["file_max_bytes"], path, "file_max_bytes"),
    };
  },

  serialize(value: ChannelCeilingView): any {
    return {
      ...extraProperties(value, ["clipboardMaxBytes", "families", "fileMaxBytes"]),
      clipboard_max_bytes: value.clipboardMaxBytes,
      families: value.families.map((item: any) =>
        ChannelFamilyCeilingSerializer.serialize(item)
      ),
      file_max_bytes: value.fileMaxBytes,
    };
  },
};
