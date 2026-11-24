// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * One end of an audited service link: the kind as its wire string, the name,
 * and the UID of the live object the console authorised (`None` for the kinds
 * whose objects the console does not pin).
 */
export interface ServiceLinkAuditEndpoint {
  kind: string;
  name: string;
  uid?: string | null | undefined;
}

/** Converts `ServiceLinkAuditEndpoint` values from (`parse`) and to (`serialize`) their JSON form. */
export const ServiceLinkAuditEndpointSerializer = {
  parse(json: any, path = "$"): ServiceLinkAuditEndpoint {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "name", "uid"]),
      kind: decodeString(json["kind"], path, "kind"),
      name: decodeString(json["name"], path, "name"),
      uid: json["uid"] != null ? decodeString(json["uid"], path, "uid") : json["uid"],
    };
  },

  serialize(value: ServiceLinkAuditEndpoint): any {
    return {
      ...extraProperties(value, ["kind", "name", "uid"]),
      kind: value.kind,
      name: value.name,
      uid: value.uid,
    };
  },
};
