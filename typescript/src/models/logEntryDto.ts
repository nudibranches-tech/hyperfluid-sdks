// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface LogEntryDto {
  container?: string | null | undefined;
  message: string;
  namespace?: string | null | undefined;
  pod?: string | null | undefined;
  /** `stdout` | `stderr`. */
  stream?: string | null | undefined;
  /** RFC3339 timestamp. */
  ts: string;
}

/** Converts `LogEntryDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const LogEntryDtoSerializer = {
  parse(json: any, path = "$"): LogEntryDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "container",
        "message",
        "namespace",
        "pod",
        "stream",
        "ts",
      ]),
      container:
        json["container"] != null
          ? decodeString(json["container"], path, "container")
          : json["container"],
      message: decodeString(json["message"], path, "message"),
      namespace:
        json["namespace"] != null
          ? decodeString(json["namespace"], path, "namespace")
          : json["namespace"],
      pod: json["pod"] != null ? decodeString(json["pod"], path, "pod") : json["pod"],
      stream:
        json["stream"] != null
          ? decodeString(json["stream"], path, "stream")
          : json["stream"],
      ts: decodeString(json["ts"], path, "ts"),
    };
  },

  serialize(value: LogEntryDto): any {
    return {
      ...extraProperties(value, [
        "container",
        "message",
        "namespace",
        "pod",
        "stream",
        "ts",
      ]),
      container: value.container,
      message: value.message,
      namespace: value.namespace,
      pod: value.pod,
      stream: value.stream,
      ts: value.ts,
    };
  },
};
