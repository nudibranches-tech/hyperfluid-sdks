// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type CustomDomainDnsRecord,
  CustomDomainDnsRecordSerializer,
} from "./customDomainDnsRecord.js";
import {
  type CustomDomainHolder,
  CustomDomainHolderSerializer,
} from "./customDomainHolder.js";

export interface CustomDomainAvailabilityResponse {
  /**
   * True when the FQDN is well-formed, unclaimed, and covered by a verified domain —
   * i.e. assigning it now would succeed.
   */
  available: boolean;
  dnsRecord?: CustomDomainDnsRecord | null | undefined;
  /** The normalised FQDN the rest of the response describes. */
  fqdn: string;
  holder?: CustomDomainHolder | null | undefined;
  /** True when a `Verified` domain in this organization covers the FQDN. */
  ownershipVerified: boolean;
  /** Why the FQDN cannot be used, when `available` is false. */
  reason?: string | null | undefined;
  /** Domain the organization needs to verify to use this FQDN, when it has not. */
  requiredApex?: string | null | undefined;
  /** The verified domain covering the FQDN, when there is one. */
  verifiedByApex?: string | null | undefined;
}

/** Converts `CustomDomainAvailabilityResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CustomDomainAvailabilityResponseSerializer = {
  parse(json: any, path = "$"): CustomDomainAvailabilityResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "available",
        "dns_record",
        "fqdn",
        "holder",
        "ownership_verified",
        "reason",
        "required_apex",
        "verified_by_apex",
      ]),
      available: decodeBoolean(json["available"], path, "available"),
      dnsRecord:
        json["dns_record"] != null
          ? CustomDomainDnsRecordSerializer.parse(
              json["dns_record"],
              decodePath(path, "dns_record")
            )
          : json["dns_record"],
      fqdn: decodeString(json["fqdn"], path, "fqdn"),
      holder:
        json["holder"] != null
          ? CustomDomainHolderSerializer.parse(json["holder"], decodePath(path, "holder"))
          : json["holder"],
      ownershipVerified: decodeBoolean(
        json["ownership_verified"],
        path,
        "ownership_verified"
      ),
      reason:
        json["reason"] != null
          ? decodeString(json["reason"], path, "reason")
          : json["reason"],
      requiredApex:
        json["required_apex"] != null
          ? decodeString(json["required_apex"], path, "required_apex")
          : json["required_apex"],
      verifiedByApex:
        json["verified_by_apex"] != null
          ? decodeString(json["verified_by_apex"], path, "verified_by_apex")
          : json["verified_by_apex"],
    };
  },

  serialize(value: CustomDomainAvailabilityResponse): any {
    return {
      ...extraProperties(value, [
        "available",
        "dnsRecord",
        "fqdn",
        "holder",
        "ownershipVerified",
        "reason",
        "requiredApex",
        "verifiedByApex",
      ]),
      available: value.available,
      dns_record:
        value.dnsRecord != null
          ? CustomDomainDnsRecordSerializer.serialize(value.dnsRecord)
          : value.dnsRecord,
      fqdn: value.fqdn,
      holder:
        value.holder != null
          ? CustomDomainHolderSerializer.serialize(value.holder)
          : value.holder,
      ownership_verified: value.ownershipVerified,
      reason: value.reason,
      required_apex: value.requiredApex,
      verified_by_apex: value.verifiedByApex,
    };
  },
};
