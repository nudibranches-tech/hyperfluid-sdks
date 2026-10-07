// this file is @generated
import { extraProperties } from "../json.js";
/** The DNS record value tenants point custom domains at. */
export interface CustomDomainTargetResponse {
  /** Always `"A"`. */
  recordType: string;
  /** IPv4 address of the cluster ingress. */
  value: string;
}

/** Converts `CustomDomainTargetResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CustomDomainTargetResponseSerializer = {
  parse(json: any): CustomDomainTargetResponse {
    return {
      ...extraProperties(json, ["record_type", "value"]),
      recordType: json["record_type"],
      value: json["value"],
    };
  },

  serialize(value: CustomDomainTargetResponse): any {
    return {
      ...extraProperties(value, ["recordType", "value"]),
      record_type: value.recordType,
      value: value.value,
    };
  },
};
