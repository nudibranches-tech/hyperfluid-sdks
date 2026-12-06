// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodeString } from "../decode.js";
/** One log line the user selected. */
export interface SelectedLogLine {
  container?: string | null | undefined;
  message: string;
  pod?: string | null | undefined;
  stream?: string | null | undefined;
  ts: Date;
}

/** Converts `SelectedLogLine` values from (`parse`) and to (`serialize`) their JSON form. */
export const SelectedLogLineSerializer = {
  parse(json: any, path = "$"): SelectedLogLine {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["container", "message", "pod", "stream", "ts"]),
      container:
        json["container"] != null
          ? decodeString(json["container"], path, "container")
          : json["container"],
      message: decodeString(json["message"], path, "message"),
      pod: json["pod"] != null ? decodeString(json["pod"], path, "pod") : json["pod"],
      stream:
        json["stream"] != null
          ? decodeString(json["stream"], path, "stream")
          : json["stream"],
      ts: decodeDateTime(json["ts"], path, "ts"),
    };
  },

  serialize(value: SelectedLogLine): any {
    return {
      ...extraProperties(value, ["container", "message", "pod", "stream", "ts"]),
      container: value.container,
      message: value.message,
      pod: value.pod,
      stream: value.stream,
      ts: value.ts,
    };
  },
};
