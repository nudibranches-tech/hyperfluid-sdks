// this file is @generated
import {
  type InboundEmailSourceConfigImapVariant,
  InboundEmailSourceConfigImapVariantSerializer,
} from "./inboundEmailSourceConfigImapVariant.js";

export interface InboundEmailSourceConfigImap
  extends InboundEmailSourceConfigImapVariant {
  transport: "imap";
}

/**
 * Transport-agnostic inbound email source configuration.
 * The transport variant determines how emails are physically received.
 */
export type InboundEmailSourceConfig = InboundEmailSourceConfigImap;

/** Converts `InboundEmailSourceConfig` values from (`parse`) and to (`serialize`) their JSON form. */
export const InboundEmailSourceConfigSerializer = {
  parse(json: any): InboundEmailSourceConfig {
    switch (json["transport"]) {
      case "imap":
        return {
          ...InboundEmailSourceConfigImapVariantSerializer.parse(json),
          transport: "imap",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: InboundEmailSourceConfig): any {
    switch (value.transport) {
      case "imap":
        return {
          ...InboundEmailSourceConfigImapVariantSerializer.serialize(value),
          transport: "imap",
        };
      default:
        return value;
    }
  },
};
