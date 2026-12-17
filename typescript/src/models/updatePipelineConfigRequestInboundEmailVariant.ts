// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
import {
  type UpdateInboundEmailPipelineRequest,
  UpdateInboundEmailPipelineRequestSerializer,
} from "./updateInboundEmailPipelineRequest.js";

export interface UpdatePipelineConfigRequestInboundEmailVariant
  extends UpdateInboundEmailPipelineRequest {
  type: "inbound_email";
}

/** Converts `UpdatePipelineConfigRequestInboundEmailVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdatePipelineConfigRequestInboundEmailVariantSerializer = {
  parse(json: any, path = "$"): UpdatePipelineConfigRequestInboundEmailVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "type",
        "allowed_senders",
        "decision",
        "destination",
        "extraction",
        "schedule",
        "security",
        "source",
      ]),
      ...pickProperties(UpdateInboundEmailPipelineRequestSerializer.parse(json, path), [
        "allowedSenders",
        "decision",
        "destination",
        "extraction",
        "schedule",
        "security",
        "source",
      ]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "inbound_email")
          : "inbound_email",
    };
  },

  serialize(value: UpdatePipelineConfigRequestInboundEmailVariant): any {
    return {
      ...extraProperties(value, [
        "type",
        "allowedSenders",
        "decision",
        "destination",
        "extraction",
        "schedule",
        "security",
        "source",
      ]),
      ...pickProperties(UpdateInboundEmailPipelineRequestSerializer.serialize(value), [
        "allowed_senders",
        "decision",
        "destination",
        "extraction",
        "schedule",
        "security",
        "source",
      ]),
      type: value.type ?? "inbound_email",
    };
  },
};
