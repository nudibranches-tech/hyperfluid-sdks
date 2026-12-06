// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath, decodeString } from "../decode.js";
import { type EvidenceLinkKind, EvidenceLinkKindSerializer } from "./evidenceLinkKind.js";
import { type ResourceRef, ResourceRefSerializer } from "./resourceRef.js";
/**
 * Where the UI sends the user to see what a step saw. Filled by the server
 * from the step's stored target: the model never writes a URL.
 */
export interface EvidenceLink {
  from?: Date | null | undefined;
  kind: EvidenceLinkKind | (string & {});
  pod?: string | null | undefined;
  resource: ResourceRef;
  search?: string | null | undefined;
  to?: Date | null | undefined;
}

/** Converts `EvidenceLink` values from (`parse`) and to (`serialize`) their JSON form. */
export const EvidenceLinkSerializer = {
  parse(json: any, path = "$"): EvidenceLink {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["from", "kind", "pod", "resource", "search", "to"]),
      from:
        json["from"] != null ? decodeDateTime(json["from"], path, "from") : json["from"],
      kind: EvidenceLinkKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      pod: json["pod"] != null ? decodeString(json["pod"], path, "pod") : json["pod"],
      resource: ResourceRefSerializer.parse(
        json["resource"],
        decodePath(path, "resource")
      ),
      search:
        json["search"] != null
          ? decodeString(json["search"], path, "search")
          : json["search"],
      to: json["to"] != null ? decodeDateTime(json["to"], path, "to") : json["to"],
    };
  },

  serialize(value: EvidenceLink): any {
    return {
      ...extraProperties(value, ["from", "kind", "pod", "resource", "search", "to"]),
      from: value.from,
      kind: EvidenceLinkKindSerializer.serialize(value.kind),
      pod: value.pod,
      resource: ResourceRefSerializer.serialize(value.resource),
      search: value.search,
      to: value.to,
    };
  },
};
