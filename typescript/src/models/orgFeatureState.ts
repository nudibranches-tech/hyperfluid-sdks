// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath } from "../decode.js";
import { type OrgFeature, OrgFeatureSerializer } from "./orgFeature.js";

export interface OrgFeatureState {
  /**
   * Whether this deployment ships the product at all: its own Helm switch
   * and every switch of what it requires, transitively, are on. A product
   * that is not `available` cannot be requested (`FEATURE_UNAVAILABLE`);
   * one that is `available` but not `enabled` can (ADR-0077).
   */
  available: boolean;
  enabled: boolean;
  feature: OrgFeature | (string & {});
  /**
   * Whether the organization may ask for the product through an access
   * request (ADR-0077): false for a product only a platform admin turns on
   * from the cockpit, or one that needs such a product the org lacks. The
   * console shows no request form and no locked entry for it.
   */
  requestable: boolean;
}

/** Converts `OrgFeatureState` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrgFeatureStateSerializer = {
  parse(json: any, path = "$"): OrgFeatureState {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["available", "enabled", "feature", "requestable"]),
      available: decodeBoolean(json["available"], path, "available"),
      enabled: decodeBoolean(json["enabled"], path, "enabled"),
      feature: OrgFeatureSerializer.parse(json["feature"], decodePath(path, "feature")),
      requestable: decodeBoolean(json["requestable"], path, "requestable"),
    };
  },

  serialize(value: OrgFeatureState): any {
    return {
      ...extraProperties(value, ["available", "enabled", "feature", "requestable"]),
      available: value.available,
      enabled: value.enabled,
      feature: OrgFeatureSerializer.serialize(value.feature),
      requestable: value.requestable,
    };
  },
};
