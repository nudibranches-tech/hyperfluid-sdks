// this file is @generated
import { extraProperties } from "../json.js";

export interface TestImapConnectionRequest {
  caCert?: string | null | undefined;
  folder: string;
  host: string;
  /**
   * The mailbox password, as a literal.
   *
   * Optional since #4237: a caller whose password already lives in the
   * secret manager sends `password_secret_id` instead, and exactly one of the
   * two is required. Nothing is persisted either way — this endpoint opens a
   * session and closes it — but the literal form means the password travels
   * in a request body, and a console that only ever holds a secret id can now
   * avoid that.
   */
  password?: string | null | undefined;
  /**
   * A `plaintext` Passe-Partout secret in **this** organization holding the
   * password.
   *
   * Deliberately a bare id and not a `{organization_id, secret_id}` pair: the
   * organization is the route's, so this endpoint cannot express a read
   * outside the caller's own tenant. The secret is still put through the
   * admission gate ([`SecretUsage::PipelineImapProbePassword`]), so one member
   * cannot dereference another's private secret by probing a mail server
   * with it.
   */
  passwordSecretId?: string | null | undefined;
  port: number;
  useTls?: boolean | undefined;
  username: string;
}

/** Converts `TestImapConnectionRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const TestImapConnectionRequestSerializer = {
  parse(json: any): TestImapConnectionRequest {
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
      caCert: json["ca_cert"],
      folder: json["folder"],
      host: json["host"],
      password: json["password"],
      passwordSecretId: json["password_secret_id"],
      port: json["port"],
      useTls: json["use_tls"],
      username: json["username"],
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
