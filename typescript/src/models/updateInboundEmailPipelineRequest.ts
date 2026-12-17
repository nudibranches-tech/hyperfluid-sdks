// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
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
import { type SenderPattern, SenderPatternSerializer } from "./senderPattern.js";
import {
  type UpdateInboundEmailSourceConfig,
  UpdateInboundEmailSourceConfigSerializer,
} from "./updateInboundEmailSourceConfig.js";
/** Edit an inbound email connector. */
export interface UpdateInboundEmailPipelineRequest {
  allowedSenders?: SenderPattern[] | undefined;
  decision?: DecideStepConfig | null | undefined;
  destination: InboundEmailDestinationConfig;
  extraction?: InboundEmailExtractionConfig | null | undefined;
  schedule?: string | null | undefined;
  security?: InboundEmailSecurityConfig | undefined;
  source: UpdateInboundEmailSourceConfig;
}

/** Converts `UpdateInboundEmailPipelineRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateInboundEmailPipelineRequestSerializer = {
  parse(json: any, path = "$"): UpdateInboundEmailPipelineRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "allowed_senders",
        "decision",
        "destination",
        "extraction",
        "schedule",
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
      schedule:
        json["schedule"] != null
          ? decodeString(json["schedule"], path, "schedule")
          : json["schedule"],
      security:
        json["security"] != null
          ? InboundEmailSecurityConfigSerializer.parse(
              json["security"],
              decodePath(path, "security")
            )
          : undefined,
      source: UpdateInboundEmailSourceConfigSerializer.parse(
        json["source"],
        decodePath(path, "source")
      ),
    };
  },

  serialize(value: UpdateInboundEmailPipelineRequest): any {
    return {
      ...extraProperties(value, [
        "allowedSenders",
        "decision",
        "destination",
        "extraction",
        "schedule",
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
      schedule: value.schedule,
      security:
        value.security != null
          ? InboundEmailSecurityConfigSerializer.serialize(value.security)
          : undefined,
      source: UpdateInboundEmailSourceConfigSerializer.serialize(value.source),
    };
  },
};
