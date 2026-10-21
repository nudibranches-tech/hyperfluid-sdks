// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** The DNS record value tenants point custom domains at. */
export interface CustomDomainTargetResponse {
  /** Always `"A"`. */
  recordType: string;
  /** IPv4 address of the cluster ingress. */
  value: string;
}

/** Converts `CustomDomainTargetResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CustomDomainTargetResponseSerializer = {
  parse(json: any, path = "$"): CustomDomainTargetResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["record_type", "value"]),
      recordType: decodeString(json["record_type"], path, "record_type"),
      value: decodeString(json["value"], path, "value"),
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
