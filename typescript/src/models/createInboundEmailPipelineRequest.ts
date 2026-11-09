// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type DecideStepConfig, DecideStepConfigSerializer } from "./decideStepConfig.js";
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
  decision?: DecideStepConfig | null | undefined;
  destination: InboundEmailDestinationConfig;
  extraction?: InboundEmailExtractionConfig | null | undefined;
  pipeline: PipelineMetadata;
  security?: InboundEmailSecurityConfig | undefined;
  source: InboundEmailSourceConfig;
}

/** Converts `CreateInboundEmailPipelineRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateInboundEmailPipelineRequestSerializer = {
  parse(json: any, path = "$"): CreateInboundEmailPipelineRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "allowed_senders",
        "decision",
        "destination",
        "extraction",
        "pipeline",
        "security",
        "source",
      ]),
      allowedSenders:
        json["allowed_senders"] != null
          ? decodeList(
              json["allowed_senders"],
              path,
              "allowed_senders",
              (item: any, p: string, i: number) =>
                SenderPatternSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      decision:
        json["decision"] != null
          ? DecideStepConfigSerializer.parse(
              json["decision"],
              decodePath(path, "decision")
            )
          : json["decision"],
      destination: InboundEmailDestinationConfigSerializer.parse(
        json["destination"],
        decodePath(path, "destination")
      ),
      extraction:
        json["extraction"] != null
          ? InboundEmailExtractionConfigSerializer.parse(
              json["extraction"],
              decodePath(path, "extraction")
            )
          : json["extraction"],
      pipeline: PipelineMetadataSerializer.parse(
        json["pipeline"],
        decodePath(path, "pipeline")
      ),
      security:
        json["security"] != null
          ? InboundEmailSecurityConfigSerializer.parse(
              json["security"],
              decodePath(path, "security")
            )
          : undefined,
      source: InboundEmailSourceConfigSerializer.parse(
        json["source"],
        decodePath(path, "source")
      ),
    };
  },

  serialize(value: CreateInboundEmailPipelineRequest): any {
    return {
      ...extraProperties(value, [
        "allowedSenders",
        "decision",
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
      decision:
        value.decision != null
          ? DecideStepConfigSerializer.serialize(value.decision)
          : value.decision,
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
