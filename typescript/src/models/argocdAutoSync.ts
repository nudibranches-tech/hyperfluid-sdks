// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath } from "../decode.js";
import {
  type ArgocdAutoSyncState,
  ArgocdAutoSyncStateSerializer,
} from "./argocdAutoSyncState.js";
import { type ArgocdPauseInfo, ArgocdPauseInfoSerializer } from "./argocdPauseInfo.js";

export interface ArgocdAutoSync {
  paused?: ArgocdPauseInfo | null | undefined;
  prune: boolean;
  selfHeal: boolean;
  state: ArgocdAutoSyncState | (string & {});
}

/** Converts `ArgocdAutoSync` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdAutoSyncSerializer = {
  parse(json: any, path = "$"): ArgocdAutoSync {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["paused", "prune", "self_heal", "state"]),
      paused:
        json["paused"] != null
          ? ArgocdPauseInfoSerializer.parse(json["paused"], decodePath(path, "paused"))
          : json["paused"],
      prune: decodeBoolean(json["prune"], path, "prune"),
      selfHeal: decodeBoolean(json["self_heal"], path, "self_heal"),
      state: ArgocdAutoSyncStateSerializer.parse(
        json["state"],
        decodePath(path, "state")
      ),
    };
  },

  serialize(value: ArgocdAutoSync): any {
    return {
      ...extraProperties(value, ["paused", "prune", "selfHeal", "state"]),
      paused:
        value.paused != null
          ? ArgocdPauseInfoSerializer.serialize(value.paused)
          : value.paused,
      prune: value.prune,
      self_heal: value.selfHeal,
      state: ArgocdAutoSyncStateSerializer.serialize(value.state),
    };
  },
};
