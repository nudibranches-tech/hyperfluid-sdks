// this file is @generated
import { extraProperties } from "../json.js";

export interface CustomDomainDnsRecord {
  /** Record name to create — the FQDN itself. */
  name: string;
  /** Always `"A"`. */
  recordType: string;
  /** Value to point it at: the platform ingress address. */
  value: string;
}

/** Converts `CustomDomainDnsRecord` values from (`parse`) and to (`serialize`) their JSON form. */
export const CustomDomainDnsRecordSerializer = {
  parse(json: any): CustomDomainDnsRecord {
    return {
      ...extraProperties(json, ["name", "record_type", "value"]),
      name: json["name"],
      recordType: json["record_type"],
      value: json["value"],
    };
  },

  serialize(value: CustomDomainDnsRecord): any {
    return {
      ...extraProperties(value, ["name", "recordType", "value"]),
      name: value.name,
      record_type: value.recordType,
      value: value.value,
    };
  },
};
