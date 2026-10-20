// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type RefStatus, RefStatusSerializer } from "./refStatus.js";

export interface CountRefRequest {
  key?: string | null | undefined;
  locked?: boolean | null | undefined;
  pipelineId?: string | null | undefined;
  status?: RefStatus | null | undefined;
  updatedAtAfter?: Date | null | undefined;
  updatedAtBefore?: Date | null | undefined;
}

/** Converts `CountRefRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CountRefRequestSerializer = {
  parse(json: any, path = "$"): CountRefRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "key",
        "locked",
        "pipeline_id",
        "status",
        "updated_at_after",
        "updated_at_before",
      ]),
      key: json["key"] != null ? decodeString(json["key"], path, "key") : json["key"],
      locked:
        json["locked"] != null
          ? decodeBoolean(json["locked"], path, "locked")
          : json["locked"],
      pipelineId:
        json["pipeline_id"] != null
          ? decodeString(json["pipeline_id"], path, "pipeline_id")
          : json["pipeline_id"],
      status:
        json["status"] != null
          ? RefStatusSerializer.parse(json["status"], decodePath(path, "status"))
          : json["status"],
      updatedAtAfter:
        json["updated_at_after"] != null
          ? decodeDateTime(json["updated_at_after"], path, "updated_at_after")
          : json["updated_at_after"],
      updatedAtBefore:
        json["updated_at_before"] != null
          ? decodeDateTime(json["updated_at_before"], path, "updated_at_before")
          : json["updated_at_before"],
    };
  },

  serialize(value: CountRefRequest): any {
    return {
      ...extraProperties(value, [
        "key",
        "locked",
        "pipelineId",
        "status",
        "updatedAtAfter",
        "updatedAtBefore",
      ]),
      key: value.key,
      locked: value.locked,
      pipeline_id: value.pipelineId,
      status:
        value.status != null ? RefStatusSerializer.serialize(value.status) : value.status,
      updated_at_after: value.updatedAtAfter,
      updated_at_before: value.updatedAtBefore,
    };
  },
};
