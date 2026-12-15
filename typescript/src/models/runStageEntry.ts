// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath } from "../decode.js";
import { type RunStage, RunStageSerializer } from "./runStage.js";
import { type YggRunStatus, YggRunStatusSerializer } from "./yggRunStatus.js";
/**
 * One change of a run's status or stage, at its time. A run's stage lasts until the next entry
 * (or until the run ended); an entry with no stage is a wait (`queued`) or the end (`succeeded`,
 * `failed`…).
 */
export interface RunStageEntry {
  at: Date;
  stage?: (RunStage | (string & {})) | null | undefined;
  status: YggRunStatus | (string & {});
}

/** Converts `RunStageEntry` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunStageEntrySerializer = {
  parse(json: any, path = "$"): RunStageEntry {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["at", "stage", "status"]),
      at: decodeDateTime(json["at"], path, "at"),
      stage:
        json["stage"] != null
          ? RunStageSerializer.parse(json["stage"], decodePath(path, "stage"))
          : json["stage"],
      status: YggRunStatusSerializer.parse(json["status"], decodePath(path, "status")),
    };
  },

  serialize(value: RunStageEntry): any {
    return {
      ...extraProperties(value, ["at", "stage", "status"]),
      at: value.at,
      stage:
        value.stage != null ? RunStageSerializer.serialize(value.stage) : value.stage,
      status: YggRunStatusSerializer.serialize(value.status),
    };
  },
};
