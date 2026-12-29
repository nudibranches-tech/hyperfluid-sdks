// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type ChannelRight, ChannelRightSerializer } from "./channelRight.js";
/**
 * What a session of the organization can get from layers 1 to 3 (each
 * desktop and its host may narrow it further).
 */
export interface EffectiveChannelsView {
  /** Largest clipboard transfer, bytes. */
  clipboardMaxBytes: number;
  /**
   * The extensions a file transfer accepts; absent: any. The shared folder
   * has no type limit.
   */
  fileExtensions?: string[] | null | undefined;
  /**
   * Largest file of a file transfer, bytes. The shared folder has no size
   * limit.
   */
  fileMaxBytes: number;
  rights: (ChannelRight | (string & {}))[];
}

/** Converts `EffectiveChannelsView` values from (`parse`) and to (`serialize`) their JSON form. */
export const EffectiveChannelsViewSerializer = {
  parse(json: any, path = "$"): EffectiveChannelsView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "clipboard_max_bytes",
        "file_extensions",
        "file_max_bytes",
        "rights",
      ]),
      clipboardMaxBytes: decodeInteger(
        json["clipboard_max_bytes"],
        path,
        "clipboard_max_bytes"
      ),
      fileExtensions:
        json["file_extensions"] != null
          ? decodeList(
              json["file_extensions"],
              path,
              "file_extensions",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["file_extensions"],
      fileMaxBytes: decodeInteger(json["file_max_bytes"], path, "file_max_bytes"),
      rights: decodeList(
        json["rights"],
        path,
        "rights",
        (item: any, p: string, i: number) =>
          ChannelRightSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: EffectiveChannelsView): any {
    return {
      ...extraProperties(value, [
        "clipboardMaxBytes",
        "fileExtensions",
        "fileMaxBytes",
        "rights",
      ]),
      clipboard_max_bytes: value.clipboardMaxBytes,
      file_extensions: value.fileExtensions,
      file_max_bytes: value.fileMaxBytes,
      rights: value.rights.map((item: any) => ChannelRightSerializer.serialize(item)),
    };
  },
};
