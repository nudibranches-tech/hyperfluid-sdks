// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type UpdateInboundEmailSourceConfigImapVariant,
  UpdateInboundEmailSourceConfigImapVariantSerializer,
} from "./updateInboundEmailSourceConfigImapVariant.js";

export interface UpdateInboundEmailSourceConfigImap
  extends UpdateInboundEmailSourceConfigImapVariant {
  transport: "imap";
}

/** [`InboundEmailSourceConfig`] for an edit. */
export type UpdateInboundEmailSourceConfig = UpdateInboundEmailSourceConfigImap;

/** Converts `UpdateInboundEmailSourceConfig` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateInboundEmailSourceConfigSerializer = {
  parse(json: any, path = "$"): UpdateInboundEmailSourceConfig {
    decodeObject(json, path);
    switch (json["transport"]) {
      case "imap":
        return {
          ...UpdateInboundEmailSourceConfigImapVariantSerializer.parse(json, path),
          transport: "imap",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: UpdateInboundEmailSourceConfig): any {
    switch (value.transport) {
      case "imap":
        return {
          ...UpdateInboundEmailSourceConfigImapVariantSerializer.serialize(value),
          transport: "imap",
        };
      default:
        return value;
    }
  },
};
