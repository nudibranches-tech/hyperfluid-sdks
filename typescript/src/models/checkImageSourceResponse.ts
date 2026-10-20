// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface CheckImageSourceResponse {
  /**
   * The `hyperfluid.nudibranches.tech/check-requested-at` annotation
   * written on the ContainerApp.
   */
  requestedAt: string;
}

/** Converts `CheckImageSourceResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CheckImageSourceResponseSerializer = {
  parse(json: any, path = "$"): CheckImageSourceResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["requested_at"]),
      requestedAt: decodeString(json["requested_at"], path, "requested_at"),
    };
  },

  serialize(value: CheckImageSourceResponse): any {
    return {
      ...extraProperties(value, ["requestedAt"]),
      requested_at: value.requestedAt,
    };
  },
};
