// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Optional RabbitMQ plugins a user can opt into. The management, Prometheus
 * and Kubernetes peer-discovery plugins are always on and are not listed here.
 * This is an allowlist: anything else could break the cluster or escape the
 * tenant.
 */
export const RabbitMqPlugin = {
  Stream: "stream",
  Shovel: "shovel",
  Federation: "federation",
  Mqtt: "mqtt",
} as const;
export type RabbitMqPlugin = (typeof RabbitMqPlugin)[keyof typeof RabbitMqPlugin];

/** Converts `RabbitMqPlugin` values from (`parse`) and to (`serialize`) their JSON form. */
export const RabbitMqPluginSerializer = {
  parse(json: any, path = "$"): RabbitMqPlugin {
    return decodeString(json, path) as RabbitMqPlugin;
  },

  serialize(value: RabbitMqPlugin | (string & {})): any {
    return value;
  },
};
