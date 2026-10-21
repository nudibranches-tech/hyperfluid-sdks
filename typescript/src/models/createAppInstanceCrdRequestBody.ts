// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface CreateAppInstanceCrdRequestBody {
  /**
   * Concrete parameter values. Keys must match `AppTemplate.spec.parameters[*].name`.
   * Validation against the declared parameter schema happens in the operator.
   */
  parameters?: unknown | undefined;
  /**
   * DNS-1123 slug — also the CRD object name in the org namespace, and the
   * initial display name (override later via `PATCH .../app-instances/{slug}`).
   */
  slug: string;
  /** Name of the `AppTemplate` to instantiate. */
  templateName: string;
  /** Semver version declared in `AppTemplate.spec.metadata.version`. */
  templateVersion: string;
}

/** Converts `CreateAppInstanceCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateAppInstanceCrdRequestBodySerializer = {
  parse(json: any, path = "$"): CreateAppInstanceCrdRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "parameters",
        "slug",
        "template_name",
        "template_version",
      ]),
      parameters: json["parameters"],
      slug: decodeString(json["slug"], path, "slug"),
      templateName: decodeString(json["template_name"], path, "template_name"),
      templateVersion: decodeString(json["template_version"], path, "template_version"),
    };
  },

  serialize(value: CreateAppInstanceCrdRequestBody): any {
    return {
      ...extraProperties(value, [
        "parameters",
        "slug",
        "templateName",
        "templateVersion",
      ]),
      parameters: value.parameters,
      slug: value.slug,
      template_name: value.templateName,
      template_version: value.templateVersion,
    };
  },
};
