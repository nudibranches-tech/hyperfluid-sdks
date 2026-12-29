// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeList, decodeObject, decodePath } from "../decode.js";
import { type ConnectedAppId, ConnectedAppIdSerializer } from "./connectedAppId.js";
import {
  type ConnectedAppSession,
  ConnectedAppSessionSerializer,
} from "./connectedAppSession.js";
/** An app signed in as the caller, or that they approved. */
export interface ConnectedApp {
  /** When the caller approved the app, if they did. */
  approvedAt?: Date | null | undefined;
  id: ConnectedAppId | (string & {});
  /**
   * Most recently used first. Empty for an app that is approved but signed
   * in nowhere: its next sign-in does not ask for approval.
   */
  sessions: ConnectedAppSession[];
}

/** Converts `ConnectedApp` values from (`parse`) and to (`serialize`) their JSON form. */
export const ConnectedAppSerializer = {
  parse(json: any, path = "$"): ConnectedApp {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["approved_at", "id", "sessions"]),
      approvedAt:
        json["approved_at"] != null
          ? decodeDateTime(json["approved_at"], path, "approved_at")
          : json["approved_at"],
      id: ConnectedAppIdSerializer.parse(json["id"], decodePath(path, "id")),
      sessions: decodeList(
        json["sessions"],
        path,
        "sessions",
        (item: any, p: string, i: number) =>
          ConnectedAppSessionSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: ConnectedApp): any {
    return {
      ...extraProperties(value, ["approvedAt", "id", "sessions"]),
      approved_at: value.approvedAt,
      id: ConnectedAppIdSerializer.serialize(value.id),
      sessions: value.sessions.map((item: any) =>
        ConnectedAppSessionSerializer.serialize(item)
      ),
    };
  },
};
