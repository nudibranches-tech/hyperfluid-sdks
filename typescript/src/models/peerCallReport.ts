// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type CallOutcome, CallOutcomeSerializer } from "./callOutcome.js";
import {
  type PeerCallDirection,
  PeerCallDirectionSerializer,
} from "./peerCallDirection.js";
import { type PeerCallUsage, PeerCallUsageSerializer } from "./peerCallUsage.js";
/** What the gateway reports about one call with a peer. */
export interface PeerCallReport {
  dataTags?: string[] | undefined;
  direction: PeerCallDirection | (string & {});
  durationMs?: number | null | undefined;
  /** Id of the signed assertion, the same on both sides. */
  jti?: string | null | undefined;
  /**
   * The model as the assertion names it. Absent on the refusal of one we do
   * not lend.
   */
  model?: string | null | undefined;
  /**
   * The organization of *this* installation the call belongs to: the one
   * that sent it, or the one that receives the calls of the peer.
   */
  organization?: string | null | undefined;
  outcome?: (CallOutcome | (string & {})) | null | undefined;
  /**
   * Federation id of the peer. Absent on a call whose signature was not
   * verified: nothing vouches for what it claims.
   */
  peer?: string | null | undefined;
  /** A code of ours when the call did not succeed. Never text of the peer. */
  reason?: string | null | undefined;
  /** Bytes of the signed body. */
  requestBytes?: number | undefined;
  /** Our own request id. Outbound only: the peer never sends its own. */
  requestId?: string | null | undefined;
  requiredCertifications?: string[] | undefined;
  /** Bytes of the answer that were relayed. */
  responseBytes?: number | undefined;
  /** Our own record of the peer (`InferenceSite`). */
  site?: string | null | undefined;
  /** Pseudonym of the tenant the peer calls for. Inbound only. */
  subject?: string | null | undefined;
  usage?: PeerCallUsage | null | undefined;
}

/** Converts `PeerCallReport` values from (`parse`) and to (`serialize`) their JSON form. */
export const PeerCallReportSerializer = {
  parse(json: any, path = "$"): PeerCallReport {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "data_tags",
        "direction",
        "duration_ms",
        "jti",
        "model",
        "organization",
        "outcome",
        "peer",
        "reason",
        "request_bytes",
        "request_id",
        "required_certifications",
        "response_bytes",
        "site",
        "subject",
        "usage",
      ]),
      dataTags:
        json["data_tags"] != null
          ? decodeList(
              json["data_tags"],
              path,
              "data_tags",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      direction: PeerCallDirectionSerializer.parse(
        json["direction"],
        decodePath(path, "direction")
      ),
      durationMs:
        json["duration_ms"] != null
          ? decodeInteger(json["duration_ms"], path, "duration_ms")
          : json["duration_ms"],
      jti: json["jti"] != null ? decodeString(json["jti"], path, "jti") : json["jti"],
      model:
        json["model"] != null
          ? decodeString(json["model"], path, "model")
          : json["model"],
      organization:
        json["organization"] != null
          ? decodeString(json["organization"], path, "organization")
          : json["organization"],
      outcome:
        json["outcome"] != null
          ? CallOutcomeSerializer.parse(json["outcome"], decodePath(path, "outcome"))
          : json["outcome"],
      peer:
        json["peer"] != null ? decodeString(json["peer"], path, "peer") : json["peer"],
      reason:
        json["reason"] != null
          ? decodeString(json["reason"], path, "reason")
          : json["reason"],
      requestBytes:
        json["request_bytes"] != null
          ? decodeInteger(json["request_bytes"], path, "request_bytes")
          : undefined,
      requestId:
        json["request_id"] != null
          ? decodeString(json["request_id"], path, "request_id")
          : json["request_id"],
      requiredCertifications:
        json["required_certifications"] != null
          ? decodeList(
              json["required_certifications"],
              path,
              "required_certifications",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      responseBytes:
        json["response_bytes"] != null
          ? decodeInteger(json["response_bytes"], path, "response_bytes")
          : undefined,
      site:
        json["site"] != null ? decodeString(json["site"], path, "site") : json["site"],
      subject:
        json["subject"] != null
          ? decodeString(json["subject"], path, "subject")
          : json["subject"],
      usage:
        json["usage"] != null
          ? PeerCallUsageSerializer.parse(json["usage"], decodePath(path, "usage"))
          : json["usage"],
    };
  },

  serialize(value: PeerCallReport): any {
    return {
      ...extraProperties(value, [
        "dataTags",
        "direction",
        "durationMs",
        "jti",
        "model",
        "organization",
        "outcome",
        "peer",
        "reason",
        "requestBytes",
        "requestId",
        "requiredCertifications",
        "responseBytes",
        "site",
        "subject",
        "usage",
      ]),
      data_tags: value.dataTags,
      direction: PeerCallDirectionSerializer.serialize(value.direction),
      duration_ms: value.durationMs,
      jti: value.jti,
      model: value.model,
      organization: value.organization,
      outcome:
        value.outcome != null
          ? CallOutcomeSerializer.serialize(value.outcome)
          : value.outcome,
      peer: value.peer,
      reason: value.reason,
      request_bytes: value.requestBytes,
      request_id: value.requestId,
      required_certifications: value.requiredCertifications,
      response_bytes: value.responseBytes,
      site: value.site,
      subject: value.subject,
      usage:
        value.usage != null
          ? PeerCallUsageSerializer.serialize(value.usage)
          : value.usage,
    };
  },
};
