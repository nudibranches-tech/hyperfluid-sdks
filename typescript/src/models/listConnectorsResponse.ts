// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type ConnectorDescriptorResponse,
  ConnectorDescriptorResponseSerializer,
} from "./connectorDescriptorResponse.js";

export interface ListConnectorsResponse {
  connectors: ConnectorDescriptorResponse[];
}

/** Converts `ListConnectorsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ListConnectorsResponseSerializer = {
  parse(json: any, path = "$"): ListConnectorsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["connectors"]),
      connectors: decodeList(
        json["connectors"],
        path,
        "connectors",
        (item: any, p: string, i: number) =>
          ConnectorDescriptorResponseSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: ListConnectorsResponse): any {
    return {
      ...extraProperties(value, ["connectors"]),
      connectors: value.connectors.map((item: any) =>
        ConnectorDescriptorResponseSerializer.serialize(item)
      ),
    };
  },
};
