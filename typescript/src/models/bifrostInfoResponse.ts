// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * Bifrost connection endpoints, resolved from the console's configured Bifrost
 * addresses (the external REST URL and pgwire endpoint).
 */
export interface BifrostInfoResponse {
  /** GraphQL URL template — substitute a DataDock id for `{data_dock_id}`. */
  graphqlUrlTemplate: string;
  /** PostgreSQL wire-protocol endpoint as `host:port`. */
  pgwireEndpoint: string;
  /** REST / OpenAPI base URL (e.g. `https://bifrost.example.com`). */
  restUrl: string;
}

/** Converts `BifrostInfoResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const BifrostInfoResponseSerializer = {
  parse(json: any, path = "$"): BifrostInfoResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["graphql_url_template", "pgwire_endpoint", "rest_url"]),
      graphqlUrlTemplate: decodeString(
        json["graphql_url_template"],
        path,
        "graphql_url_template"
      ),
      pgwireEndpoint: decodeString(json["pgwire_endpoint"], path, "pgwire_endpoint"),
      restUrl: decodeString(json["rest_url"], path, "rest_url"),
    };
  },

  serialize(value: BifrostInfoResponse): any {
    return {
      ...extraProperties(value, ["graphqlUrlTemplate", "pgwireEndpoint", "restUrl"]),
      graphql_url_template: value.graphqlUrlTemplate,
      pgwire_endpoint: value.pgwireEndpoint,
      rest_url: value.restUrl,
    };
  },
};
