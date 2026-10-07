// this file is @generated
import { extraProperties } from "../json.js";
import {
  type ConnectorDescriptorResponse,
  ConnectorDescriptorResponseSerializer,
} from "./connectorDescriptorResponse.js";

export interface ListConnectorsResponse {
  connectors: ConnectorDescriptorResponse[];
}

/** Converts `ListConnectorsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ListConnectorsResponseSerializer = {
  parse(json: any): ListConnectorsResponse {
    return {
      ...extraProperties(json, ["connectors"]),
      connectors: json["connectors"].map((item: any) =>
        ConnectorDescriptorResponseSerializer.parse(item)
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
