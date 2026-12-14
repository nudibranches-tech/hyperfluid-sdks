// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";
/** A model resource as a rule sees it. */
export interface ModelFact {
  /** The model its config names; absent when it lets the platform pick one for its purpose. */
  declared?: string | null | undefined;
  /**
   * Served by an outside provider, as the organization's catalog declares its models (served or
   * not right now). A model the catalog does not declare, or a catalog that could not be read,
   * counts as outside: the rule asks rather than guesses.
   */
  external: boolean;
  /**
   * The model it resolves to with the organization's offer now, for display; absent when none
   * fits. Never part of what an approval binds to: a model going down does not move it.
   */
  model?: string | null | undefined;
  /** What it is for (`chat`, `ocr`...); absent when its config does not read. */
  purpose?: string | null | undefined;
  /** The resource id. */
  resource: string;
}

/** Converts `ModelFact` values from (`parse`) and to (`serialize`) their JSON form. */
export const ModelFactSerializer = {
  parse(json: any, path = "$"): ModelFact {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["declared", "external", "model", "purpose", "resource"]),
      declared:
        json["declared"] != null
          ? decodeString(json["declared"], path, "declared")
          : json["declared"],
      external: decodeBoolean(json["external"], path, "external"),
      model:
        json["model"] != null
          ? decodeString(json["model"], path, "model")
          : json["model"],
      purpose:
        json["purpose"] != null
          ? decodeString(json["purpose"], path, "purpose")
          : json["purpose"],
      resource: decodeString(json["resource"], path, "resource"),
    };
  },

  serialize(value: ModelFact): any {
    return {
      ...extraProperties(value, ["declared", "external", "model", "purpose", "resource"]),
      declared: value.declared,
      external: value.external,
      model: value.model,
      purpose: value.purpose,
      resource: value.resource,
    };
  },
};
