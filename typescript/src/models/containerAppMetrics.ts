// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Where a `ContainerApp` serves its Prometheus metrics. */
export interface ContainerAppMetrics {
  /**
   * HTTP path of the metrics endpoint. Absent means `/metrics`; the default
   * is resolved by the operator at reconcile time and never written into the
   * spec, so it can change without leaving existing apps frozen on the old
   * value. Must start with `/` and contain no whitespace.
   */
  path?: string | null | undefined;
  /**
   * Name of the `network.ports` entry serving the metrics endpoint
   * (e.g. `metrics`). Must be a declared port; the operator resolves it to
   * the container port number.
   */
  port: string;
}

/** Converts `ContainerAppMetrics` values from (`parse`) and to (`serialize`) their JSON form. */
export const ContainerAppMetricsSerializer = {
  parse(json: any, path = "$"): ContainerAppMetrics {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["path", "port"]),
      path:
        json["path"] != null ? decodeString(json["path"], path, "path") : json["path"],
      port: decodeString(json["port"], path, "port"),
    };
  },

  serialize(value: ContainerAppMetrics): any {
    return {
      ...extraProperties(value, ["path", "port"]),
      path: value.path,
      port: value.port,
    };
  },
};
