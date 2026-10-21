// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeList, decodeObject, decodeString } from "../decode.js";
/**
 * Summary returned by `PipelineCrdPublisher::refresh_pipeline_credentials`.
 * Lists which backing source supplied creds for each S3 connection that was
 * rewritten: always `s0`, the org's S3 gateway.
 */
export interface RefreshCredentialsSummary {
  pipelineId: string;
  refreshedAt: Date;
  /**
   * Backing source per refreshed S3 connection: `"s0"`. Duplicates are kept
   * so callers can see one entry per connection that was patched.
   */
  sources: string[];
}

/** Converts `RefreshCredentialsSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const RefreshCredentialsSummarySerializer = {
  parse(json: any, path = "$"): RefreshCredentialsSummary {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["pipeline_id", "refreshed_at", "sources"]),
      pipelineId: decodeString(json["pipeline_id"], path, "pipeline_id"),
      refreshedAt: decodeDateTime(json["refreshed_at"], path, "refreshed_at"),
      sources: decodeList(
        json["sources"],
        path,
        "sources",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
    };
  },

  serialize(value: RefreshCredentialsSummary): any {
    return {
      ...extraProperties(value, ["pipelineId", "refreshedAt", "sources"]),
      pipeline_id: value.pipelineId,
      refreshed_at: value.refreshedAt,
      sources: value.sources,
    };
  },
};
