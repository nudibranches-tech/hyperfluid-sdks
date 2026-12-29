// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface TestImapConnectionRequest {
  caCert?: string | null | undefined;
  folder: string;
  host: string;
  /** The mailbox password, as a literal. */
  password?: string | null | undefined;
  /**
   * A `plaintext` Passe-Partout secret in **this** organization holding the
   * password.
   */
  passwordSecretId?: string | null | undefined;
  port: number;
  useTls?: boolean | undefined;
  username: string;
}

/** Converts `TestImapConnectionRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const TestImapConnectionRequestSerializer = {
  parse(json: any, path = "$"): TestImapConnectionRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "ca_cert",
        "folder",
        "host",
        "password",
        "password_secret_id",
        "port",
        "use_tls",
        "username",
      ]),
      caCert:
        json["ca_cert"] != null
          ? decodeString(json["ca_cert"], path, "ca_cert")
          : json["ca_cert"],
      folder: decodeString(json["folder"], path, "folder"),
      host: decodeString(json["host"], path, "host"),
      password:
        json["password"] != null
          ? decodeString(json["password"], path, "password")
          : json["password"],
      passwordSecretId:
        json["password_secret_id"] != null
          ? decodeString(json["password_secret_id"], path, "password_secret_id")
          : json["password_secret_id"],
      port: decodeInteger(json["port"], path, "port"),
      useTls:
        json["use_tls"] != null
          ? decodeBoolean(json["use_tls"], path, "use_tls")
          : undefined,
      username: decodeString(json["username"], path, "username"),
    };
  },

  serialize(value: TestImapConnectionRequest): any {
    return {
      ...extraProperties(value, [
        "caCert",
        "folder",
        "host",
        "password",
        "passwordSecretId",
        "port",
        "useTls",
        "username",
      ]),
      ca_cert: value.caCert,
      folder: value.folder,
      host: value.host,
      password: value.password,
      password_secret_id: value.passwordSecretId,
      port: value.port,
      use_tls: value.useTls,
      username: value.username,
    };
  },
};
