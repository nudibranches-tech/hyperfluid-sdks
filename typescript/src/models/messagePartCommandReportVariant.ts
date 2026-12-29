// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** How a background command ended. */
export interface MessagePartCommandReportVariant {
  command: string;
  /** The `command_id` of the call that started it. */
  commandId: string;
  /** How long it ran, in milliseconds. */
  durationMs?: number | null | undefined;
  /** Its exit code; absent when it did not end by itself. */
  exitCode?: number | null | undefined;
  /** Id of the engine's message. */
  id?: string | null | undefined;
  kind: "command_report";
  /** What it printed, truncated like a tool's output. */
  output: string;
  /** completed | error | cancelled */
  status: string;
}

/** Converts `MessagePartCommandReportVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const MessagePartCommandReportVariantSerializer = {
  parse(json: any, path = "$"): MessagePartCommandReportVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "command",
        "command_id",
        "duration_ms",
        "exit_code",
        "id",
        "kind",
        "output",
        "status",
      ]),
      command: decodeString(json["command"], path, "command"),
      commandId: decodeString(json["command_id"], path, "command_id"),
      durationMs:
        json["duration_ms"] != null
          ? decodeInteger(json["duration_ms"], path, "duration_ms")
          : json["duration_ms"],
      exitCode:
        json["exit_code"] != null
          ? decodeInteger(json["exit_code"], path, "exit_code")
          : json["exit_code"],
      id: json["id"] != null ? decodeString(json["id"], path, "id") : json["id"],
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "command_report")
          : "command_report",
      output: decodeString(json["output"], path, "output"),
      status: decodeString(json["status"], path, "status"),
    };
  },

  serialize(value: MessagePartCommandReportVariant): any {
    return {
      ...extraProperties(value, [
        "command",
        "commandId",
        "durationMs",
        "exitCode",
        "id",
        "kind",
        "output",
        "status",
      ]),
      command: value.command,
      command_id: value.commandId,
      duration_ms: value.durationMs,
      exit_code: value.exitCode,
      id: value.id,
      kind: value.kind ?? "command_report",
      output: value.output,
      status: value.status,
    };
  },
};
