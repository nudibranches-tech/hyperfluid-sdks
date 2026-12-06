// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath } from "../decode.js";
import { type EnvironmentLabel, EnvironmentLabelSerializer } from "./environmentLabel.js";
/** What an organization says about an environment. */
export interface EnvironmentGovernance {
  classification?: EnvironmentLabel | null | undefined;
  /**
   * Whether members of the organization may find the environment by name in
   * the directory, to ask for access to it.
   */
  discoverable: boolean;
}

/** Converts `EnvironmentGovernance` values from (`parse`) and to (`serialize`) their JSON form. */
export const EnvironmentGovernanceSerializer = {
  parse(json: any, path = "$"): EnvironmentGovernance {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["classification", "discoverable"]),
      classification:
        json["classification"] != null
          ? EnvironmentLabelSerializer.parse(
              json["classification"],
              decodePath(path, "classification")
            )
          : json["classification"],
      discoverable: decodeBoolean(json["discoverable"], path, "discoverable"),
    };
  },

  serialize(value: EnvironmentGovernance): any {
    return {
      ...extraProperties(value, ["classification", "discoverable"]),
      classification:
        value.classification != null
          ? EnvironmentLabelSerializer.serialize(value.classification)
          : value.classification,
      discoverable: value.discoverable,
    };
  },
};
