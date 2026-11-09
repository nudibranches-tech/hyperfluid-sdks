// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type AppInstanceCustomDomain,
  AppInstanceCustomDomainSerializer,
} from "./appInstanceCustomDomain.js";

export interface CreateAppInstanceCrdRequestBody {
  /**
   * Custom domains to attach at install time, each to the template's public
   * ContainerApp (a `ContainerApp` component declaring `network.host`) it
   * names. Optional, at most 8.
   *
   * An initial value: the operator adds them once, after which each app's
   * Network tab owns its list. Each must be covered by a verified domain
   * (Organization → Domains) and not be used by another app, exactly as on
   * the Network tab.
   */
  customDomains?: AppInstanceCustomDomain[] | undefined;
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
        "custom_domains",
        "parameters",
        "slug",
        "template_name",
        "template_version",
      ]),
      customDomains:
        json["custom_domains"] != null
          ? decodeList(
              json["custom_domains"],
              path,
              "custom_domains",
              (item: any, p: string, i: number) =>
                AppInstanceCustomDomainSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      parameters: json["parameters"],
      slug: decodeString(json["slug"], path, "slug"),
      templateName: decodeString(json["template_name"], path, "template_name"),
      templateVersion: decodeString(json["template_version"], path, "template_version"),
    };
  },

  serialize(value: CreateAppInstanceCrdRequestBody): any {
    return {
      ...extraProperties(value, [
        "customDomains",
        "parameters",
        "slug",
        "templateName",
        "templateVersion",
      ]),
      custom_domains:
        value.customDomains != null
          ? value.customDomains.map((item: any) =>
              AppInstanceCustomDomainSerializer.serialize(item)
            )
          : undefined,
      parameters: value.parameters,
      slug: value.slug,
      template_name: value.templateName,
      template_version: value.templateVersion,
    };
  },
};
