// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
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
  parse(json: any, path = "$"): InboundEmailDestinationConfigDataContainerVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data_container_id", "destination_prefix", "type"]),
      dataContainerId: decodeString(json["data_container_id"], path, "data_container_id"),
      destinationPrefix:
        json["destination_prefix"] != null
          ? decodeString(json["destination_prefix"], path, "destination_prefix")
          : json["destination_prefix"],
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "data_container")
          : "data_container",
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
