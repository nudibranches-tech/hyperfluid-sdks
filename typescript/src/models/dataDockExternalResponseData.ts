// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type DataDockKindExternalResponse,
  DataDockKindExternalResponseSerializer,
} from "./dataDockKindExternalResponse.js";
import { type DataDockStatus, DataDockStatusSerializer } from "./dataDockStatus.js";
/** External API response — strips infra details (namespaces) from user-facing endpoints. */
export interface DataDockExternalResponseData {
  connectionKind: DataDockKindExternalResponse;
  description: string;
  harborId: string;
  host: string;
  id: string;
  name: string;
  port: number;
  refreshInterval: number;
  refreshedAt?: Date | null | undefined;
  slug: string;
  status: DataDockStatus | (string & {});
}

/** Converts `DataDockExternalResponseData` values from (`parse`) and to (`serialize`) their JSON form. */
export const DataDockExternalResponseDataSerializer = {
  parse(json: any, path = "$"): DataDockExternalResponseData {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "connection_kind",
        "description",
        "harbor_id",
        "host",
        "id",
        "name",
        "port",
        "refresh_interval",
        "refreshed_at",
        "slug",
        "status",
      ]),
      connectionKind: DataDockKindExternalResponseSerializer.parse(
        json["connection_kind"],
        decodePath(path, "connection_kind")
      ),
      description: decodeString(json["description"], path, "description"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      host: decodeString(json["host"], path, "host"),
      id: decodeString(json["id"], path, "id"),
      name: decodeString(json["name"], path, "name"),
      port: decodeInteger(json["port"], path, "port"),
      refreshInterval: decodeInteger(json["refresh_interval"], path, "refresh_interval"),
      refreshedAt:
        json["refreshed_at"] != null
          ? decodeDateTime(json["refreshed_at"], path, "refreshed_at")
          : json["refreshed_at"],
      slug: decodeString(json["slug"], path, "slug"),
      status: DataDockStatusSerializer.parse(json["status"], decodePath(path, "status")),
    };
  },

  serialize(value: DataDockExternalResponseData): any {
    return {
      ...extraProperties(value, [
        "connectionKind",
        "description",
        "harborId",
        "host",
        "id",
        "name",
        "port",
        "refreshInterval",
        "refreshedAt",
        "slug",
        "status",
      ]),
      connection_kind: DataDockKindExternalResponseSerializer.serialize(
        value.connectionKind
      ),
      description: value.description,
      harbor_id: value.harborId,
      host: value.host,
      id: value.id,
      name: value.name,
      port: value.port,
      refresh_interval: value.refreshInterval,
      refreshed_at: value.refreshedAt,
      slug: value.slug,
      status: DataDockStatusSerializer.serialize(value.status),
    };
  },
};
