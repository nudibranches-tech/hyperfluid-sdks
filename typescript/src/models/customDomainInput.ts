// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type CustomDomainTlsModeInput,
  CustomDomainTlsModeInputSerializer,
} from "./customDomainTlsModeInput.js";

export interface CustomDomainInput {
  /** FQDN to expose, e.g. `app.acme.com`. */
  fqdn: string;
  tlsMode: CustomDomainTlsModeInput;
  /** Required when `tls_mode == "secret"`; ignored otherwise. */
  tlsSecretName?: string | null | undefined;
}

/** Converts `CustomDomainInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const CustomDomainInputSerializer = {
  parse(json: any, path = "$"): CustomDomainInput {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["fqdn", "tls_mode", "tls_secret_name"]),
      fqdn: decodeString(json["fqdn"], path, "fqdn"),
      tlsMode: CustomDomainTlsModeInputSerializer.parse(
        json["tls_mode"],
        decodePath(path, "tls_mode")
      ),
      tlsSecretName:
        json["tls_secret_name"] != null
          ? decodeString(json["tls_secret_name"], path, "tls_secret_name")
          : json["tls_secret_name"],
    };
  },

  serialize(value: CustomDomainInput): any {
    return {
      ...extraProperties(value, ["fqdn", "tlsMode", "tlsSecretName"]),
      fqdn: value.fqdn,
      tls_mode: CustomDomainTlsModeInputSerializer.serialize(value.tlsMode),
      tls_secret_name: value.tlsSecretName,
    };
  },
};
