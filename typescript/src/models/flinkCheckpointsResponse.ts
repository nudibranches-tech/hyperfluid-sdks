// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type FlinkCheckpointCountsDto,
  FlinkCheckpointCountsDtoSerializer,
} from "./flinkCheckpointCountsDto.js";
import {
  type FlinkCheckpointDto,
  FlinkCheckpointDtoSerializer,
} from "./flinkCheckpointDto.js";

export interface FlinkCheckpointsResponse {
  counts: FlinkCheckpointCountsDto;
  /** Flink's own history, most recent first, at most 50 entries. */
  history: FlinkCheckpointDto[];
  latestCompleted?: FlinkCheckpointDto | null | undefined;
  latestFailed?: FlinkCheckpointDto | null | undefined;
  latestSavepoint?: FlinkCheckpointDto | null | undefined;
}

/** Converts `FlinkCheckpointsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlinkCheckpointsResponseSerializer = {
  parse(json: any, path = "$"): FlinkCheckpointsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "counts",
        "history",
        "latest_completed",
        "latest_failed",
        "latest_savepoint",
      ]),
      counts: FlinkCheckpointCountsDtoSerializer.parse(
        json["counts"],
        decodePath(path, "counts")
      ),
      history: decodeList(
        json["history"],
        path,
        "history",
        (item: any, p: string, i: number) =>
          FlinkCheckpointDtoSerializer.parse(item, decodePath(p, i))
      ),
      latestCompleted:
        json["latest_completed"] != null
          ? FlinkCheckpointDtoSerializer.parse(
              json["latest_completed"],
              decodePath(path, "latest_completed")
            )
          : json["latest_completed"],
      latestFailed:
        json["latest_failed"] != null
          ? FlinkCheckpointDtoSerializer.parse(
              json["latest_failed"],
              decodePath(path, "latest_failed")
            )
          : json["latest_failed"],
      latestSavepoint:
        json["latest_savepoint"] != null
          ? FlinkCheckpointDtoSerializer.parse(
              json["latest_savepoint"],
              decodePath(path, "latest_savepoint")
            )
          : json["latest_savepoint"],
    };
  },

  serialize(value: FlinkCheckpointsResponse): any {
    return {
      ...extraProperties(value, [
        "counts",
        "history",
        "latestCompleted",
        "latestFailed",
        "latestSavepoint",
      ]),
      counts: FlinkCheckpointCountsDtoSerializer.serialize(value.counts),
      history: value.history.map((item: any) =>
        FlinkCheckpointDtoSerializer.serialize(item)
      ),
      latest_completed:
        value.latestCompleted != null
          ? FlinkCheckpointDtoSerializer.serialize(value.latestCompleted)
          : value.latestCompleted,
      latest_failed:
        value.latestFailed != null
          ? FlinkCheckpointDtoSerializer.serialize(value.latestFailed)
          : value.latestFailed,
      latest_savepoint:
        value.latestSavepoint != null
          ? FlinkCheckpointDtoSerializer.serialize(value.latestSavepoint)
          : value.latestSavepoint,
    };
  },
};
