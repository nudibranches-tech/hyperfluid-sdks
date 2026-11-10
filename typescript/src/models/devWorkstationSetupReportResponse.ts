// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type SetupOutcome, SetupOutcomeSerializer } from "./setupOutcome.js";

export interface DevWorkstationSetupReportResponse {
  /** Exit code parsed from the failure marker, when the run failed. */
  exitCode?: number | null | undefined;
  /** RFC3339 timestamp of the run's completion/failure marker. */
  finishedAt?: string | null | undefined;
  /** The raw marker line the verdict was derived from. */
  message?: string | null | undefined;
  outcome: SetupOutcome | (string & {});
  outputTruncated: boolean;
  /**
   * The script's own output for the reported run, oldest first, with the
   * log prefix stripped. Capped; `output_truncated` says whether lines were
   * dropped.
   */
  scriptOutput: string[];
  /** RFC3339 timestamp of the run's start marker. */
  startedAt?: string | null | undefined;
}

/** Converts `DevWorkstationSetupReportResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const DevWorkstationSetupReportResponseSerializer = {
  parse(json: any, path = "$"): DevWorkstationSetupReportResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "exit_code",
        "finished_at",
        "message",
        "outcome",
        "output_truncated",
        "script_output",
        "started_at",
      ]),
      exitCode:
        json["exit_code"] != null
          ? decodeInteger(json["exit_code"], path, "exit_code")
          : json["exit_code"],
      finishedAt:
        json["finished_at"] != null
          ? decodeString(json["finished_at"], path, "finished_at")
          : json["finished_at"],
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      outcome: SetupOutcomeSerializer.parse(json["outcome"], decodePath(path, "outcome")),
      outputTruncated: decodeBoolean(json["output_truncated"], path, "output_truncated"),
      scriptOutput: decodeList(
        json["script_output"],
        path,
        "script_output",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      startedAt:
        json["started_at"] != null
          ? decodeString(json["started_at"], path, "started_at")
          : json["started_at"],
    };
  },

  serialize(value: DevWorkstationSetupReportResponse): any {
    return {
      ...extraProperties(value, [
        "exitCode",
        "finishedAt",
        "message",
        "outcome",
        "outputTruncated",
        "scriptOutput",
        "startedAt",
      ]),
      exit_code: value.exitCode,
      finished_at: value.finishedAt,
      message: value.message,
      outcome: SetupOutcomeSerializer.serialize(value.outcome),
      output_truncated: value.outputTruncated,
      script_output: value.scriptOutput,
      started_at: value.startedAt,
    };
  },
};
