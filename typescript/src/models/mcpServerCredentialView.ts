// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type McpCredentialMode,
  McpCredentialModeSerializer,
} from "./mcpCredentialMode.js";
import {
  type McpCredentialState,
  McpCredentialStateSerializer,
} from "./mcpCredentialState.js";

export interface McpServerCredentialView {
  /** Address the stored credential is sent to, for a public server. */
  enteredFor?: string | null | undefined;
  mode: McpCredentialMode | (string & {});
  /** Address one entered now would be sent to. */
  origin?: string | null | undefined;
  state: McpCredentialState | (string & {});
}

/** Converts `McpServerCredentialView` values from (`parse`) and to (`serialize`) their JSON form. */
export const McpServerCredentialViewSerializer = {
  parse(json: any, path = "$"): McpServerCredentialView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["entered_for", "mode", "origin", "state"]),
      enteredFor:
        json["entered_for"] != null
          ? decodeString(json["entered_for"], path, "entered_for")
          : json["entered_for"],
      mode: McpCredentialModeSerializer.parse(json["mode"], decodePath(path, "mode")),
      origin:
        json["origin"] != null
          ? decodeString(json["origin"], path, "origin")
          : json["origin"],
      state: McpCredentialStateSerializer.parse(json["state"], decodePath(path, "state")),
    };
  },

  serialize(value: McpServerCredentialView): any {
    return {
      ...extraProperties(value, ["enteredFor", "mode", "origin", "state"]),
      entered_for: value.enteredFor,
      mode: McpCredentialModeSerializer.serialize(value.mode),
      origin: value.origin,
      state: McpCredentialStateSerializer.serialize(value.state),
    };
  },
};
