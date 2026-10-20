// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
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
  parse(json: any, path = "$"): AtlasArticleSummary {
    decodeObject(json, path);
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
      aliases:
        json["aliases"] != null
          ? decodeList(
              json["aliases"],
              path,
              "aliases",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      capabilityIds: decodeList(
        json["capability_ids"],
        path,
        "capability_ids",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      id: decodeString(json["id"], path, "id"),
      kind: decodeString(json["kind"], path, "kind"),
      locale: decodeString(json["locale"], path, "locale"),
      path: decodeString(json["path"], path, "path"),
      personas: decodeList(
        json["personas"],
        path,
        "personas",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      readingMinutes: decodeInteger(json["reading_minutes"], path, "reading_minutes"),
      related: decodeList(
        json["related"],
        path,
        "related",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      routeRefs:
        json["route_refs"] != null
          ? decodeList(
              json["route_refs"],
              path,
              "route_refs",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      services: decodeList(
        json["services"],
        path,
        "services",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      sourcePaths: decodeList(
        json["source_paths"],
        path,
        "source_paths",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      summary: decodeString(json["summary"], path, "summary"),
      title: decodeString(json["title"], path, "title"),
      verification: AtlasVerificationSerializer.parse(
        json["verification"],
        decodePath(path, "verification")
      ),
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
