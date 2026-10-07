// this file is @generated
import { extraProperties } from "../json.js";
import {
  type InboundEmailDestinationConfig,
  InboundEmailDestinationConfigSerializer,
} from "./inboundEmailDestinationConfig.js";
import {
  type InboundEmailExtractionConfig,
  InboundEmailExtractionConfigSerializer,
} from "./inboundEmailExtractionConfig.js";
import {
  type InboundEmailSecurityConfig,
  InboundEmailSecurityConfigSerializer,
} from "./inboundEmailSecurityConfig.js";
import {
  type InboundEmailSourceConfig,
  InboundEmailSourceConfigSerializer,
} from "./inboundEmailSourceConfig.js";
import { type PipelineMetadata, PipelineMetadataSerializer } from "./pipelineMetadata.js";
import { type SenderPattern, SenderPatternSerializer } from "./senderPattern.js";
/**
 * Inbound email pipeline request: extract attachments from incoming emails and land to S3.
 * Transport-agnostic — the `source` config determines how emails are received (IMAP, SMTP, etc.)
 */
export interface CreateInboundEmailPipelineRequest {
  /**
   * Optional allowlist of sender patterns. When non-empty, only emails whose
   * `From` address matches at least one pattern are processed; all others are
   * skipped and marked as seen without uploading attachments.
   */
  allowedSenders?: SenderPattern[] | undefined;
  destination: InboundEmailDestinationConfig;
  extraction?: InboundEmailExtractionConfig | null | undefined;
  pipeline: PipelineMetadata;
  security?: InboundEmailSecurityConfig | undefined;
  source: InboundEmailSourceConfig;
}

/** Converts `CreateInboundEmailPipelineRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateInboundEmailPipelineRequestSerializer = {
  parse(json: any): CreateInboundEmailPipelineRequest {
    return {
      ...extraProperties(json, [
        "allowed_senders",
        "destination",
        "extraction",
        "pipeline",
        "security",
        "source",
      ]),
      allowedSenders:
        json["allowed_senders"] != null
          ? json["allowed_senders"].map((item: any) =>
              SenderPatternSerializer.parse(item)
            )
          : undefined,
      destination: InboundEmailDestinationConfigSerializer.parse(json["destination"]),
      extraction:
        json["extraction"] != null
          ? InboundEmailExtractionConfigSerializer.parse(json["extraction"])
          : json["extraction"],
      pipeline: PipelineMetadataSerializer.parse(json["pipeline"]),
      security:
        json["security"] != null
          ? InboundEmailSecurityConfigSerializer.parse(json["security"])
          : undefined,
      source: InboundEmailSourceConfigSerializer.parse(json["source"]),
    };
  },

  serialize(value: CreateInboundEmailPipelineRequest): any {
    return {
      ...extraProperties(value, [
        "allowedSenders",
        "destination",
        "extraction",
        "pipeline",
        "security",
        "source",
      ]),
      allowed_senders:
        value.allowedSenders != null
          ? value.allowedSenders.map((item: any) =>
              SenderPatternSerializer.serialize(item)
            )
          : undefined,
      destination: InboundEmailDestinationConfigSerializer.serialize(value.destination),
      extraction:
        value.extraction != null
          ? InboundEmailExtractionConfigSerializer.serialize(value.extraction)
          : value.extraction,
      pipeline: PipelineMetadataSerializer.serialize(value.pipeline),
      security:
        value.security != null
          ? InboundEmailSecurityConfigSerializer.serialize(value.security)
          : undefined,
      source: InboundEmailSourceConfigSerializer.serialize(value.source),
    };
  },
};
