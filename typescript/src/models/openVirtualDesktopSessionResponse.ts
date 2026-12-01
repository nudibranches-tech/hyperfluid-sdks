// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeDateTime, decodeObject, decodeString } from "../decode.js";
/**
 * What a browser needs to open a desktop: the one-session credential and a
 * 60-second token. Sent with `Cache-Control: no-store`; its `Debug` never
 * prints the token or the password.
 */
export interface OpenVirtualDesktopSessionResponse {
  clipboard: boolean;
  /**
   * `<ClusterIP>:3389`: informational, the gateway takes the destination
   * from the token.
   */
  destination: string;
  expiresAt: Date;
  fileTransfer: boolean;
  /** `wss://<host>/jet/rdp`, where the browser connects. */
  gatewayUrl: string;
  /** The one-session guest password (ADR-0078 D5). */
  password: string;
  /** The latest instant the gateway keeps the session (`jet_ttl`). */
  sessionExpiresAt: Date;
  sessionId: string;
  /**
   * The association token. Valid for `token_ttl_secs` (60 s) plus the
   * gateway's clock leeway.
   */
  token: string;
  /** The guest account to log in as. */
  username: string;
}

/** Converts `OpenVirtualDesktopSessionResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const OpenVirtualDesktopSessionResponseSerializer = {
  parse(json: any, path = "$"): OpenVirtualDesktopSessionResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "clipboard",
        "destination",
        "expires_at",
        "file_transfer",
        "gateway_url",
        "password",
        "session_expires_at",
        "session_id",
        "token",
        "username",
      ]),
      clipboard: decodeBoolean(json["clipboard"], path, "clipboard"),
      destination: decodeString(json["destination"], path, "destination"),
      expiresAt: decodeDateTime(json["expires_at"], path, "expires_at"),
      fileTransfer: decodeBoolean(json["file_transfer"], path, "file_transfer"),
      gatewayUrl: decodeString(json["gateway_url"], path, "gateway_url"),
      password: decodeString(json["password"], path, "password"),
      sessionExpiresAt: decodeDateTime(
        json["session_expires_at"],
        path,
        "session_expires_at"
      ),
      sessionId: decodeString(json["session_id"], path, "session_id"),
      token: decodeString(json["token"], path, "token"),
      username: decodeString(json["username"], path, "username"),
    };
  },

  serialize(value: OpenVirtualDesktopSessionResponse): any {
    return {
      ...extraProperties(value, [
        "clipboard",
        "destination",
        "expiresAt",
        "fileTransfer",
        "gatewayUrl",
        "password",
        "sessionExpiresAt",
        "sessionId",
        "token",
        "username",
      ]),
      clipboard: value.clipboard,
      destination: value.destination,
      expires_at: value.expiresAt,
      file_transfer: value.fileTransfer,
      gateway_url: value.gatewayUrl,
      password: value.password,
      session_expires_at: value.sessionExpiresAt,
      session_id: value.sessionId,
      token: value.token,
      username: value.username,
    };
  },
};
