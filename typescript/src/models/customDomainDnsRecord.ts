// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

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
  parse(json: any, path = "$"): CustomDomainDnsRecord {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["name", "record_type", "value"]),
      name: decodeString(json["name"], path, "name"),
      recordType: decodeString(json["record_type"], path, "record_type"),
      value: decodeString(json["value"], path, "value"),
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
