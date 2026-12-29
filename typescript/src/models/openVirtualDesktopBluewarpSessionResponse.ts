// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type BluewarpGrant, BluewarpGrantSerializer } from "./bluewarpGrant.js";
import { type BluewarpOutput, BluewarpOutputSerializer } from "./bluewarpOutput.js";
import { type ChannelsSummary, ChannelsSummarySerializer } from "./channelsSummary.js";
/**
 * What a browser needs to open a Bluewarp session (build contract 1.9). No
 * username, no password: the token is bound to the client's key and verified
 * by the host. Sent with `Cache-Control: no-store`; its `Debug` never prints
 * the token, the ticket or the relay URL (which carries the ticket).
 */
export interface OpenVirtualDesktopBluewarpSessionResponse {
  channels: ChannelsSummary;
  expiresAt: Date;
  grants: (BluewarpGrant | (string & {}))[];
  /** The certificate hashes the browser pins (lowercase hex). */
  hostCertificateHashes: string[];
  /**
   * Lowercase hex SHA-256 of the host identity certificate (the token's
   * `hid`).
   */
  hostIdentitySha256: string;
  /** Renew before this many seconds pass, or the host ends the session. */
  leaseSeconds: number;
  output: BluewarpOutput;
  /** `https://<ticket>.<relay public host>:<port>/bw`. */
  relayUrl: string;
  /** The session's hard end (the token's `send`). */
  sessionExpiresAt: Date;
  sessionId: string;
  /** The single-use relay ticket (26 characters). */
  ticket: string;
  /** The `use: open` session token (compact JWS), valid until `expires_at`. */
  token: string;
}

/** Converts `OpenVirtualDesktopBluewarpSessionResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const OpenVirtualDesktopBluewarpSessionResponseSerializer = {
  parse(json: any, path = "$"): OpenVirtualDesktopBluewarpSessionResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "channels",
        "expires_at",
        "grants",
        "host_certificate_hashes",
        "host_identity_sha256",
        "lease_seconds",
        "output",
        "relay_url",
        "session_expires_at",
        "session_id",
        "ticket",
        "token",
      ]),
      channels: ChannelsSummarySerializer.parse(
        json["channels"],
        decodePath(path, "channels")
      ),
      expiresAt: decodeDateTime(json["expires_at"], path, "expires_at"),
      grants: decodeList(
        json["grants"],
        path,
        "grants",
        (item: any, p: string, i: number) =>
          BluewarpGrantSerializer.parse(item, decodePath(p, i))
      ),
      hostCertificateHashes: decodeList(
        json["host_certificate_hashes"],
        path,
        "host_certificate_hashes",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      hostIdentitySha256: decodeString(
        json["host_identity_sha256"],
        path,
        "host_identity_sha256"
      ),
      leaseSeconds: decodeInteger(json["lease_seconds"], path, "lease_seconds"),
      output: BluewarpOutputSerializer.parse(json["output"], decodePath(path, "output")),
      relayUrl: decodeString(json["relay_url"], path, "relay_url"),
      sessionExpiresAt: decodeDateTime(
        json["session_expires_at"],
        path,
        "session_expires_at"
      ),
      sessionId: decodeString(json["session_id"], path, "session_id"),
      ticket: decodeString(json["ticket"], path, "ticket"),
      token: decodeString(json["token"], path, "token"),
    };
  },

  serialize(value: OpenVirtualDesktopBluewarpSessionResponse): any {
    return {
      ...extraProperties(value, [
        "channels",
        "expiresAt",
        "grants",
        "hostCertificateHashes",
        "hostIdentitySha256",
        "leaseSeconds",
        "output",
        "relayUrl",
        "sessionExpiresAt",
        "sessionId",
        "ticket",
        "token",
      ]),
      channels: ChannelsSummarySerializer.serialize(value.channels),
      expires_at: value.expiresAt,
      grants: value.grants.map((item: any) => BluewarpGrantSerializer.serialize(item)),
      host_certificate_hashes: value.hostCertificateHashes,
      host_identity_sha256: value.hostIdentitySha256,
      lease_seconds: value.leaseSeconds,
      output: BluewarpOutputSerializer.serialize(value.output),
      relay_url: value.relayUrl,
      session_expires_at: value.sessionExpiresAt,
      session_id: value.sessionId,
      ticket: value.ticket,
      token: value.token,
    };
  },
};
