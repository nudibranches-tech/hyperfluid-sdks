// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";

export interface ResourceOrigin {
  deletionProtected: boolean;
  /** Extensible controller type: app_template, system, airflow, etc. */
  sourceType: string;
  /** Installation name or system component identifier, not a display name. */
  value: string;
}

/** Converts `ResourceOrigin` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResourceOriginSerializer = {
  parse(json: any, path = "$"): ResourceOrigin {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["deletion_protected", "source_type", "value"]),
      deletionProtected: decodeBoolean(
        json["deletion_protected"],
        path,
        "deletion_protected"
      ),
      sourceType: decodeString(json["source_type"], path, "source_type"),
      value: decodeString(json["value"], path, "value"),
    };
  },

  serialize(value: ResourceOrigin): any {
    return {
      ...extraProperties(value, ["deletionProtected", "sourceType", "value"]),
      deletion_protected: value.deletionProtected,
      source_type: value.sourceType,
      value: value.value,
    };
  },
};
