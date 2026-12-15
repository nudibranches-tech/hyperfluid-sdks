// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";

export interface OrganizationDomain {
  name: string;
  /** DNS TXT record proving the domain: name and value to publish. */
  verificationRecordName: string;
  verificationRecordValue: string;
  verified: boolean;
}

/** Converts `OrganizationDomain` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrganizationDomainSerializer = {
  parse(json: any, path = "$"): OrganizationDomain {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "name",
        "verification_record_name",
        "verification_record_value",
        "verified",
      ]),
      name: decodeString(json["name"], path, "name"),
      verificationRecordName: decodeString(
        json["verification_record_name"],
        path,
        "verification_record_name"
      ),
      verificationRecordValue: decodeString(
        json["verification_record_value"],
        path,
        "verification_record_value"
      ),
      verified: decodeBoolean(json["verified"], path, "verified"),
    };
  },

  serialize(value: OrganizationDomain): any {
    return {
      ...extraProperties(value, [
        "name",
        "verificationRecordName",
        "verificationRecordValue",
        "verified",
      ]),
      name: value.name,
      verification_record_name: value.verificationRecordName,
      verification_record_value: value.verificationRecordValue,
      verified: value.verified,
    };
  },
};
