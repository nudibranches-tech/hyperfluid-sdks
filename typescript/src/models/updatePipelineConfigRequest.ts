// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type UpdatePipelineConfigRequestConnectorIngestVariant,
  UpdatePipelineConfigRequestConnectorIngestVariantSerializer,
} from "./updatePipelineConfigRequestConnectorIngestVariant.js";
import {
  type UpdatePipelineConfigRequestContextEnricherVariant,
  UpdatePipelineConfigRequestContextEnricherVariantSerializer,
} from "./updatePipelineConfigRequestContextEnricherVariant.js";
import {
  type UpdatePipelineConfigRequestDecisionScanVariant,
  UpdatePipelineConfigRequestDecisionScanVariantSerializer,
} from "./updatePipelineConfigRequestDecisionScanVariant.js";
import {
  type UpdatePipelineConfigRequestFileSorterVariant,
  UpdatePipelineConfigRequestFileSorterVariantSerializer,
} from "./updatePipelineConfigRequestFileSorterVariant.js";
import {
  type UpdatePipelineConfigRequestGDriveVariant,
  UpdatePipelineConfigRequestGDriveVariantSerializer,
} from "./updatePipelineConfigRequestGDriveVariant.js";
import {
  type UpdatePipelineConfigRequestInboundEmailVariant,
  UpdatePipelineConfigRequestInboundEmailVariantSerializer,
} from "./updatePipelineConfigRequestInboundEmailVariant.js";
import {
  type UpdatePipelineConfigRequestOpenDataVariant,
  UpdatePipelineConfigRequestOpenDataVariantSerializer,
} from "./updatePipelineConfigRequestOpenDataVariant.js";
import {
  type UpdatePipelineConfigRequestPageSplitterVariant,
  UpdatePipelineConfigRequestPageSplitterVariantSerializer,
} from "./updatePipelineConfigRequestPageSplitterVariant.js";
import {
  type UpdatePipelineConfigRequestS3CopyVariant,
  UpdatePipelineConfigRequestS3CopyVariantSerializer,
} from "./updatePipelineConfigRequestS3CopyVariant.js";
import {
  type UpdatePipelineConfigRequestScheduleVariant,
  UpdatePipelineConfigRequestScheduleVariantSerializer,
} from "./updatePipelineConfigRequestScheduleVariant.js";
import {
  type UpdatePipelineConfigRequestSharePointVariant,
  UpdatePipelineConfigRequestSharePointVariantSerializer,
} from "./updatePipelineConfigRequestSharePointVariant.js";
import {
  type UpdatePipelineConfigRequestTrinoVariant,
  UpdatePipelineConfigRequestTrinoVariantSerializer,
} from "./updatePipelineConfigRequestTrinoVariant.js";

export interface UpdatePipelineConfigRequestSharePoint
  extends UpdatePipelineConfigRequestSharePointVariant {
  type: "share_point";
}
export interface UpdatePipelineConfigRequestGDrive
  extends UpdatePipelineConfigRequestGDriveVariant {
  type: "g_drive";
}
export interface UpdatePipelineConfigRequestTrino
  extends UpdatePipelineConfigRequestTrinoVariant {
  type: "trino";
}
export interface UpdatePipelineConfigRequestFileSorter
  extends UpdatePipelineConfigRequestFileSorterVariant {
  type: "file_sorter";
}
export interface UpdatePipelineConfigRequestS3Copy
  extends UpdatePipelineConfigRequestS3CopyVariant {
  type: "s3_copy";
}
export interface UpdatePipelineConfigRequestPageSplitter
  extends UpdatePipelineConfigRequestPageSplitterVariant {
  type: "page_splitter";
}
export interface UpdatePipelineConfigRequestContextEnricher
  extends UpdatePipelineConfigRequestContextEnricherVariant {
  type: "context_enricher";
}
export interface UpdatePipelineConfigRequestDecisionScan
  extends UpdatePipelineConfigRequestDecisionScanVariant {
  type: "decision_scan";
}
export interface UpdatePipelineConfigRequestInboundEmail
  extends UpdatePipelineConfigRequestInboundEmailVariant {
  type: "inbound_email";
}
export interface UpdatePipelineConfigRequestOpenData
  extends UpdatePipelineConfigRequestOpenDataVariant {
  type: "open_data";
}
export interface UpdatePipelineConfigRequestConnectorIngest
  extends UpdatePipelineConfigRequestConnectorIngestVariant {
  type: "connector_ingest";
}
export interface UpdatePipelineConfigRequestSchedule
  extends UpdatePipelineConfigRequestScheduleVariant {
  type: "schedule";
}

/**
 * Discriminated union for pipeline *config update* requests: one variant per
 * pipeline shape, plus `schedule` for the edit every pipeline accepts.
 *
 * A body states the settings the pipeline should end up with, not a patch.
 * The exceptions are credentials (left blank, a stored one is kept) and
 * `schedule` (omitted, the current one is kept). Name and environment never
 * change, nor does the one-off/recurring kind of the schedule.
 */
export type UpdatePipelineConfigRequest =
  | UpdatePipelineConfigRequestSharePoint
  | UpdatePipelineConfigRequestGDrive
  | UpdatePipelineConfigRequestTrino
  | UpdatePipelineConfigRequestFileSorter
  | UpdatePipelineConfigRequestS3Copy
  | UpdatePipelineConfigRequestPageSplitter
  | UpdatePipelineConfigRequestContextEnricher
  | UpdatePipelineConfigRequestDecisionScan
  | UpdatePipelineConfigRequestInboundEmail
  | UpdatePipelineConfigRequestOpenData
  | UpdatePipelineConfigRequestConnectorIngest
  | UpdatePipelineConfigRequestSchedule;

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
      case "trino":
        return {
          ...UpdatePipelineConfigRequestTrinoVariantSerializer.parse(json, path),
          type: "trino",
        };
      case "file_sorter":
        return {
          ...UpdatePipelineConfigRequestFileSorterVariantSerializer.parse(json, path),
          type: "file_sorter",
        };
      case "s3_copy":
        return {
          ...UpdatePipelineConfigRequestS3CopyVariantSerializer.parse(json, path),
          type: "s3_copy",
        };
      case "page_splitter":
        return {
          ...UpdatePipelineConfigRequestPageSplitterVariantSerializer.parse(json, path),
          type: "page_splitter",
        };
      case "context_enricher":
        return {
          ...UpdatePipelineConfigRequestContextEnricherVariantSerializer.parse(
            json,
            path
          ),
          type: "context_enricher",
        };
      case "decision_scan":
        return {
          ...UpdatePipelineConfigRequestDecisionScanVariantSerializer.parse(json, path),
          type: "decision_scan",
        };
      case "inbound_email":
        return {
          ...UpdatePipelineConfigRequestInboundEmailVariantSerializer.parse(json, path),
          type: "inbound_email",
        };
      case "open_data":
        return {
          ...UpdatePipelineConfigRequestOpenDataVariantSerializer.parse(json, path),
          type: "open_data",
        };
      case "connector_ingest":
        return {
          ...UpdatePipelineConfigRequestConnectorIngestVariantSerializer.parse(
            json,
            path
          ),
          type: "connector_ingest",
        };
      case "schedule":
        return {
          ...UpdatePipelineConfigRequestScheduleVariantSerializer.parse(json, path),
          type: "schedule",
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
      case "trino":
        return {
          ...UpdatePipelineConfigRequestTrinoVariantSerializer.serialize(value),
          type: "trino",
        };
      case "file_sorter":
        return {
          ...UpdatePipelineConfigRequestFileSorterVariantSerializer.serialize(value),
          type: "file_sorter",
        };
      case "s3_copy":
        return {
          ...UpdatePipelineConfigRequestS3CopyVariantSerializer.serialize(value),
          type: "s3_copy",
        };
      case "page_splitter":
        return {
          ...UpdatePipelineConfigRequestPageSplitterVariantSerializer.serialize(value),
          type: "page_splitter",
        };
      case "context_enricher":
        return {
          ...UpdatePipelineConfigRequestContextEnricherVariantSerializer.serialize(value),
          type: "context_enricher",
        };
      case "decision_scan":
        return {
          ...UpdatePipelineConfigRequestDecisionScanVariantSerializer.serialize(value),
          type: "decision_scan",
        };
      case "inbound_email":
        return {
          ...UpdatePipelineConfigRequestInboundEmailVariantSerializer.serialize(value),
          type: "inbound_email",
        };
      case "open_data":
        return {
          ...UpdatePipelineConfigRequestOpenDataVariantSerializer.serialize(value),
          type: "open_data",
        };
      case "connector_ingest":
        return {
          ...UpdatePipelineConfigRequestConnectorIngestVariantSerializer.serialize(value),
          type: "connector_ingest",
        };
      case "schedule":
        return {
          ...UpdatePipelineConfigRequestScheduleVariantSerializer.serialize(value),
          type: "schedule",
        };
      default:
        return value;
    }
  },
};
