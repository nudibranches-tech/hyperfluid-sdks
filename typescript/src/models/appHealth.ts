// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath } from "../decode.js";
import { type AppHealthState, AppHealthStateSerializer } from "./appHealthState.js";
/** How the version in use runs, and since when it is down when its status says. */
export interface AppHealth {
  /**
   * On `down`: when the app stopped being ready, as its status records it; absent when it
   * records none (an app that is gone).
   */
  since?: Date | null | undefined;
  state: AppHealthState | (string & {});
}

/** Converts `AppHealth` values from (`parse`) and to (`serialize`) their JSON form. */
export const AppHealthSerializer = {
  parse(json: any, path = "$"): AppHealth {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["since", "state"]),
      since:
        json["since"] != null
          ? decodeDateTime(json["since"], path, "since")
          : json["since"],
      state: AppHealthStateSerializer.parse(json["state"], decodePath(path, "state")),
    };
  },

  serialize(value: AppHealth): any {
    return {
      ...extraProperties(value, ["since", "state"]),
      since: value.since,
      state: AppHealthStateSerializer.serialize(value.state),
    };
  },
};
