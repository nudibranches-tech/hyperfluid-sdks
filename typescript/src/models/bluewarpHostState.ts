// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type BluewarpCodecState,
  BluewarpCodecStateSerializer,
} from "./bluewarpCodecState.js";
import {
  type BluewarpSessionState,
  BluewarpSessionStateSerializer,
} from "./bluewarpSessionState.js";
/** A Bluewarp desktop's host, from its last verified status. */
export interface BluewarpHostState {
  codec: BluewarpCodecState | (string & {});
  /**
   * A status signed by the desktop's identity was verified within two
   * polls.
   */
  reachable: boolean;
  session: BluewarpSessionState | (string & {});
  version?: string | null | undefined;
}

/** Converts `BluewarpHostState` values from (`parse`) and to (`serialize`) their JSON form. */
export const BluewarpHostStateSerializer = {
  parse(json: any, path = "$"): BluewarpHostState {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["codec", "reachable", "session", "version"]),
      codec: BluewarpCodecStateSerializer.parse(json["codec"], decodePath(path, "codec")),
      reachable: decodeBoolean(json["reachable"], path, "reachable"),
      session: BluewarpSessionStateSerializer.parse(
        json["session"],
        decodePath(path, "session")
      ),
      version:
        json["version"] != null
          ? decodeString(json["version"], path, "version")
          : json["version"],
    };
  },

  serialize(value: BluewarpHostState): any {
    return {
      ...extraProperties(value, ["codec", "reachable", "session", "version"]),
      codec: BluewarpCodecStateSerializer.serialize(value.codec),
      reachable: value.reachable,
      session: BluewarpSessionStateSerializer.serialize(value.session),
      version: value.version,
    };
  },
};
