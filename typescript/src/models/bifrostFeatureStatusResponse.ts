// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject } from "../decode.js";

export interface BifrostFeatureStatusResponse {
  fullTextSearchEnabled: boolean;
  graphqlEnabled: boolean;
  mcpEnabled: boolean;
  openapiEnabled: boolean;
  postgresqlEnabled: boolean;
  vectorSearchEnabled: boolean;
}

/** Converts `BifrostFeatureStatusResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const BifrostFeatureStatusResponseSerializer = {
  parse(json: any, path = "$"): BifrostFeatureStatusResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "full_text_search_enabled",
        "graphql_enabled",
        "mcp_enabled",
        "openapi_enabled",
        "postgresql_enabled",
        "vector_search_enabled",
      ]),
      fullTextSearchEnabled: decodeBoolean(
        json["full_text_search_enabled"],
        path,
        "full_text_search_enabled"
      ),
      graphqlEnabled: decodeBoolean(json["graphql_enabled"], path, "graphql_enabled"),
      mcpEnabled: decodeBoolean(json["mcp_enabled"], path, "mcp_enabled"),
      openapiEnabled: decodeBoolean(json["openapi_enabled"], path, "openapi_enabled"),
      postgresqlEnabled: decodeBoolean(
        json["postgresql_enabled"],
        path,
        "postgresql_enabled"
      ),
      vectorSearchEnabled: decodeBoolean(
        json["vector_search_enabled"],
        path,
        "vector_search_enabled"
      ),
    };
  },

  serialize(value: BifrostFeatureStatusResponse): any {
    return {
      ...extraProperties(value, [
        "fullTextSearchEnabled",
        "graphqlEnabled",
        "mcpEnabled",
        "openapiEnabled",
        "postgresqlEnabled",
        "vectorSearchEnabled",
      ]),
      full_text_search_enabled: value.fullTextSearchEnabled,
      graphql_enabled: value.graphqlEnabled,
      mcp_enabled: value.mcpEnabled,
      openapi_enabled: value.openapiEnabled,
      postgresql_enabled: value.postgresqlEnabled,
      vector_search_enabled: value.vectorSearchEnabled,
    };
  },
};
