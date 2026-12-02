// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeDateTime, decodeObject, decodeString } from "../decode.js";

export interface ArgocdLastSync {
  at: Date;
  automated: boolean;
  revision?: string | null | undefined;
}

/** Converts `ArgocdLastSync` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdLastSyncSerializer = {
  parse(json: any, path = "$"): ArgocdLastSync {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["at", "automated", "revision"]),
      at: decodeDateTime(json["at"], path, "at"),
      automated: decodeBoolean(json["automated"], path, "automated"),
      revision:
        json["revision"] != null
          ? decodeString(json["revision"], path, "revision")
          : json["revision"],
    };
  },

  serialize(value: ArgocdLastSync): any {
    return {
      ...extraProperties(value, ["at", "automated", "revision"]),
      at: value.at,
      automated: value.automated,
      revision: value.revision,
    };
  },
};
