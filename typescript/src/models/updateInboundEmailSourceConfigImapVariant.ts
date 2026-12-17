// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
import {
  type UpdateImapTransportConfig,
  UpdateImapTransportConfigSerializer,
} from "./updateImapTransportConfig.js";

export interface UpdateInboundEmailSourceConfigImapVariant
  extends UpdateImapTransportConfig {
  transport: "imap";
}

/** Converts `UpdateInboundEmailSourceConfigImapVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateInboundEmailSourceConfigImapVariantSerializer = {
  parse(json: any, path = "$"): UpdateInboundEmailSourceConfigImapVariant {
    decodeObject(json, path);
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
      ...pickProperties(UpdateImapTransportConfigSerializer.parse(json, path), [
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
      transport:
        json["transport"] != null
          ? (decodeString(json["transport"], path, "transport") as "imap")
          : "imap",
    };
  },

  serialize(value: UpdateInboundEmailSourceConfigImapVariant): any {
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
      ...pickProperties(UpdateImapTransportConfigSerializer.serialize(value), [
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
