// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
import {
  type AtlasArticleSummary,
  AtlasArticleSummarySerializer,
} from "./atlasArticleSummary.js";

export interface AtlasArticle extends AtlasArticleSummary {
  markdown: string;
}

/** Converts `AtlasArticle` values from (`parse`) and to (`serialize`) their JSON form. */
export const AtlasArticleSerializer = {
  parse(json: any, path = "$"): AtlasArticle {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "markdown",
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
      ...pickProperties(AtlasArticleSummarySerializer.parse(json, path), [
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
      markdown: decodeString(json["markdown"], path, "markdown"),
    };
  },

  serialize(value: AtlasArticle): any {
    return {
      ...extraProperties(value, [
        "markdown",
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
      ...pickProperties(AtlasArticleSummarySerializer.serialize(value), [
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
      markdown: value.markdown,
    };
  },
};
