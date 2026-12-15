// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type ObservationState, ObservationStateSerializer } from "./observationState.js";
import { type RunningApp, RunningAppSerializer } from "./runningApp.js";
/** What the live app says about the pinned release. */
export interface Observation {
  app?: RunningApp | null | undefined;
  /**
   * What the app carries beyond the release (an init container, a secret
   * mount, another env var or port).
   */
  foreign: string[];
  observedHash?: string | null | undefined;
  /** The app reports Ready with an updated replica ready. */
  ready: boolean;
  state: ObservationState | (string & {});
}

/** Converts `Observation` values from (`parse`) and to (`serialize`) their JSON form. */
export const ObservationSerializer = {
  parse(json: any, path = "$"): Observation {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["app", "foreign", "observed_hash", "ready", "state"]),
      app:
        json["app"] != null
          ? RunningAppSerializer.parse(json["app"], decodePath(path, "app"))
          : json["app"],
      foreign: decodeList(
        json["foreign"],
        path,
        "foreign",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      observedHash:
        json["observed_hash"] != null
          ? decodeString(json["observed_hash"], path, "observed_hash")
          : json["observed_hash"],
      ready: decodeBoolean(json["ready"], path, "ready"),
      state: ObservationStateSerializer.parse(json["state"], decodePath(path, "state")),
    };
  },

  serialize(value: Observation): any {
    return {
      ...extraProperties(value, ["app", "foreign", "observedHash", "ready", "state"]),
      app: value.app != null ? RunningAppSerializer.serialize(value.app) : value.app,
      foreign: value.foreign,
      observed_hash: value.observedHash,
      ready: value.ready,
      state: ObservationStateSerializer.serialize(value.state),
    };
  },
};
