// this file is @generated
import { extraProperties } from "../json.js";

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
  parse(json: any): LogEntryDto {
    return {
      ...extraProperties(json, [
        "container",
        "message",
        "namespace",
        "pod",
        "stream",
        "ts",
      ]),
      container: json["container"],
      message: json["message"],
      namespace: json["namespace"],
      pod: json["pod"],
      stream: json["stream"],
      ts: json["ts"],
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
