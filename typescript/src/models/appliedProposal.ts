// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
/**
 * Result of persisting an [`OntologyProposal`] — counts only, not the
 * created rows themselves (the caller re-lists if it needs them). An
 * existing `api_name` (object type or link type) is skipped rather than
 * failing the whole batch, so re-applying a proposal after editing it is
 * safe.
 */
export interface AppliedProposal {
  linkTypesCreated: number;
  linkTypesSkipped: number;
  objectTypesCreated: number;
  objectTypesSkipped: number;
  propertiesCreated: number;
  /**
   * Properties dropped by the apply-side sanitation (invalid `api_name`,
   * or belonging to a dropped object type).
   */
  propertiesSkipped: number;
}

/** Converts `AppliedProposal` values from (`parse`) and to (`serialize`) their JSON form. */
export const AppliedProposalSerializer = {
  parse(json: any, path = "$"): AppliedProposal {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "link_types_created",
        "link_types_skipped",
        "object_types_created",
        "object_types_skipped",
        "properties_created",
        "properties_skipped",
      ]),
      linkTypesCreated: decodeInteger(
        json["link_types_created"],
        path,
        "link_types_created"
      ),
      linkTypesSkipped: decodeInteger(
        json["link_types_skipped"],
        path,
        "link_types_skipped"
      ),
      objectTypesCreated: decodeInteger(
        json["object_types_created"],
        path,
        "object_types_created"
      ),
      objectTypesSkipped: decodeInteger(
        json["object_types_skipped"],
        path,
        "object_types_skipped"
      ),
      propertiesCreated: decodeInteger(
        json["properties_created"],
        path,
        "properties_created"
      ),
      propertiesSkipped: decodeInteger(
        json["properties_skipped"],
        path,
        "properties_skipped"
      ),
    };
  },

  serialize(value: AppliedProposal): any {
    return {
      ...extraProperties(value, [
        "linkTypesCreated",
        "linkTypesSkipped",
        "objectTypesCreated",
        "objectTypesSkipped",
        "propertiesCreated",
        "propertiesSkipped",
      ]),
      link_types_created: value.linkTypesCreated,
      link_types_skipped: value.linkTypesSkipped,
      object_types_created: value.objectTypesCreated,
      object_types_skipped: value.objectTypesSkipped,
      properties_created: value.propertiesCreated,
      properties_skipped: value.propertiesSkipped,
    };
  },
};
