// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): AtlasManifest {
    return {
      ...extraProperties(json, ["articles", "personas", "schema_version", "version"]),
      articles: json["articles"].map((item: any) =>
        AtlasArticleSummarySerializer.parse(item)
      ),
      personas: json["personas"].map((item: any) => AtlasPersonaSerializer.parse(item)),
      schemaVersion: json["schema_version"],
      version: json["version"],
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
