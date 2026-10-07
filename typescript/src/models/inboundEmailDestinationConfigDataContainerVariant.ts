// this file is @generated
import { extraProperties } from "../json.js";
/** Legacy path: resolve via DataContainerBucket UUID. */
export interface InboundEmailDestinationConfigDataContainerVariant {
  /** Data Container ID for the destination bucket */
  dataContainerId: string;
  /** Optional prefix path within the destination bucket */
  destinationPrefix?: string | null | undefined;
  type: "data_container";
}

/** Converts `InboundEmailDestinationConfigDataContainerVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const InboundEmailDestinationConfigDataContainerVariantSerializer = {
  parse(json: any): InboundEmailDestinationConfigDataContainerVariant {
    return {
      ...extraProperties(json, ["data_container_id", "destination_prefix", "type"]),
      dataContainerId: json["data_container_id"],
      destinationPrefix: json["destination_prefix"],
      type: json["type"] ?? "data_container",
    };
  },

  serialize(value: InboundEmailDestinationConfigDataContainerVariant): any {
    return {
      ...extraProperties(value, ["dataContainerId", "destinationPrefix", "type"]),
      data_container_id: value.dataContainerId,
      destination_prefix: value.destinationPrefix,
      type: value.type ?? "data_container",
    };
  },
};
