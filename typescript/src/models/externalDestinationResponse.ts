// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ExternalDestinationPortResponse,
  ExternalDestinationPortResponseSerializer,
} from "./externalDestinationPortResponse.js";
/** One destination of a network an app may be allowed to reach. */
export interface ExternalDestinationResponse {
  cidr: string;
  description: string;
  name: string;
  ports: ExternalDestinationPortResponse[];
}

/** Converts `ExternalDestinationResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ExternalDestinationResponseSerializer = {
  parse(json: any, path = "$"): ExternalDestinationResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["cidr", "description", "name", "ports"]),
      cidr: decodeString(json["cidr"], path, "cidr"),
      description: decodeString(json["description"], path, "description"),
      name: decodeString(json["name"], path, "name"),
      ports: decodeList(json["ports"], path, "ports", (item: any, p: string, i: number) =>
        ExternalDestinationPortResponseSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: ExternalDestinationResponse): any {
    return {
      ...extraProperties(value, ["cidr", "description", "name", "ports"]),
      cidr: value.cidr,
      description: value.description,
      name: value.name,
      ports: value.ports.map((item: any) =>
        ExternalDestinationPortResponseSerializer.serialize(item)
      ),
    };
  },
};
