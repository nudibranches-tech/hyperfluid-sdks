// this file is @generated
import { extraProperties } from "../json.js";
import { decodeMap, decodeObject, decodeString } from "../decode.js";
/**
 * Static description of one opendata connector: slug, human title, a one-line
 * summary, catalog facets (category + region), and the JSON Schema of the
 * connector's params used to drive the dynamic UI form.
 */
export interface ConnectorDescriptorResponse {
  /** Broad subject area (snake_case), e.g. `health`, `finance`, `transport`. */
  category: string;
  /** One-line, human description of what the source provides. */
  description: string;
  /** JSON Schema object describing the connector's `params` shape. */
  paramsSchema: { [key: string]: unknown };
  /** Geographic coverage (snake_case), e.g. `global`, `france`, `united_kingdom`. */
  region: string;
  slug: string;
  title: string;
}

/** Converts `ConnectorDescriptorResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ConnectorDescriptorResponseSerializer = {
  parse(json: any, path = "$"): ConnectorDescriptorResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "category",
        "description",
        "params_schema",
        "region",
        "slug",
        "title",
      ]),
      category: decodeString(json["category"], path, "category"),
      description: decodeString(json["description"], path, "description"),
      paramsSchema: decodeMap(
        json["params_schema"],
        path,
        "params_schema",
        (entry: any) => entry
      ),
      region: decodeString(json["region"], path, "region"),
      slug: decodeString(json["slug"], path, "slug"),
      title: decodeString(json["title"], path, "title"),
    };
  },

  serialize(value: ConnectorDescriptorResponse): any {
    return {
      ...extraProperties(value, [
        "category",
        "description",
        "paramsSchema",
        "region",
        "slug",
        "title",
      ]),
      category: value.category,
      description: value.description,
      params_schema: value.paramsSchema,
      region: value.region,
      slug: value.slug,
      title: value.title,
    };
  },
};
