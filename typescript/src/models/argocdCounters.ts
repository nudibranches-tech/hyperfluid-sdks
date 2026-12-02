// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";

export interface ArgocdCounters {
  failing: number;
  outOfSync: number;
  paused: number;
  synced: number;
  total: number;
}

/** Converts `ArgocdCounters` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdCountersSerializer = {
  parse(json: any, path = "$"): ArgocdCounters {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["failing", "out_of_sync", "paused", "synced", "total"]),
      failing: decodeInteger(json["failing"], path, "failing"),
      outOfSync: decodeInteger(json["out_of_sync"], path, "out_of_sync"),
      paused: decodeInteger(json["paused"], path, "paused"),
      synced: decodeInteger(json["synced"], path, "synced"),
      total: decodeInteger(json["total"], path, "total"),
    };
  },

  serialize(value: ArgocdCounters): any {
    return {
      ...extraProperties(value, ["failing", "outOfSync", "paused", "synced", "total"]),
      failing: value.failing,
      out_of_sync: value.outOfSync,
      paused: value.paused,
      synced: value.synced,
      total: value.total,
    };
  },
};
