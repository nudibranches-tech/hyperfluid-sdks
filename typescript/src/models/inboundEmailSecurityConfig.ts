// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type AntivirusConfig, AntivirusConfigSerializer } from "./antivirusConfig.js";
import { type EmailAuthPolicy, EmailAuthPolicySerializer } from "./emailAuthPolicy.js";
/**
 * Security policy applied to every email, regardless of transport.
 * Verdicts from SPF/DKIM/DMARC are always surfaced in attachment metadata so downstream
 * consumers can apply their own policy on top of whatever the pipeline enforces.
 */
export interface InboundEmailSecurityConfig {
  /**
   * If set, only these MIME content-types are accepted.
   * Takes precedence over `blocked_content_types`.
   */
  allowedContentTypes?: string[] | null | undefined;
  antivirus?: AntivirusConfig | undefined;
  authPolicy?: EmailAuthPolicy | undefined;
  /**
   * MIME content-types that are always rejected (e.g. `["application/x-msdownload"]`).
   * Matched as a prefix so `"application/x-"` blocks all `application/x-*` types.
   */
  blockedContentTypes?: string[] | undefined;
  /** Maximum size in bytes for a single attachment. `null` = unlimited. */
  maxAttachmentBytes?: number | null | undefined;
  /** Maximum total raw email size in bytes. `null` = unlimited. */
  maxEmailBytes?: number | null | undefined;
}

/** Converts `InboundEmailSecurityConfig` values from (`parse`) and to (`serialize`) their JSON form. */
export const InboundEmailSecurityConfigSerializer = {
  parse(json: any, path = "$"): InboundEmailSecurityConfig {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "allowed_content_types",
        "antivirus",
        "auth_policy",
        "blocked_content_types",
        "max_attachment_bytes",
        "max_email_bytes",
      ]),
      allowedContentTypes:
        json["allowed_content_types"] != null
          ? decodeList(
              json["allowed_content_types"],
              path,
              "allowed_content_types",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["allowed_content_types"],
      antivirus:
        json["antivirus"] != null
          ? AntivirusConfigSerializer.parse(
              json["antivirus"],
              decodePath(path, "antivirus")
            )
          : undefined,
      authPolicy:
        json["auth_policy"] != null
          ? EmailAuthPolicySerializer.parse(
              json["auth_policy"],
              decodePath(path, "auth_policy")
            )
          : undefined,
      blockedContentTypes:
        json["blocked_content_types"] != null
          ? decodeList(
              json["blocked_content_types"],
              path,
              "blocked_content_types",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      maxAttachmentBytes:
        json["max_attachment_bytes"] != null
          ? decodeInteger(json["max_attachment_bytes"], path, "max_attachment_bytes")
          : json["max_attachment_bytes"],
      maxEmailBytes:
        json["max_email_bytes"] != null
          ? decodeInteger(json["max_email_bytes"], path, "max_email_bytes")
          : json["max_email_bytes"],
    };
  },

  serialize(value: InboundEmailSecurityConfig): any {
    return {
      ...extraProperties(value, [
        "allowedContentTypes",
        "antivirus",
        "authPolicy",
        "blockedContentTypes",
        "maxAttachmentBytes",
        "maxEmailBytes",
      ]),
      allowed_content_types: value.allowedContentTypes,
      antivirus:
        value.antivirus != null
          ? AntivirusConfigSerializer.serialize(value.antivirus)
          : undefined,
      auth_policy:
        value.authPolicy != null
          ? EmailAuthPolicySerializer.serialize(value.authPolicy)
          : undefined,
      blocked_content_types: value.blockedContentTypes,
      max_attachment_bytes: value.maxAttachmentBytes,
      max_email_bytes: value.maxEmailBytes,
    };
  },
};
