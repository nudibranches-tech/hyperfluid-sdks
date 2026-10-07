// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): CustomDomainResponse {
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
      certificateSecretName: json["certificate_secret_name"],
      fqdn: json["fqdn"],
      message: json["message"],
      observedAddresses: json["observed_addresses"],
      state: json["state"],
      target: json["target"],
      tlsMode: json["tls_mode"],
      tlsSecretName: json["tls_secret_name"],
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
