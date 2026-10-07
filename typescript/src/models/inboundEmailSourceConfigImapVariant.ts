// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import {
  type ImapTransportConfig,
  ImapTransportConfigSerializer,
} from "./imapTransportConfig.js";
/** Poll an IMAP mailbox for new messages */
export interface InboundEmailSourceConfigImapVariant extends ImapTransportConfig {
  transport: "imap";
}

/** Converts `InboundEmailSourceConfigImapVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const InboundEmailSourceConfigImapVariantSerializer = {
  parse(json: any): InboundEmailSourceConfigImapVariant {
    return {
      ...extraProperties(json, [
        "transport",
        "ca_cert",
        "catch_all",
        "folder",
        "host",
        "password",
        "password_secret",
        "port",
        "use_tls",
        "username",
      ]),
      ...pickProperties(ImapTransportConfigSerializer.parse(json), [
        "caCert",
        "catchAll",
        "folder",
        "host",
        "password",
        "passwordSecret",
        "port",
        "useTls",
        "username",
      ]),
      transport: json["transport"] ?? "imap",
    };
  },

  serialize(value: InboundEmailSourceConfigImapVariant): any {
    return {
      ...extraProperties(value, [
        "transport",
        "caCert",
        "catchAll",
        "folder",
        "host",
        "password",
        "passwordSecret",
        "port",
        "useTls",
        "username",
      ]),
      ...pickProperties(ImapTransportConfigSerializer.serialize(value), [
        "ca_cert",
        "catch_all",
        "folder",
        "host",
        "password",
        "password_secret",
        "port",
        "use_tls",
        "username",
      ]),
      transport: value.transport ?? "imap",
    };
  },
};
