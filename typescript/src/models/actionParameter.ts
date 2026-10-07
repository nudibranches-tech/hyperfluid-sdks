// this file is @generated
import { extraProperties } from "../json.js";
/**
 * One declared parameter of an [`ActionType`] — a named input mapped to a
 * backing column *through* a property of the target object type
 * (`property_api_name`), never a raw column. At execution the property
 * resolves to its `source_column` + `data_type`, and the caller-supplied
 * value is rendered to a typed SQL literal — the only way a value enters DML.
 */
export interface ActionParameter {
  /** Machine name the caller uses as the key in `ExecuteActionRequest.parameters`. */
  apiName: string;
  /**
   * Semantic type driving literal rendering (string/integer/double/...),
   * re-derived from the resolved property at execution time; carried here so
   * the definition is self-describing.
   */
  dataType: string;
  displayName: string;
  /**
   * The target object type's property this parameter writes — resolved to a
   * physical `source_column` at execution time.
   */
  propertyApiName: string;
  required?: boolean | undefined;
}

/** Converts `ActionParameter` values from (`parse`) and to (`serialize`) their JSON form. */
export const ActionParameterSerializer = {
  parse(json: any): ActionParameter {
    return {
      ...extraProperties(json, [
        "api_name",
        "data_type",
        "display_name",
        "property_api_name",
        "required",
      ]),
      apiName: json["api_name"],
      dataType: json["data_type"],
      displayName: json["display_name"],
      propertyApiName: json["property_api_name"],
      required: json["required"],
    };
  },

  serialize(value: ActionParameter): any {
    return {
      ...extraProperties(value, [
        "apiName",
        "dataType",
        "displayName",
        "propertyApiName",
        "required",
      ]),
      api_name: value.apiName,
      data_type: value.dataType,
      display_name: value.displayName,
      property_api_name: value.propertyApiName,
      required: value.required,
    };
  },
};
