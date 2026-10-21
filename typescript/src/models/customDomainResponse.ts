// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/** Combined spec + status for one `customDomains[]` entry, returned to the UI. */
export interface CustomDomainResponse {
  /** Live TLS Secret backing the route (either user-provided or cert-manager-issued). */
  certificateSecretName?: string | null | undefined;
  fqdn: string;
  /** Operator-supplied explanation for every non-`ready` state. */
  message?: string | null | undefined;
  /**
   * Addresses this FQDN currently resolves to, as last observed by the operator.
   * Populated when the entry is stuck in `pendingDns`.
   */
  observedAddresses?: string[] | undefined;
  /**
   * Per-domain lifecycle from `status.customDomains[]`. One of
   * `pendingVerification`, `conflict`, `pendingDns`, `provisioning`, `ready`,
   * `error`. `None` until the operator has reconciled this entry.
   */
  state?: string | null | undefined;
  /** IPv4 address the user must point this FQDN at with an `A` record. */
  target?: string | null | undefined;
  /** `"acme"` or `"secret"`. */
  tlsMode: string;
  /** User-provided TLS Secret name when `tls_mode == "secret"`. */
  tlsSecretName?: string | null | undefined;
}

/** Converts `CustomDomainResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CustomDomainResponseSerializer = {
  parse(json: any, path = "$"): CustomDomainResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "certificate_secret_name",
        "fqdn",
        "message",
        "observed_addresses",
        "state",
        "target",
        "tls_mode",
        "tls_secret_name",
      ]),
      certificateSecretName:
        json["certificate_secret_name"] != null
          ? decodeString(json["certificate_secret_name"], path, "certificate_secret_name")
          : json["certificate_secret_name"],
      fqdn: decodeString(json["fqdn"], path, "fqdn"),
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      observedAddresses:
        json["observed_addresses"] != null
          ? decodeList(
              json["observed_addresses"],
              path,
              "observed_addresses",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      state:
        json["state"] != null
          ? decodeString(json["state"], path, "state")
          : json["state"],
      target:
        json["target"] != null
          ? decodeString(json["target"], path, "target")
          : json["target"],
      tlsMode: decodeString(json["tls_mode"], path, "tls_mode"),
      tlsSecretName:
        json["tls_secret_name"] != null
          ? decodeString(json["tls_secret_name"], path, "tls_secret_name")
          : json["tls_secret_name"],
    };
  },

  serialize(value: CustomDomainResponse): any {
    return {
      ...extraProperties(value, [
        "certificateSecretName",
        "fqdn",
        "message",
        "observedAddresses",
        "state",
        "target",
        "tlsMode",
        "tlsSecretName",
      ]),
      certificate_secret_name: value.certificateSecretName,
      fqdn: value.fqdn,
      message: value.message,
      observed_addresses: value.observedAddresses,
      state: value.state,
      target: value.target,
      tls_mode: value.tlsMode,
      tls_secret_name: value.tlsSecretName,
    };
  },
};
