// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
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
  parse(json: any, path = "$"): CreatePipelineRequestV2InboundEmailVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "type",
        "allowed_senders",
        "decision",
        "destination",
        "extraction",
        "pipeline",
        "security",
        "source",
      ]),
      ...pickProperties(CreateInboundEmailPipelineRequestSerializer.parse(json, path), [
        "allowedSenders",
        "decision",
        "destination",
        "extraction",
        "pipeline",
        "security",
        "source",
      ]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "inbound_email")
          : "inbound_email",
    };
  },

  serialize(value: CreatePipelineRequestV2InboundEmailVariant): any {
    return {
      ...extraProperties(value, [
        "type",
        "allowedSenders",
        "decision",
        "destination",
        "extraction",
        "pipeline",
        "security",
        "source",
      ]),
      ...pickProperties(CreateInboundEmailPipelineRequestSerializer.serialize(value), [
        "allowed_senders",
        "decision",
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
