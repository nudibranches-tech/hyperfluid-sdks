// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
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
  status: DataDockStatus;
}

/** Converts `DataDockExternalResponseData` values from (`parse`) and to (`serialize`) their JSON form. */
export const DataDockExternalResponseDataSerializer = {
  parse(json: any): DataDockExternalResponseData {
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
        json["connection_kind"]
      ),
      description: json["description"],
      harborId: json["harbor_id"],
      host: json["host"],
      id: json["id"],
      name: json["name"],
      port: json["port"],
      refreshInterval: json["refresh_interval"],
      refreshedAt:
        json["refreshed_at"] != null
          ? parseDateTime(json["refreshed_at"])
          : json["refreshed_at"],
      slug: json["slug"],
      status: DataDockStatusSerializer.parse(json["status"]),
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
