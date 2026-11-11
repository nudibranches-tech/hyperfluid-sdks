// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type SamlNameIdFormat, SamlNameIdFormatSerializer } from "./samlNameIdFormat.js";
/** A SAML 2.0 upstream provider (Microsoft Entra ID, ADFS, Okta…). */
export interface SamlSettings {
  /** Assertion attribute imported as the user's email. */
  emailAttribute?: string | null | undefined;
  firstNameAttribute?: string | null | undefined;
  /** The upstream provider's entity ID (Entra: `https://sts.windows.net/<tenant>/`). */
  idpEntityId: string;
  lastNameAttribute?: string | null | undefined;
  nameIdFormat?: SamlNameIdFormat | null | undefined;
  /** Assertion attribute identifying the user. Absent means the Subject NameID. */
  principalAttribute?: string | null | undefined;
  /**
   * X.509 certificates the assertions are signed with, as PEM or base64 DER.
   * At least one: unsigned assertions are refused. Read back as base64 DER.
   */
  signingCertificates: string[];
  singleLogoutServiceUrl?: string | null | undefined;
  singleSignOnServiceUrl: string;
  /**
   * Entity ID presented to the provider. Absent means the organization realm's
   * issuer URL (`<keycloak>/realms/<organization>`).
   */
  spEntityId?: string | null | undefined;
}

/** Converts `SamlSettings` values from (`parse`) and to (`serialize`) their JSON form. */
export const SamlSettingsSerializer = {
  parse(json: any, path = "$"): SamlSettings {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "email_attribute",
        "first_name_attribute",
        "idp_entity_id",
        "last_name_attribute",
        "name_id_format",
        "principal_attribute",
        "signing_certificates",
        "single_logout_service_url",
        "single_sign_on_service_url",
        "sp_entity_id",
      ]),
      emailAttribute:
        json["email_attribute"] != null
          ? decodeString(json["email_attribute"], path, "email_attribute")
          : json["email_attribute"],
      firstNameAttribute:
        json["first_name_attribute"] != null
          ? decodeString(json["first_name_attribute"], path, "first_name_attribute")
          : json["first_name_attribute"],
      idpEntityId: decodeString(json["idp_entity_id"], path, "idp_entity_id"),
      lastNameAttribute:
        json["last_name_attribute"] != null
          ? decodeString(json["last_name_attribute"], path, "last_name_attribute")
          : json["last_name_attribute"],
      nameIdFormat:
        json["name_id_format"] != null
          ? SamlNameIdFormatSerializer.parse(
              json["name_id_format"],
              decodePath(path, "name_id_format")
            )
          : json["name_id_format"],
      principalAttribute:
        json["principal_attribute"] != null
          ? decodeString(json["principal_attribute"], path, "principal_attribute")
          : json["principal_attribute"],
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
      singleSignOnServiceUrl: decodeString(
        json["single_sign_on_service_url"],
        path,
        "single_sign_on_service_url"
      ),
      spEntityId:
        json["sp_entity_id"] != null
          ? decodeString(json["sp_entity_id"], path, "sp_entity_id")
          : json["sp_entity_id"],
    };
  },

  serialize(value: SamlSettings): any {
    return {
      ...extraProperties(value, [
        "emailAttribute",
        "firstNameAttribute",
        "idpEntityId",
        "lastNameAttribute",
        "nameIdFormat",
        "principalAttribute",
        "signingCertificates",
        "singleLogoutServiceUrl",
        "singleSignOnServiceUrl",
        "spEntityId",
      ]),
      email_attribute: value.emailAttribute,
      first_name_attribute: value.firstNameAttribute,
      idp_entity_id: value.idpEntityId,
      last_name_attribute: value.lastNameAttribute,
      name_id_format:
        value.nameIdFormat != null
          ? SamlNameIdFormatSerializer.serialize(value.nameIdFormat)
          : value.nameIdFormat,
      principal_attribute: value.principalAttribute,
      signing_certificates: value.signingCertificates,
      single_logout_service_url: value.singleLogoutServiceUrl,
      single_sign_on_service_url: value.singleSignOnServiceUrl,
      sp_entity_id: value.spEntityId,
    };
  },
};
