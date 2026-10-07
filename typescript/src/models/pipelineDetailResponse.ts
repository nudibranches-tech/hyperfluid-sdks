// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
import {
  type PipelineDetailGroup,
  PipelineDetailGroupSerializer,
} from "./pipelineDetailGroup.js";

export interface PipelineDetailResponse {
  createdAt: Date;
  /**
   * The destination prefix applied to all files written to the destination bucket.
   * Used to construct the correct S3 browser path from a source-relative ref key.
   */
  destinationPrefix?: string | null | undefined;
  groups: PipelineDetailGroup[];
  /**
   * The harbor the pipeline belongs to; the pipeline runs in that harbor's
   * namespace.
   */
  harborId: string;
  id: string;
  name: string;
  /** Cron expression for scheduled pipelines, or "one_off" for one-time runs. */
  schedule: string;
  status: boolean;
  suspended: boolean;
  type: string;
}

/** Converts `PipelineDetailResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const PipelineDetailResponseSerializer = {
  parse(json: any): PipelineDetailResponse {
    return {
      ...extraProperties(json, [
        "created_at",
        "destination_prefix",
        "groups",
        "harbor_id",
        "id",
        "name",
        "schedule",
        "status",
        "suspended",
        "type",
      ]),
      createdAt: parseDateTime(json["created_at"]),
      destinationPrefix: json["destination_prefix"],
      groups: json["groups"].map((item: any) =>
        PipelineDetailGroupSerializer.parse(item)
      ),
      harborId: json["harbor_id"],
      id: json["id"],
      name: json["name"],
      schedule: json["schedule"],
      status: json["status"],
      suspended: json["suspended"],
      type: json["type"],
    };
  },

  serialize(value: PipelineDetailResponse): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "destinationPrefix",
        "groups",
        "harborId",
        "id",
        "name",
        "schedule",
        "status",
        "suspended",
        "type",
      ]),
      created_at: value.createdAt,
      destination_prefix: value.destinationPrefix,
      groups: value.groups.map((item: any) =>
        PipelineDetailGroupSerializer.serialize(item)
      ),
      harbor_id: value.harborId,
      id: value.id,
      name: value.name,
      schedule: value.schedule,
      status: value.status,
      suspended: value.suspended,
      type: value.type,
    };
  },
};
