// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import {
  type CreateInboundEmailPipelineRequest,
  CreateInboundEmailPipelineRequestSerializer,
} from "./createInboundEmailPipelineRequest.js";
/** InboundEmail: extract attachments from incoming emails (IMAP, SMTP, etc.) and load into S3 */
export interface CreatePipelineRequestV2InboundEmailVariant
  extends CreateInboundEmailPipelineRequest {
  type: "inbound_email";
}

/** Converts `CreatePipelineRequestV2InboundEmailVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreatePipelineRequestV2InboundEmailVariantSerializer = {
  parse(json: any): CreatePipelineRequestV2InboundEmailVariant {
    return {
      ...extraProperties(json, [
        "type",
        "allowed_senders",
        "destination",
        "extraction",
        "pipeline",
        "security",
        "source",
      ]),
      ...pickProperties(CreateInboundEmailPipelineRequestSerializer.parse(json), [
        "allowedSenders",
        "destination",
        "extraction",
        "pipeline",
        "security",
        "source",
      ]),
      type: json["type"] ?? "inbound_email",
    };
  },

  serialize(value: CreatePipelineRequestV2InboundEmailVariant): any {
    return {
      ...extraProperties(value, [
        "type",
        "allowedSenders",
        "destination",
        "extraction",
        "pipeline",
        "security",
        "source",
      ]),
      ...pickProperties(CreateInboundEmailPipelineRequestSerializer.serialize(value), [
        "allowed_senders",
        "destination",
        "extraction",
        "pipeline",
        "security",
        "source",
      ]),
      type: value.type ?? "inbound_email",
    };
  },
};
