// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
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
 * built from a single SQL query. Only the services the caller may read are
 * listed, and only the links with an end among them.
 */
export interface EnvironmentMapResponse {
  links: ServiceLinkResponse[];
  services: EnvironmentMapNode[];
}

/** Converts `EnvironmentMapResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const EnvironmentMapResponseSerializer = {
  parse(json: any, path = "$"): EnvironmentMapResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["links", "services"]),
      links: decodeList(json["links"], path, "links", (item: any, p: string, i: number) =>
        ServiceLinkResponseSerializer.parse(item, decodePath(p, i))
      ),
      services: decodeList(
        json["services"],
        path,
        "services",
        (item: any, p: string, i: number) =>
          EnvironmentMapNodeSerializer.parse(item, decodePath(p, i))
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
