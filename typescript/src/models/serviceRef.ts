// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type ServiceLinkKind, ServiceLinkKindSerializer } from "./serviceLinkKind.js";
/**
 * One endpoint of a link: a service of a known kind, referenced by name within
 * the harbor namespace the link lives in (both endpoints live there).
 */
export interface ServiceRef {
  kind: ServiceLinkKind;
  name: string;
  /**
   * Immutable UID of the endpoint object this link was authorised for. The
   * console stamps it for an `HfVirtualMachine` or `DevWorkstation` endpoint,
   * so a later object that reuses the name never inherits the link
   * (`EndpointReplaced`). Absent on a link created by hand: the operator then
   * pins the UID it first resolves in `status.resolved*Uid`.
   */
  uid?: string | null | undefined;
}

/** Converts `ServiceRef` values from (`parse`) and to (`serialize`) their JSON form. */
export const ServiceRefSerializer = {
  parse(json: any, path = "$"): ServiceRef {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "name", "uid"]),
      kind: ServiceLinkKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      name: decodeString(json["name"], path, "name"),
      uid: json["uid"] != null ? decodeString(json["uid"], path, "uid") : json["uid"],
    };
  },

  serialize(value: ServiceRef): any {
    return {
      ...extraProperties(value, ["kind", "name", "uid"]),
      kind: ServiceLinkKindSerializer.serialize(value.kind),
      name: value.name,
      uid: value.uid,
    };
  },
};
