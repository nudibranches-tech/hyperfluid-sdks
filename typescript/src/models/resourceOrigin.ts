// this file is @generated
import { extraProperties } from "../json.js";

export interface ResourceOrigin {
  deletionProtected: boolean;
  /** Extensible controller type: app_template, system, airflow, dagster, etc. */
  sourceType: string;
  /** Installation name or system component identifier, not a display name. */
  value: string;
}

/** Converts `ResourceOrigin` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResourceOriginSerializer = {
  parse(json: any): ResourceOrigin {
    return {
      ...extraProperties(json, ["deletion_protected", "source_type", "value"]),
      deletionProtected: json["deletion_protected"],
      sourceType: json["source_type"],
      value: json["value"],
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
