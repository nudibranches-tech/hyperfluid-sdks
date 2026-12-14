// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** How a Screen looks in one situation, and how that situation is reached. */
export interface ScreenState {
  /** The Role id it is seen as (`read_only`). */
  as?: string | null | undefined;
  /** The API path that fails in this state. */
  fail?: string | null | undefined;
  /** The data it is shown with. */
  given?: string | null | undefined;
  /** `default`, `empty`, `loading`, `error`, `read_only` or a snake_case name. */
  state: string;
}

/** Converts `ScreenState` values from (`parse`) and to (`serialize`) their JSON form. */
export const ScreenStateSerializer = {
  parse(json: any, path = "$"): ScreenState {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["as", "fail", "given", "state"]),
      as: json["as"] != null ? decodeString(json["as"], path, "as") : json["as"],
      fail:
        json["fail"] != null ? decodeString(json["fail"], path, "fail") : json["fail"],
      given:
        json["given"] != null
          ? decodeString(json["given"], path, "given")
          : json["given"],
      state: decodeString(json["state"], path, "state"),
    };
  },

  serialize(value: ScreenState): any {
    return {
      ...extraProperties(value, ["as", "fail", "given", "state"]),
      as: value.as,
      fail: value.fail,
      given: value.given,
      state: value.state,
    };
  },
};
