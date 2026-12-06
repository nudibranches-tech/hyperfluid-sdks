// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";
/**
 * An environment was labelled, or its discoverability changed (ADR-0077
 * cycle 2, B22). The label is organizational metadata, never a guess.
 */
export interface EnvironmentClassifiedLog {
  /** `user:<id>` or `service_account:<id>` of whoever made the change. */
  changedBy: string;
  /** The label after, absent when it was cleared. */
  classification?: string | null | undefined;
  discoverable: boolean;
  harborId: string;
  organizationId: string;
  /**
   * The label before (`production`, `staging`, `development`, `regulated`),
   * absent when the environment was unlabelled.
   */
  previousClassification?: string | null | undefined;
  previousDiscoverable: boolean;
}

/** Converts `EnvironmentClassifiedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const EnvironmentClassifiedLogSerializer = {
  parse(json: any, path = "$"): EnvironmentClassifiedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "changed_by",
        "classification",
        "discoverable",
        "harbor_id",
        "organization_id",
        "previous_classification",
        "previous_discoverable",
      ]),
      changedBy: decodeString(json["changed_by"], path, "changed_by"),
      classification:
        json["classification"] != null
          ? decodeString(json["classification"], path, "classification")
          : json["classification"],
      discoverable: decodeBoolean(json["discoverable"], path, "discoverable"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      previousClassification:
        json["previous_classification"] != null
          ? decodeString(json["previous_classification"], path, "previous_classification")
          : json["previous_classification"],
      previousDiscoverable: decodeBoolean(
        json["previous_discoverable"],
        path,
        "previous_discoverable"
      ),
    };
  },

  serialize(value: EnvironmentClassifiedLog): any {
    return {
      ...extraProperties(value, [
        "changedBy",
        "classification",
        "discoverable",
        "harborId",
        "organizationId",
        "previousClassification",
        "previousDiscoverable",
      ]),
      changed_by: value.changedBy,
      classification: value.classification,
      discoverable: value.discoverable,
      harbor_id: value.harborId,
      organization_id: value.organizationId,
      previous_classification: value.previousClassification,
      previous_discoverable: value.previousDiscoverable,
    };
  },
};
