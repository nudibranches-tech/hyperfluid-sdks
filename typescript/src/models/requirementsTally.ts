// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
/**
 * The evidence a release holds for its Spec's Examples, counted from what was recorded, never
 * assumed. A count that was not recorded is absent (the console shows "—"), never 0 and never
 * "all".
 */
export interface RequirementsTally {
  /** Examples the sign-off accepted without a check; absent before the sign-off. */
  acceptedUnchecked?: number | null | undefined;
  /**
   * Examples a Staging check ran against this release, and how many of them passed; absent when
   * no run of this release was recorded.
   */
  checkedOnStaging?: number | null | undefined;
  /** The Examples of the Spec version the release is made of. */
  examples?: number | undefined;
  passingOnStaging?: number | null | undefined;
  /**
   * Examples with a passing test in the release's Build (W1-C binds tests to Examples; absent
   * until then).
   */
  passingTests?: number | null | undefined;
}

/** Converts `RequirementsTally` values from (`parse`) and to (`serialize`) their JSON form. */
export const RequirementsTallySerializer = {
  parse(json: any, path = "$"): RequirementsTally {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "accepted_unchecked",
        "checked_on_staging",
        "examples",
        "passing_on_staging",
        "passing_tests",
      ]),
      acceptedUnchecked:
        json["accepted_unchecked"] != null
          ? decodeInteger(json["accepted_unchecked"], path, "accepted_unchecked")
          : json["accepted_unchecked"],
      checkedOnStaging:
        json["checked_on_staging"] != null
          ? decodeInteger(json["checked_on_staging"], path, "checked_on_staging")
          : json["checked_on_staging"],
      examples:
        json["examples"] != null
          ? decodeInteger(json["examples"], path, "examples")
          : undefined,
      passingOnStaging:
        json["passing_on_staging"] != null
          ? decodeInteger(json["passing_on_staging"], path, "passing_on_staging")
          : json["passing_on_staging"],
      passingTests:
        json["passing_tests"] != null
          ? decodeInteger(json["passing_tests"], path, "passing_tests")
          : json["passing_tests"],
    };
  },

  serialize(value: RequirementsTally): any {
    return {
      ...extraProperties(value, [
        "acceptedUnchecked",
        "checkedOnStaging",
        "examples",
        "passingOnStaging",
        "passingTests",
      ]),
      accepted_unchecked: value.acceptedUnchecked,
      checked_on_staging: value.checkedOnStaging,
      examples: value.examples,
      passing_on_staging: value.passingOnStaging,
      passing_tests: value.passingTests,
    };
  },
};
