// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** A new credential, for the target the caller saw. */
export interface SetMcpCredentialBody {
  /**
   * `target_generation` of the screen the token was typed in. Another current
   * value refuses it: the token would go to another address.
   */
  targetGeneration: number;
  /** Sent as `Authorization: Bearer`. Never answered back. */
  token: string;
}

/** Converts `SetMcpCredentialBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetMcpCredentialBodySerializer = {
  parse(json: any, path = "$"): SetMcpCredentialBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["target_generation", "token"]),
      targetGeneration: decodeInteger(
        json["target_generation"],
        path,
        "target_generation"
      ),
      token: decodeString(json["token"], path, "token"),
    };
  },

  serialize(value: SetMcpCredentialBody): any {
    return {
      ...extraProperties(value, ["targetGeneration", "token"]),
      target_generation: value.targetGeneration,
      token: value.token,
    };
  },
};
