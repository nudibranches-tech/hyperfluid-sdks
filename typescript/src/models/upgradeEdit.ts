// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type UpgradeTarget, UpgradeTargetSerializer } from "./upgradeTarget.js";
/**
 * "Upgrade Yggdrasil UI 1.0 → 1.1": a version the platform offers over the one the product's
 * `yggdrasil.yaml` names, proposed with a product-wide look. It writes no Spec item: kept, it
 * becomes part of the Task the instruction builds.
 */
export interface UpgradeEdit {
  /** The version the product names now. */
  from: string;
  /** The name the platform gives it (`Yggdrasil UI`). */
  name: string;
  target: UpgradeTarget | (string & {});
  /** The version offered. */
  to: string;
}

/** Converts `UpgradeEdit` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpgradeEditSerializer = {
  parse(json: any, path = "$"): UpgradeEdit {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["from", "name", "target", "to"]),
      from: decodeString(json["from"], path, "from"),
      name: decodeString(json["name"], path, "name"),
      target: UpgradeTargetSerializer.parse(json["target"], decodePath(path, "target")),
      to: decodeString(json["to"], path, "to"),
    };
  },

  serialize(value: UpgradeEdit): any {
    return {
      ...extraProperties(value, ["from", "name", "target", "to"]),
      from: value.from,
      name: value.name,
      target: UpgradeTargetSerializer.serialize(value.target),
      to: value.to,
    };
  },
};
