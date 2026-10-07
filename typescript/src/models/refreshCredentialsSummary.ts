// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
/**
 * Summary returned by `PipelineCrdPublisher::refresh_pipeline_credentials`.
 * Lists which backing source (`legacy` per-DataDock Vault, `shared_rgw` per-Org
 * RGW) supplied creds for each S3 connection that was rewritten.
 */
export interface RefreshCredentialsSummary {
  pipelineId: string;
  refreshedAt: Date;
  /**
   * Backing source per refreshed S3 connection. Values are `"legacy"` or
   * `"shared_rgw"`. Duplicates are kept so callers can see one entry per
   * connection that was patched.
   */
  sources: string[];
}

/** Converts `RefreshCredentialsSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const RefreshCredentialsSummarySerializer = {
  parse(json: any): RefreshCredentialsSummary {
    return {
      ...extraProperties(json, ["pipeline_id", "refreshed_at", "sources"]),
      pipelineId: json["pipeline_id"],
      refreshedAt: parseDateTime(json["refreshed_at"]),
      sources: json["sources"],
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
