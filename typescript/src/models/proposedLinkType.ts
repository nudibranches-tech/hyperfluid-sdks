// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * One proposed [`LinkType`], with its endpoints named by `api_name` (not
 * `Uuid` — those don't exist yet) so it can only ever reference an object
 * type present in the same proposal.
 */
export interface ProposedLinkType {
  apiName: string;
  /**
   * One of [`LINK_CARDINALITIES`] — re-validated by both
   * `OntologyCopilotService::generate` and `apply_proposal`; an invalid
   * value is dropped, never trusted as-is.
   */
  cardinality: string;
  description?: string | null | undefined;
  displayName: string;
  sourceObjectType: string;
  sourceProperty?: string | null | undefined;
  targetObjectType: string;
  targetProperty?: string | null | undefined;
}

/** Converts `ProposedLinkType` values from (`parse`) and to (`serialize`) their JSON form. */
export const ProposedLinkTypeSerializer = {
  parse(json: any, path = "$"): ProposedLinkType {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "api_name",
        "cardinality",
        "description",
        "display_name",
        "source_object_type",
        "source_property",
        "target_object_type",
        "target_property",
      ]),
      apiName: decodeString(json["api_name"], path, "api_name"),
      cardinality: decodeString(json["cardinality"], path, "cardinality"),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      displayName: decodeString(json["display_name"], path, "display_name"),
      sourceObjectType: decodeString(
        json["source_object_type"],
        path,
        "source_object_type"
      ),
      sourceProperty:
        json["source_property"] != null
          ? decodeString(json["source_property"], path, "source_property")
          : json["source_property"],
      targetObjectType: decodeString(
        json["target_object_type"],
        path,
        "target_object_type"
      ),
      targetProperty:
        json["target_property"] != null
          ? decodeString(json["target_property"], path, "target_property")
          : json["target_property"],
    };
  },

  serialize(value: ProposedLinkType): any {
    return {
      ...extraProperties(value, [
        "apiName",
        "cardinality",
        "description",
        "displayName",
        "sourceObjectType",
        "sourceProperty",
        "targetObjectType",
        "targetProperty",
      ]),
      api_name: value.apiName,
      cardinality: value.cardinality,
      description: value.description,
      display_name: value.displayName,
      source_object_type: value.sourceObjectType,
      source_property: value.sourceProperty,
      target_object_type: value.targetObjectType,
      target_property: value.targetProperty,
    };
  },
};
