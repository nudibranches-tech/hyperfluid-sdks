// this file is @generated
import { extraProperties } from "../json.js";
import {
  type EnvironmentMapNode,
  EnvironmentMapNodeSerializer,
} from "./environmentMapNode.js";
import {
  type ServiceLinkResponse,
  ServiceLinkResponseSerializer,
} from "./serviceLinkResponse.js";
/**
 * The whole environment map for a harbor: nodes (services) + edges (links),
 * built from a single SQL query.
 */
export interface EnvironmentMapResponse {
  links: ServiceLinkResponse[];
  services: EnvironmentMapNode[];
}

/** Converts `EnvironmentMapResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const EnvironmentMapResponseSerializer = {
  parse(json: any): EnvironmentMapResponse {
    return {
      ...extraProperties(json, ["links", "services"]),
      links: json["links"].map((item: any) => ServiceLinkResponseSerializer.parse(item)),
      services: json["services"].map((item: any) =>
        EnvironmentMapNodeSerializer.parse(item)
      ),
    };
  },

  serialize(value: EnvironmentMapResponse): any {
    return {
      ...extraProperties(value, ["links", "services"]),
      links: value.links.map((item: any) =>
        ServiceLinkResponseSerializer.serialize(item)
      ),
      services: value.services.map((item: any) =>
        EnvironmentMapNodeSerializer.serialize(item)
      ),
    };
  },
};
