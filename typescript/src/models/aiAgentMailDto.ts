// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type AiAgentMailModeDto,
  AiAgentMailModeDtoSerializer,
} from "./aiAgentMailModeDto.js";
/**
 * Mailbox configuration for the `mail` interface: one account used for both
 * IMAP (inbound) and SMTP (replies).
 *
 * Every field below `mode` besides `display_name`/`allowed_senders` is
 * meaningful, and accepted, **only** in `External` mode (FR6): a `Managed`
 * payload need not — and, per `validate_mail`, must not — set them.
 */
export interface AiAgentMailDto {
  /**
   * Senders the agent answers (substring/domain match against the parsed
   * address). Empty = answer everyone. Both modes.
   */
  allowedSenders?: string[] | undefined;
  /**
   * Friendly name recipients see instead of the bare address
   * (`Support Assistant <agent@example.com>`), so several agents sharing a
   * domain stay distinguishable. Omit to fall back to the agent's name. Printable
   * single-line text, at most 64 characters. Both modes.
   */
  displayName?: string | null | undefined;
  /**
   * From address on replies (usually the mailbox address). External mode
   * only.
   */
  fromAddress?: string | null | undefined;
  /** IMAP server host (e.g. `ssl0.ovh.net`). External mode only. */
  imapHost?: string | null | undefined;
  /** IMAP port (993 for implicit TLS). External mode only. */
  imapPort?: number | null | undefined;
  mode?: AiAgentMailModeDto | undefined;
  /**
   * Id of a Passe Partout secret of type `plaintext` holding the mailbox
   * password. External mode only.
   */
  passwordSecretId?: string | null | undefined;
  /** SMTP server host (e.g. `ssl0.ovh.net`). External mode only. */
  smtpHost?: string | null | undefined;
  /** SMTP port (465 implicit TLS, 587 STARTTLS). External mode only. */
  smtpPort?: number | null | undefined;
  /**
   * TLS on the mail connections; defaults to `true` when omitted. Disable
   * only for in-cluster dev servers. External mode only — a managed payload
   * must leave it unset (managed mode is always in-cluster plaintext), and
   * an explicit value is rejected there like every other external-only
   * field rather than silently overridden.
   */
  useTls?: boolean | null | undefined;
  /**
   * Login for both IMAP and SMTP (usually the mailbox address). External
   * mode only.
   */
  username?: string | null | undefined;
}

/** Converts `AiAgentMailDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentMailDtoSerializer = {
  parse(json: any, path = "$"): AiAgentMailDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "allowed_senders",
        "display_name",
        "from_address",
        "imap_host",
        "imap_port",
        "mode",
        "password_secret_id",
        "smtp_host",
        "smtp_port",
        "use_tls",
        "username",
      ]),
      allowedSenders:
        json["allowed_senders"] != null
          ? decodeList(
              json["allowed_senders"],
              path,
              "allowed_senders",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      displayName:
        json["display_name"] != null
          ? decodeString(json["display_name"], path, "display_name")
          : json["display_name"],
      fromAddress:
        json["from_address"] != null
          ? decodeString(json["from_address"], path, "from_address")
          : json["from_address"],
      imapHost:
        json["imap_host"] != null
          ? decodeString(json["imap_host"], path, "imap_host")
          : json["imap_host"],
      imapPort:
        json["imap_port"] != null
          ? decodeInteger(json["imap_port"], path, "imap_port")
          : json["imap_port"],
      mode:
        json["mode"] != null
          ? AiAgentMailModeDtoSerializer.parse(json["mode"], decodePath(path, "mode"))
          : undefined,
      passwordSecretId:
        json["password_secret_id"] != null
          ? decodeString(json["password_secret_id"], path, "password_secret_id")
          : json["password_secret_id"],
      smtpHost:
        json["smtp_host"] != null
          ? decodeString(json["smtp_host"], path, "smtp_host")
          : json["smtp_host"],
      smtpPort:
        json["smtp_port"] != null
          ? decodeInteger(json["smtp_port"], path, "smtp_port")
          : json["smtp_port"],
      useTls:
        json["use_tls"] != null
          ? decodeBoolean(json["use_tls"], path, "use_tls")
          : json["use_tls"],
      username:
        json["username"] != null
          ? decodeString(json["username"], path, "username")
          : json["username"],
    };
  },

  serialize(value: AiAgentMailDto): any {
    return {
      ...extraProperties(value, [
        "allowedSenders",
        "displayName",
        "fromAddress",
        "imapHost",
        "imapPort",
        "mode",
        "passwordSecretId",
        "smtpHost",
        "smtpPort",
        "useTls",
        "username",
      ]),
      allowed_senders: value.allowedSenders,
      display_name: value.displayName,
      from_address: value.fromAddress,
      imap_host: value.imapHost,
      imap_port: value.imapPort,
      mode:
        value.mode != null
          ? AiAgentMailModeDtoSerializer.serialize(value.mode)
          : undefined,
      password_secret_id: value.passwordSecretId,
      smtp_host: value.smtpHost,
      smtp_port: value.smtpPort,
      use_tls: value.useTls,
      username: value.username,
    };
  },
};
