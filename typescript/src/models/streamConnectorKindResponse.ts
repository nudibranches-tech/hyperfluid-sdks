// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeMap,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type ConnectorDirectionDto,
  ConnectorDirectionDtoSerializer,
} from "./connectorDirectionDto.js";
/** One kind of the closed connector catalog. */
export interface StreamConnectorKindResponse {
  /**
   * The JSON Schema of the config member of this kind (`x-config-key` names the member of
   * the request's `config` object that holds it).
   */
  configSchema: { [key: string]: unknown };
  /** The `tasks_max` a connector of this kind gets when the request leaves it out. */
  defaultTasksMax: number;
  direction: ConnectorDirectionDto | (string & {});
  displayName: string;
  /**
   * The connector dials a host outside the platform: it needs the organization's
   * `stream_connect_external_endpoints` rule.
   */
  externalEndpoint: boolean;
  /**
   * `postgres-cdc`, `iceberg-sink`, `http-sink`, `s3-sink`, `s3-source`, `jdbc-sink`,
   * `mqtt-source` or `mqtt-sink`.
   */
  kind: string;
  license: string;
  /** The most `tasks_max` a connector of this kind accepts. */
  maxTasksMax: number;
  pluginVersion: string;
}

/** Converts `StreamConnectorKindResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const StreamConnectorKindResponseSerializer = {
  parse(json: any, path = "$"): StreamConnectorKindResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "config_schema",
        "default_tasks_max",
        "direction",
        "display_name",
        "external_endpoint",
        "kind",
        "license",
        "max_tasks_max",
        "plugin_version",
      ]),
      configSchema: decodeMap(
        json["config_schema"],
        path,
        "config_schema",
        (entry: any) => entry
      ),
      defaultTasksMax: decodeInteger(
        json["default_tasks_max"],
        path,
        "default_tasks_max"
      ),
      direction: ConnectorDirectionDtoSerializer.parse(
        json["direction"],
        decodePath(path, "direction")
      ),
      displayName: decodeString(json["display_name"], path, "display_name"),
      externalEndpoint: decodeBoolean(
        json["external_endpoint"],
        path,
        "external_endpoint"
      ),
      kind: decodeString(json["kind"], path, "kind"),
      license: decodeString(json["license"], path, "license"),
      maxTasksMax: decodeInteger(json["max_tasks_max"], path, "max_tasks_max"),
      pluginVersion: decodeString(json["plugin_version"], path, "plugin_version"),
    };
  },

  serialize(value: StreamConnectorKindResponse): any {
    return {
      ...extraProperties(value, [
        "configSchema",
        "defaultTasksMax",
        "direction",
        "displayName",
        "externalEndpoint",
        "kind",
        "license",
        "maxTasksMax",
        "pluginVersion",
      ]),
      config_schema: value.configSchema,
      default_tasks_max: value.defaultTasksMax,
      direction: ConnectorDirectionDtoSerializer.serialize(value.direction),
      display_name: value.displayName,
      external_endpoint: value.externalEndpoint,
      kind: value.kind,
      license: value.license,
      max_tasks_max: value.maxTasksMax,
      plugin_version: value.pluginVersion,
    };
  },
};
