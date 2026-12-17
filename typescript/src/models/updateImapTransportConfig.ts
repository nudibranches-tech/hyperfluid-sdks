// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type SecretRef, SecretRefSerializer } from "./secretRef.js";
/**
 * [`ImapTransportConfig`] for an edit: leaving both `password` and
 * `password_secret` unset keeps the mailbox password the connector has.
 */
export interface UpdateImapTransportConfig {
  caCert?: string | null | undefined;
  catchAll?: boolean | undefined;
  folder: string;
  host: string;
  /**
   * A new password, as a literal. Omit both password fields to keep the
   * current one.
   */
  password?: string | null | undefined;
  passwordSecret?: SecretRef | null | undefined;
  port: number;
  useTls?: boolean | undefined;
  username: string;
}

/** Converts `UpdateImapTransportConfig` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateImapTransportConfigSerializer = {
  parse(json: any, path = "$"): UpdateImapTransportConfig {
    decodeObject(json, path);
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
      caCert:
        json["ca_cert"] != null
          ? decodeString(json["ca_cert"], path, "ca_cert")
          : json["ca_cert"],
      catchAll:
        json["catch_all"] != null
          ? decodeBoolean(json["catch_all"], path, "catch_all")
          : undefined,
      folder: decodeString(json["folder"], path, "folder"),
      host: decodeString(json["host"], path, "host"),
      password:
        json["password"] != null
          ? decodeString(json["password"], path, "password")
          : json["password"],
      passwordSecret:
        json["password_secret"] != null
          ? SecretRefSerializer.parse(
              json["password_secret"],
              decodePath(path, "password_secret")
            )
          : json["password_secret"],
      port: decodeInteger(json["port"], path, "port"),
      useTls:
        json["use_tls"] != null
          ? decodeBoolean(json["use_tls"], path, "use_tls")
          : undefined,
      username: decodeString(json["username"], path, "username"),
    };
  },

  serialize(value: UpdateImapTransportConfig): any {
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
