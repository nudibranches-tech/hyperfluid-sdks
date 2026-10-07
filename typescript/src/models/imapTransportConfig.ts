// this file is @generated
import { extraProperties } from "../json.js";
import { type SecretRef, SecretRefSerializer } from "./secretRef.js";
/** IMAP transport configuration (used within InboundEmailSourceConfig) */
export interface ImapTransportConfig {
  /** Optional PEM-encoded CA certificate for TLS verification */
  caCert?: string | null | undefined;
  /** Whether to process all messages (true) or only those with attachments (false) */
  catchAll?: boolean | undefined;
  /** IMAP folder to poll (e.g. "INBOX") */
  folder: string;
  /** IMAP server host */
  host: string;
  /**
   * The mailbox password, as a literal.
   *
   * Optional since #4237: a caller may send `password_secret` instead, and
   * exactly one of the two is required. It stays a plain string so every
   * client written before the secret form keeps working unchanged — and it
   * remains the only form an already-created connector has.
   */
  password?: string | null | undefined;
  passwordSecret?: SecretRef | null | undefined;
  /** IMAP server port (usually 993 for SSL/TLS) */
  port: number;
  /** Use TLS (default: true). Set to false for plain IMAP, e.g. local dev without certs. */
  useTls?: boolean | undefined;
  /** IMAP username */
  username: string;
}

/** Converts `ImapTransportConfig` values from (`parse`) and to (`serialize`) their JSON form. */
export const ImapTransportConfigSerializer = {
  parse(json: any): ImapTransportConfig {
    return {
      ...extraProperties(json, [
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
      caCert: json["ca_cert"],
      catchAll: json["catch_all"],
      folder: json["folder"],
      host: json["host"],
      password: json["password"],
      passwordSecret:
        json["password_secret"] != null
          ? SecretRefSerializer.parse(json["password_secret"])
          : json["password_secret"],
      port: json["port"],
      useTls: json["use_tls"],
      username: json["username"],
    };
  },

  serialize(value: ImapTransportConfig): any {
    return {
      ...extraProperties(value, [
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
      ca_cert: value.caCert,
      catch_all: value.catchAll,
      folder: value.folder,
      host: value.host,
      password: value.password,
      password_secret:
        value.passwordSecret != null
          ? SecretRefSerializer.serialize(value.passwordSecret)
          : value.passwordSecret,
      port: value.port,
      use_tls: value.useTls,
      username: value.username,
    };
  },
};
