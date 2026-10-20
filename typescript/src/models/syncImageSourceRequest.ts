// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject } from "../decode.js";

export interface SyncImageSourceRequest {
  /**
   * Deploy the highest matching tag even when it is lower than the running
   * one: the explicit click a downgrade needs.
   */
  allowDowngrade?: boolean | null | undefined;
}

/** Converts `SyncImageSourceRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const SyncImageSourceRequestSerializer = {
  parse(json: any, path = "$"): SyncImageSourceRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["allow_downgrade"]),
      allowDowngrade:
        json["allow_downgrade"] != null
          ? decodeBoolean(json["allow_downgrade"], path, "allow_downgrade")
          : json["allow_downgrade"],
    };
  },

  serialize(value: SyncImageSourceRequest): any {
    return {
      ...extraProperties(value, ["allowDowngrade"]),
      allow_downgrade: value.allowDowngrade,
    };
  },
};
