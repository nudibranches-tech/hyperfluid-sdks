// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type UpdatePipelineConfigRequestGDriveVariant,
  UpdatePipelineConfigRequestGDriveVariantSerializer,
} from "./updatePipelineConfigRequestGDriveVariant.js";
import {
  type UpdatePipelineConfigRequestSharePointVariant,
  UpdatePipelineConfigRequestSharePointVariantSerializer,
} from "./updatePipelineConfigRequestSharePointVariant.js";

export interface UpdatePipelineConfigRequestSharePoint
  extends UpdatePipelineConfigRequestSharePointVariant {
  type: "share_point";
}
export interface UpdatePipelineConfigRequestGDrive
  extends UpdatePipelineConfigRequestGDriveVariant {
  type: "g_drive";
}

/**
 * Discriminated union for pipeline *config update* requests.
 *
 * Deliberately not every [`CreatePipelineRequestV2`] variant: it only grows a
 * case once an editor for that pipeline type exists, so the exhaustive
 * `match` this type's methods use can never silently no-op a variant nobody
 * wired up yet. SharePoint and GDrive are the same pipeline shape with a
 * different source (see the doc comment on `create_sharepoint_pipeline_crd`),
 * so they arrived together; other pipeline types stay editable only through
 * [`UpdatePipelineRequest`]'s `suspend`/`max_duration_minutes` until they get
 * their own editor.
 */
export type UpdatePipelineConfigRequest =
  | UpdatePipelineConfigRequestSharePoint
  | UpdatePipelineConfigRequestGDrive;

/** Converts `UpdatePipelineConfigRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdatePipelineConfigRequestSerializer = {
  parse(json: any, path = "$"): UpdatePipelineConfigRequest {
    decodeObject(json, path);
    switch (json["type"]) {
      case "share_point":
        return {
          ...UpdatePipelineConfigRequestSharePointVariantSerializer.parse(json, path),
          type: "share_point",
        };
      case "g_drive":
        return {
          ...UpdatePipelineConfigRequestGDriveVariantSerializer.parse(json, path),
          type: "g_drive",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: UpdatePipelineConfigRequest): any {
    switch (value.type) {
      case "share_point":
        return {
          ...UpdatePipelineConfigRequestSharePointVariantSerializer.serialize(value),
          type: "share_point",
        };
      case "g_drive":
        return {
          ...UpdatePipelineConfigRequestGDriveVariantSerializer.serialize(value),
          type: "g_drive",
        };
      default:
        return value;
    }
  },
};
