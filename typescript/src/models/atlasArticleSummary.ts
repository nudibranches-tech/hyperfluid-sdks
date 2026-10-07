// this file is @generated
import { extraProperties } from "../json.js";
import {
  type AtlasVerification,
  AtlasVerificationSerializer,
} from "./atlasVerification.js";

export interface AtlasArticleSummary {
  aliases?: string[] | undefined;
  capabilityIds: string[];
  id: string;
  kind: string;
  locale: string;
  path: string;
  personas: string[];
  readingMinutes: number;
  related: string[];
  routeRefs?: string[] | undefined;
  services: string[];
  sourcePaths: string[];
  summary: string;
  title: string;
  verification: AtlasVerification;
}

/** Converts `AtlasArticleSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const AtlasArticleSummarySerializer = {
  parse(json: any): AtlasArticleSummary {
    return {
      ...extraProperties(json, [
        "aliases",
        "capability_ids",
        "id",
        "kind",
        "locale",
        "path",
        "personas",
        "reading_minutes",
        "related",
        "route_refs",
        "services",
        "source_paths",
        "summary",
        "title",
        "verification",
      ]),
      aliases: json["aliases"],
      capabilityIds: json["capability_ids"],
      id: json["id"],
      kind: json["kind"],
      locale: json["locale"],
      path: json["path"],
      personas: json["personas"],
      readingMinutes: json["reading_minutes"],
      related: json["related"],
      routeRefs: json["route_refs"],
      services: json["services"],
      sourcePaths: json["source_paths"],
      summary: json["summary"],
      title: json["title"],
      verification: AtlasVerificationSerializer.parse(json["verification"]),
    };
  },

  serialize(value: AtlasArticleSummary): any {
    return {
      ...extraProperties(value, [
        "aliases",
        "capabilityIds",
        "id",
        "kind",
        "locale",
        "path",
        "personas",
        "readingMinutes",
        "related",
        "routeRefs",
        "services",
        "sourcePaths",
        "summary",
        "title",
        "verification",
      ]),
      aliases: value.aliases,
      capability_ids: value.capabilityIds,
      id: value.id,
      kind: value.kind,
      locale: value.locale,
      path: value.path,
      personas: value.personas,
      reading_minutes: value.readingMinutes,
      related: value.related,
      route_refs: value.routeRefs,
      services: value.services,
      source_paths: value.sourcePaths,
      summary: value.summary,
      title: value.title,
      verification: AtlasVerificationSerializer.serialize(value.verification),
    };
  },
};
