// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";
/** Who holds an FQDN. Identity is filled in only for holders in the caller's own org. */
export interface CustomDomainHolder {
  /** Slug of the holding app. `None` for holders in another organization. */
  appSlug?: string | null | undefined;
  /** Console id of the holding app. `None` for holders in another organization. */
  containerAppId?: string | null | undefined;
  /**
   * Harbor the holding app lives in, needed to link to it. `None` for holders in
   * another organization.
   */
  harborSlug?: string | null | undefined;
  /** True when the holding app belongs to the caller's organization. */
  sameOrganization: boolean;
}

/** Converts `CustomDomainHolder` values from (`parse`) and to (`serialize`) their JSON form. */
export const CustomDomainHolderSerializer = {
  parse(json: any, path = "$"): CustomDomainHolder {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "app_slug",
        "container_app_id",
        "harbor_slug",
        "same_organization",
      ]),
      appSlug:
        json["app_slug"] != null
          ? decodeString(json["app_slug"], path, "app_slug")
          : json["app_slug"],
      containerAppId:
        json["container_app_id"] != null
          ? decodeString(json["container_app_id"], path, "container_app_id")
          : json["container_app_id"],
      harborSlug:
        json["harbor_slug"] != null
          ? decodeString(json["harbor_slug"], path, "harbor_slug")
          : json["harbor_slug"],
      sameOrganization: decodeBoolean(
        json["same_organization"],
        path,
        "same_organization"
      ),
    };
  },

  serialize(value: CustomDomainHolder): any {
    return {
      ...extraProperties(value, [
        "appSlug",
        "containerAppId",
        "harborSlug",
        "sameOrganization",
      ]),
      app_slug: value.appSlug,
      container_app_id: value.containerAppId,
      harbor_slug: value.harborSlug,
      same_organization: value.sameOrganization,
    };
  },
};
