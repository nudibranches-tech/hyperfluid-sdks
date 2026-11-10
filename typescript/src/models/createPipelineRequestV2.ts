// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type CreatePipelineRequestV2ContextEnricherVariant,
  CreatePipelineRequestV2ContextEnricherVariantSerializer,
} from "./createPipelineRequestV2ContextEnricherVariant.js";
import {
  type CreatePipelineRequestV2CopyVariant,
  CreatePipelineRequestV2CopyVariantSerializer,
} from "./createPipelineRequestV2CopyVariant.js";
import {
  type CreatePipelineRequestV2DecisionScanVariant,
  CreatePipelineRequestV2DecisionScanVariantSerializer,
} from "./createPipelineRequestV2DecisionScanVariant.js";
import {
  type CreatePipelineRequestV2FileRouterVariant,
  CreatePipelineRequestV2FileRouterVariantSerializer,
} from "./createPipelineRequestV2FileRouterVariant.js";
import {
  type CreatePipelineRequestV2FileSorterVariant,
  CreatePipelineRequestV2FileSorterVariantSerializer,
} from "./createPipelineRequestV2FileSorterVariant.js";
import {
  type CreatePipelineRequestV2gDriveVariant,
  CreatePipelineRequestV2gDriveVariantSerializer,
} from "./createPipelineRequestV2gDriveVariant.js";
import {
  type CreatePipelineRequestV2InboundEmailVariant,
  CreatePipelineRequestV2InboundEmailVariantSerializer,
} from "./createPipelineRequestV2InboundEmailVariant.js";
import {
  type CreatePipelineRequestV2OpenDataVariant,
  CreatePipelineRequestV2OpenDataVariantSerializer,
} from "./createPipelineRequestV2OpenDataVariant.js";
import {
  type CreatePipelineRequestV2PageSplitterVariant,
  CreatePipelineRequestV2PageSplitterVariantSerializer,
} from "./createPipelineRequestV2PageSplitterVariant.js";
import {
  type CreatePipelineRequestV2s3CopyVariant,
  CreatePipelineRequestV2s3CopyVariantSerializer,
} from "./createPipelineRequestV2s3CopyVariant.js";
import {
  type CreatePipelineRequestV2SharePointVariant,
  CreatePipelineRequestV2SharePointVariantSerializer,
} from "./createPipelineRequestV2SharePointVariant.js";
import {
  type CreatePipelineRequestV2TrinoVariant,
  CreatePipelineRequestV2TrinoVariantSerializer,
} from "./createPipelineRequestV2TrinoVariant.js";

export interface CreatePipelineRequestV2FileSorter
  extends CreatePipelineRequestV2FileSorterVariant {
  type: "file_sorter";
}
export interface CreatePipelineRequestV2Trino
  extends CreatePipelineRequestV2TrinoVariant {
  type: "trino";
}
export interface CreatePipelineRequestV2FileRouter
  extends CreatePipelineRequestV2FileRouterVariant {
  type: "file_router";
}
export interface CreatePipelineRequestV2Copy extends CreatePipelineRequestV2CopyVariant {
  type: "copy";
}
export interface CreatePipelineRequestV2S3Copy
  extends CreatePipelineRequestV2s3CopyVariant {
  type: "s3_copy";
}
export interface CreatePipelineRequestV2PageSplitter
  extends CreatePipelineRequestV2PageSplitterVariant {
  type: "page_splitter";
}
export interface CreatePipelineRequestV2ContextEnricher
  extends CreatePipelineRequestV2ContextEnricherVariant {
  type: "context_enricher";
}
export interface CreatePipelineRequestV2GDrive
  extends CreatePipelineRequestV2gDriveVariant {
  type: "g_drive";
}
export interface CreatePipelineRequestV2InboundEmail
  extends CreatePipelineRequestV2InboundEmailVariant {
  type: "inbound_email";
}
export interface CreatePipelineRequestV2OpenData
  extends CreatePipelineRequestV2OpenDataVariant {
  type: "open_data";
}
export interface CreatePipelineRequestV2SharePoint
  extends CreatePipelineRequestV2SharePointVariant {
  type: "share_point";
}
export interface CreatePipelineRequestV2DecisionScan
  extends CreatePipelineRequestV2DecisionScanVariant {
  type: "decision_scan";
}

/** Discriminated union for pipeline creation requests */
export type CreatePipelineRequestV2 =
  | CreatePipelineRequestV2FileSorter
  | CreatePipelineRequestV2Trino
  | CreatePipelineRequestV2FileRouter
  | CreatePipelineRequestV2Copy
  | CreatePipelineRequestV2S3Copy
  | CreatePipelineRequestV2PageSplitter
  | CreatePipelineRequestV2ContextEnricher
  | CreatePipelineRequestV2GDrive
  | CreatePipelineRequestV2InboundEmail
  | CreatePipelineRequestV2OpenData
  | CreatePipelineRequestV2SharePoint
  | CreatePipelineRequestV2DecisionScan;

/** Converts `CreatePipelineRequestV2` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreatePipelineRequestV2Serializer = {
  parse(json: any, path = "$"): CreatePipelineRequestV2 {
    decodeObject(json, path);
    switch (json["type"]) {
      case "file_sorter":
        return {
          ...CreatePipelineRequestV2FileSorterVariantSerializer.parse(json, path),
          type: "file_sorter",
        };
      case "trino":
        return {
          ...CreatePipelineRequestV2TrinoVariantSerializer.parse(json, path),
          type: "trino",
        };
      case "file_router":
        return {
          ...CreatePipelineRequestV2FileRouterVariantSerializer.parse(json, path),
          type: "file_router",
        };
      case "copy":
        return {
          ...CreatePipelineRequestV2CopyVariantSerializer.parse(json, path),
          type: "copy",
        };
      case "s3_copy":
        return {
          ...CreatePipelineRequestV2s3CopyVariantSerializer.parse(json, path),
          type: "s3_copy",
        };
      case "page_splitter":
        return {
          ...CreatePipelineRequestV2PageSplitterVariantSerializer.parse(json, path),
          type: "page_splitter",
        };
      case "context_enricher":
        return {
          ...CreatePipelineRequestV2ContextEnricherVariantSerializer.parse(json, path),
          type: "context_enricher",
        };
      case "g_drive":
        return {
          ...CreatePipelineRequestV2gDriveVariantSerializer.parse(json, path),
          type: "g_drive",
        };
      case "inbound_email":
        return {
          ...CreatePipelineRequestV2InboundEmailVariantSerializer.parse(json, path),
          type: "inbound_email",
        };
      case "open_data":
        return {
          ...CreatePipelineRequestV2OpenDataVariantSerializer.parse(json, path),
          type: "open_data",
        };
      case "share_point":
        return {
          ...CreatePipelineRequestV2SharePointVariantSerializer.parse(json, path),
          type: "share_point",
        };
      case "decision_scan":
        return {
          ...CreatePipelineRequestV2DecisionScanVariantSerializer.parse(json, path),
          type: "decision_scan",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: CreatePipelineRequestV2): any {
    switch (value.type) {
      case "file_sorter":
        return {
          ...CreatePipelineRequestV2FileSorterVariantSerializer.serialize(value),
          type: "file_sorter",
        };
      case "trino":
        return {
          ...CreatePipelineRequestV2TrinoVariantSerializer.serialize(value),
          type: "trino",
        };
      case "file_router":
        return {
          ...CreatePipelineRequestV2FileRouterVariantSerializer.serialize(value),
          type: "file_router",
        };
      case "copy":
        return {
          ...CreatePipelineRequestV2CopyVariantSerializer.serialize(value),
          type: "copy",
        };
      case "s3_copy":
        return {
          ...CreatePipelineRequestV2s3CopyVariantSerializer.serialize(value),
          type: "s3_copy",
        };
      case "page_splitter":
        return {
          ...CreatePipelineRequestV2PageSplitterVariantSerializer.serialize(value),
          type: "page_splitter",
        };
      case "context_enricher":
        return {
          ...CreatePipelineRequestV2ContextEnricherVariantSerializer.serialize(value),
          type: "context_enricher",
        };
      case "g_drive":
        return {
          ...CreatePipelineRequestV2gDriveVariantSerializer.serialize(value),
          type: "g_drive",
        };
      case "inbound_email":
        return {
          ...CreatePipelineRequestV2InboundEmailVariantSerializer.serialize(value),
          type: "inbound_email",
        };
      case "open_data":
        return {
          ...CreatePipelineRequestV2OpenDataVariantSerializer.serialize(value),
          type: "open_data",
        };
      case "share_point":
        return {
          ...CreatePipelineRequestV2SharePointVariantSerializer.serialize(value),
          type: "share_point",
        };
      case "decision_scan":
        return {
          ...CreatePipelineRequestV2DecisionScanVariantSerializer.serialize(value),
          type: "decision_scan",
        };
      default:
        return value;
    }
  },
};
