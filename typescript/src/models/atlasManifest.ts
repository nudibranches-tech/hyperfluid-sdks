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
  type AtlasArticleSummary,
  AtlasArticleSummarySerializer,
} from "./atlasArticleSummary.js";
import { type AtlasPersona, AtlasPersonaSerializer } from "./atlasPersona.js";

export interface AtlasManifest {
  articles: AtlasArticleSummary[];
  personas: AtlasPersona[];
  schemaVersion: number;
  version: string;
}

/** Converts `AtlasManifest` values from (`parse`) and to (`serialize`) their JSON form. */
export const AtlasManifestSerializer = {
  parse(json: any, path = "$"): AtlasManifest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["articles", "personas", "schema_version", "version"]),
      articles: decodeList(
        json["articles"],
        path,
        "articles",
        (item: any, p: string, i: number) =>
          AtlasArticleSummarySerializer.parse(item, decodePath(p, i))
      ),
      personas: decodeList(
        json["personas"],
        path,
        "personas",
        (item: any, p: string, i: number) =>
          AtlasPersonaSerializer.parse(item, decodePath(p, i))
      ),
      schemaVersion: decodeInteger(json["schema_version"], path, "schema_version"),
      version: decodeString(json["version"], path, "version"),
    };
  },

  serialize(value: AtlasManifest): any {
    return {
      ...extraProperties(value, ["articles", "personas", "schemaVersion", "version"]),
      articles: value.articles.map((item: any) =>
        AtlasArticleSummarySerializer.serialize(item)
      ),
      personas: value.personas.map((item: any) => AtlasPersonaSerializer.serialize(item)),
      schema_version: value.schemaVersion,
      version: value.version,
    };
  },
};
