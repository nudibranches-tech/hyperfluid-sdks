// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type EgressPortDto, EgressPortDtoSerializer } from "./egressPortDto.js";

export interface EgressRuleDto {
  /** An IPv4 or IPv6 CIDR outside the cluster's own ranges. */
  cidr?: string | null | undefined;
  description?: string | null | undefined;
  /** `example.com`, `*.example.com` (one label) or `**.example.com` (any depth). */
  host?: string | null | undefined;
  /** Required: at least one entry. Each entry is one item of a list. */
  ports?: EgressPortDto[] | null | undefined;
}

/** Converts `EgressRuleDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const EgressRuleDtoSerializer = {
  parse(json: any, path = "$"): EgressRuleDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["cidr", "description", "host", "ports"]),
      cidr:
        json["cidr"] != null ? decodeString(json["cidr"], path, "cidr") : json["cidr"],
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      host:
        json["host"] != null ? decodeString(json["host"], path, "host") : json["host"],
      ports:
        json["ports"] != null
          ? decodeList(json["ports"], path, "ports", (item: any, p: string, i: number) =>
              EgressPortDtoSerializer.parse(item, decodePath(p, i))
            )
          : json["ports"],
    };
  },

  serialize(value: EgressRuleDto): any {
    return {
      ...extraProperties(value, ["cidr", "description", "host", "ports"]),
      cidr: value.cidr,
      description: value.description,
      host: value.host,
      ports:
        value.ports != null
          ? value.ports.map((item: any) => EgressPortDtoSerializer.serialize(item))
          : value.ports,
    };
  },
};
