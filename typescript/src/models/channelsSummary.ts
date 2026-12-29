// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import {
  type AudioChannelSummary,
  AudioChannelSummarySerializer,
} from "./audioChannelSummary.js";
import {
  type ClipboardChannelSummary,
  ClipboardChannelSummarySerializer,
} from "./clipboardChannelSummary.js";
import {
  type DisplayChannelSummary,
  DisplayChannelSummarySerializer,
} from "./displayChannelSummary.js";
import {
  type DriveChannelSummary,
  DriveChannelSummarySerializer,
} from "./driveChannelSummary.js";
import {
  type FileChannelSummary,
  FileChannelSummarySerializer,
} from "./fileChannelSummary.js";
/**
 * What a session may do with each channel, and why not:
 * the viewer shows a control only for `allowed`, and says why otherwise.
 */
export interface ChannelsSummary {
  audio: AudioChannelSummary;
  clipboard: ClipboardChannelSummary;
  display: DisplayChannelSummary;
  drive: DriveChannelSummary;
  file: FileChannelSummary;
}

/** Converts `ChannelsSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const ChannelsSummarySerializer = {
  parse(json: any, path = "$"): ChannelsSummary {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["audio", "clipboard", "display", "drive", "file"]),
      audio: AudioChannelSummarySerializer.parse(
        json["audio"],
        decodePath(path, "audio")
      ),
      clipboard: ClipboardChannelSummarySerializer.parse(
        json["clipboard"],
        decodePath(path, "clipboard")
      ),
      display: DisplayChannelSummarySerializer.parse(
        json["display"],
        decodePath(path, "display")
      ),
      drive: DriveChannelSummarySerializer.parse(
        json["drive"],
        decodePath(path, "drive")
      ),
      file: FileChannelSummarySerializer.parse(json["file"], decodePath(path, "file")),
    };
  },

  serialize(value: ChannelsSummary): any {
    return {
      ...extraProperties(value, ["audio", "clipboard", "display", "drive", "file"]),
      audio: AudioChannelSummarySerializer.serialize(value.audio),
      clipboard: ClipboardChannelSummarySerializer.serialize(value.clipboard),
      display: DisplayChannelSummarySerializer.serialize(value.display),
      drive: DriveChannelSummarySerializer.serialize(value.drive),
      file: FileChannelSummarySerializer.serialize(value.file),
    };
  },
};
