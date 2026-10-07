// this file is @generated
import { extraProperties } from "../json.js";
import { type ServiceLinkKind, ServiceLinkKindSerializer } from "./serviceLinkKind.js";
/**
 * One endpoint of a link: a service of a known kind, referenced by name within
 * the harbor namespace the link lives in (both endpoints live there).
 */
export interface ServiceRef {
  kind: ServiceLinkKind;
  name: string;
}

/** Converts `ServiceRef` values from (`parse`) and to (`serialize`) their JSON form. */
export const ServiceRefSerializer = {
  parse(json: any): ServiceRef {
    return {
      ...extraProperties(json, ["kind", "name"]),
      kind: ServiceLinkKindSerializer.parse(json["kind"]),
      name: json["name"],
    };
  },

  serialize(value: ServiceRef): any {
    return {
      ...extraProperties(value, ["kind", "name"]),
      kind: ServiceLinkKindSerializer.serialize(value.kind),
      name: value.name,
    };
  },
};
