// this file is @generated
import { extraProperties } from "../json.js";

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
  parse(json: any): BifrostFeatureStatusResponse {
    return {
      ...extraProperties(json, [
        "full_text_search_enabled",
        "graphql_enabled",
        "mcp_enabled",
        "openapi_enabled",
        "postgresql_enabled",
        "vector_search_enabled",
      ]),
      fullTextSearchEnabled: json["full_text_search_enabled"],
      graphqlEnabled: json["graphql_enabled"],
      mcpEnabled: json["mcp_enabled"],
      openapiEnabled: json["openapi_enabled"],
      postgresqlEnabled: json["postgresql_enabled"],
      vectorSearchEnabled: json["vector_search_enabled"],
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
