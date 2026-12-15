// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Allow one more host for the product's Builder sessions. */
export interface AllowBuilderEgressRequest {
  /** A host name (`registry.npmjs.org`) or a wildcard of at least two labels (`*.example.com`). */
  fqdn: string;
}

/** Converts `AllowBuilderEgressRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const AllowBuilderEgressRequestSerializer = {
  parse(json: any, path = "$"): AllowBuilderEgressRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["fqdn"]),
      fqdn: decodeString(json["fqdn"], path, "fqdn"),
    };
  },

  serialize(value: AllowBuilderEgressRequest): any {
    return {
      ...extraProperties(value, ["fqdn"]),
      fqdn: value.fqdn,
    };
  },
};
