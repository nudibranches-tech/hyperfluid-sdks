// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath } from "../decode.js";
import {
  type InternetExposureState,
  InternetExposureStateSerializer,
} from "./internetExposureState.js";

export interface DataDockInternetExposureResponse {
  /**
   * What the platform resolves that to — the REQUESTED state. An unset toggle
   * resolves to `true`, so every Data Dock created before the toggle existed
   * stays public. Never render a security claim off this alone: it says what
   * was asked for, not what exists.
   */
  desiredExposed: boolean;
  /**
   * Whether the data dock is really reachable from the internet, as last applied. `null` on a
   * dock where it was never reported.
   */
  enforcedExposed?: boolean | null | undefined;
  /**
   * The spec value as written: `null` when the toggle was never set.
   * Distinguishing "never set" from "set to true" is what lets the platform
   * keep a resolved default out of the spec.
   */
  exposeToInternet?: boolean | null | undefined;
  state: InternetExposureState | (string & {});
}

/** Converts `DataDockInternetExposureResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const DataDockInternetExposureResponseSerializer = {
  parse(json: any, path = "$"): DataDockInternetExposureResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "desired_exposed",
        "enforced_exposed",
        "expose_to_internet",
        "state",
      ]),
      desiredExposed: decodeBoolean(json["desired_exposed"], path, "desired_exposed"),
      enforcedExposed:
        json["enforced_exposed"] != null
          ? decodeBoolean(json["enforced_exposed"], path, "enforced_exposed")
          : json["enforced_exposed"],
      exposeToInternet:
        json["expose_to_internet"] != null
          ? decodeBoolean(json["expose_to_internet"], path, "expose_to_internet")
          : json["expose_to_internet"],
      state: InternetExposureStateSerializer.parse(
        json["state"],
        decodePath(path, "state")
      ),
    };
  },

  serialize(value: DataDockInternetExposureResponse): any {
    return {
      ...extraProperties(value, [
        "desiredExposed",
        "enforcedExposed",
        "exposeToInternet",
        "state",
      ]),
      desired_exposed: value.desiredExposed,
      enforced_exposed: value.enforcedExposed,
      expose_to_internet: value.exposeToInternet,
      state: InternetExposureStateSerializer.serialize(value.state),
    };
  },
};
