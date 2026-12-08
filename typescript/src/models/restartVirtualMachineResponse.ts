// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface RestartVirtualMachineResponse {
  /**
   * The token written to `spec.restartRequest`. The restart is handled
   * once the operator stamps it on the virtual machine it runs.
   */
  restartRequest: string;
}

/** Converts `RestartVirtualMachineResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RestartVirtualMachineResponseSerializer = {
  parse(json: any, path = "$"): RestartVirtualMachineResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["restart_request"]),
      restartRequest: decodeString(json["restart_request"], path, "restart_request"),
    };
  },

  serialize(value: RestartVirtualMachineResponse): any {
    return {
      ...extraProperties(value, ["restartRequest"]),
      restart_request: value.restartRequest,
    };
  },
};
