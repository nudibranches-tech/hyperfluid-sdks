// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import { type UpgradeTarget, UpgradeTargetSerializer } from "./upgradeTarget.js";

export interface DesignUpgradeRequest {
  target: UpgradeTarget;
}

/** Converts `DesignUpgradeRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const DesignUpgradeRequestSerializer = {
  parse(json: any, path = "$"): DesignUpgradeRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["target"]),
      target: UpgradeTargetSerializer.parse(json["target"], decodePath(path, "target")),
    };
  },

  serialize(value: DesignUpgradeRequest): any {
    return {
      ...extraProperties(value, ["target"]),
      target: UpgradeTargetSerializer.serialize(value.target),
    };
  },
};
