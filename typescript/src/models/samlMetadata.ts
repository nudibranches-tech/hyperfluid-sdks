// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type SamlNameIdFormat, SamlNameIdFormatSerializer } from "./samlNameIdFormat.js";
/** What a SAML metadata document says about the provider, to prefill a form. */
export interface SamlMetadata {
  idpEntityId?: string | null | undefined;
  nameIdFormat?: (SamlNameIdFormat | (string & {})) | null | undefined;
  /** Base64 DER bodies. */
  signingCertificates: string[];
  singleLogoutServiceUrl?: string | null | undefined;
  singleSignOnServiceUrl?: string | null | undefined;
}

/** Converts `SamlMetadata` values from (`parse`) and to (`serialize`) their JSON form. */
export const SamlMetadataSerializer = {
  parse(json: any, path = "$"): SamlMetadata {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "idp_entity_id",
        "name_id_format",
        "signing_certificates",
        "single_logout_service_url",
        "single_sign_on_service_url",
      ]),
      idpEntityId:
        json["idp_entity_id"] != null
          ? decodeString(json["idp_entity_id"], path, "idp_entity_id")
          : json["idp_entity_id"],
      nameIdFormat:
        json["name_id_format"] != null
          ? SamlNameIdFormatSerializer.parse(
              json["name_id_format"],
              decodePath(path, "name_id_format")
            )
          : json["name_id_format"],
      signingCertificates: decodeList(
        json["signing_certificates"],
        path,
        "signing_certificates",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      singleLogoutServiceUrl:
        json["single_logout_service_url"] != null
          ? decodeString(
              json["single_logout_service_url"],
              path,
              "single_logout_service_url"
            )
          : json["single_logout_service_url"],
      singleSignOnServiceUrl:
        json["single_sign_on_service_url"] != null
          ? decodeString(
              json["single_sign_on_service_url"],
              path,
              "single_sign_on_service_url"
            )
          : json["single_sign_on_service_url"],
    };
  },

  serialize(value: SamlMetadata): any {
    return {
      ...extraProperties(value, [
        "idpEntityId",
        "nameIdFormat",
        "signingCertificates",
        "singleLogoutServiceUrl",
        "singleSignOnServiceUrl",
      ]),
      idp_entity_id: value.idpEntityId,
      name_id_format:
        value.nameIdFormat != null
          ? SamlNameIdFormatSerializer.serialize(value.nameIdFormat)
          : value.nameIdFormat,
      signing_certificates: value.signingCertificates,
      single_logout_service_url: value.singleLogoutServiceUrl,
      single_sign_on_service_url: value.singleSignOnServiceUrl,
    };
  },
};
