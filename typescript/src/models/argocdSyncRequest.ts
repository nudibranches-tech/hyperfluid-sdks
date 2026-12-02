// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject } from "../decode.js";

export interface ArgocdSyncRequest {
  /** Delete the resources Git no longer has. */
  prune?: boolean | undefined;
}

/** Converts `ArgocdSyncRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdSyncRequestSerializer = {
  parse(json: any, path = "$"): ArgocdSyncRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["prune"]),
      prune:
        json["prune"] != null ? decodeBoolean(json["prune"], path, "prune") : undefined,
    };
  },

  serialize(value: ArgocdSyncRequest): any {
    return {
      ...extraProperties(value, ["prune"]),
      prune: value.prune,
    };
  },
};
