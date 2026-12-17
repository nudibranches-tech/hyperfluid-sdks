// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type PipelineEditLimit,
  PipelineEditLimitSerializer,
} from "./pipelineEditLimit.js";
import {
  type PipelineEditScope,
  PipelineEditScopeSerializer,
} from "./pipelineEditScope.js";
import { type PipelineType, PipelineTypeSerializer } from "./pipelineType.js";
import {
  type UpdatePipelineConfigRequest,
  UpdatePipelineConfigRequestSerializer,
} from "./updatePipelineConfigRequest.js";
/**
 * The settings of an existing pipeline, rebuilt from its stored definition
 * for an edit form. Credentials come back as secret references only: a key
 * stored inline is never returned, its field is listed in
 * `literal_credentials` instead and an edit that leaves it blank keeps it.
 */
export interface PipelineEditableConfig {
  config: UpdatePipelineConfigRequest;
  limit?: (PipelineEditLimit | (string & {})) | null | undefined;
  /**
   * Dotted paths of the credentials stored inline, e.g.
   * `classification.api_key`.
   */
  literalCredentials: string[];
  maxDurationMinutes?: number | null | undefined;
  name: string;
  pipelineId: string;
  pipelineType: PipelineType | (string & {});
  /** Current cron expression or `"one_off"`. */
  schedule: string;
  scope: PipelineEditScope | (string & {});
}

/** Converts `PipelineEditableConfig` values from (`parse`) and to (`serialize`) their JSON form. */
export const PipelineEditableConfigSerializer = {
  parse(json: any, path = "$"): PipelineEditableConfig {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "config",
        "limit",
        "literal_credentials",
        "max_duration_minutes",
        "name",
        "pipeline_id",
        "pipeline_type",
        "schedule",
        "scope",
      ]),
      config: UpdatePipelineConfigRequestSerializer.parse(
        json["config"],
        decodePath(path, "config")
      ),
      limit:
        json["limit"] != null
          ? PipelineEditLimitSerializer.parse(json["limit"], decodePath(path, "limit"))
          : json["limit"],
      literalCredentials: decodeList(
        json["literal_credentials"],
        path,
        "literal_credentials",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      maxDurationMinutes:
        json["max_duration_minutes"] != null
          ? decodeInteger(json["max_duration_minutes"], path, "max_duration_minutes")
          : json["max_duration_minutes"],
      name: decodeString(json["name"], path, "name"),
      pipelineId: decodeString(json["pipeline_id"], path, "pipeline_id"),
      pipelineType: PipelineTypeSerializer.parse(
        json["pipeline_type"],
        decodePath(path, "pipeline_type")
      ),
      schedule: decodeString(json["schedule"], path, "schedule"),
      scope: PipelineEditScopeSerializer.parse(json["scope"], decodePath(path, "scope")),
    };
  },

  serialize(value: PipelineEditableConfig): any {
    return {
      ...extraProperties(value, [
        "config",
        "limit",
        "literalCredentials",
        "maxDurationMinutes",
        "name",
        "pipelineId",
        "pipelineType",
        "schedule",
        "scope",
      ]),
      config: UpdatePipelineConfigRequestSerializer.serialize(value.config),
      limit:
        value.limit != null
          ? PipelineEditLimitSerializer.serialize(value.limit)
          : value.limit,
      literal_credentials: value.literalCredentials,
      max_duration_minutes: value.maxDurationMinutes,
      name: value.name,
      pipeline_id: value.pipelineId,
      pipeline_type: PipelineTypeSerializer.serialize(value.pipelineType),
      schedule: value.schedule,
      scope: PipelineEditScopeSerializer.serialize(value.scope),
    };
  },
};
