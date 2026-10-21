// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type OpenDataColumnResponse,
  OpenDataColumnResponseSerializer,
} from "./openDataColumnResponse.js";

export interface OpenDataDatasetResponse {
  columns: OpenDataColumnResponse[];
  csvDelimiter: string;
  description: string;
  estimatedSizeMb: number;
  id: string;
  license: string;
  name: string;
  provider: string;
  updateFrequency: string;
  url: string;
}

/** Converts `OpenDataDatasetResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const OpenDataDatasetResponseSerializer = {
  parse(json: any, path = "$"): OpenDataDatasetResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "columns",
        "csv_delimiter",
        "description",
        "estimated_size_mb",
        "id",
        "license",
        "name",
        "provider",
        "update_frequency",
        "url",
      ]),
      columns: decodeList(
        json["columns"],
        path,
        "columns",
        (item: any, p: string, i: number) =>
          OpenDataColumnResponseSerializer.parse(item, decodePath(p, i))
      ),
      csvDelimiter: decodeString(json["csv_delimiter"], path, "csv_delimiter"),
      description: decodeString(json["description"], path, "description"),
      estimatedSizeMb: decodeInteger(
        json["estimated_size_mb"],
        path,
        "estimated_size_mb"
      ),
      id: decodeString(json["id"], path, "id"),
      license: decodeString(json["license"], path, "license"),
      name: decodeString(json["name"], path, "name"),
      provider: decodeString(json["provider"], path, "provider"),
      updateFrequency: decodeString(json["update_frequency"], path, "update_frequency"),
      url: decodeString(json["url"], path, "url"),
    };
  },

  serialize(value: OpenDataDatasetResponse): any {
    return {
      ...extraProperties(value, [
        "columns",
        "csvDelimiter",
        "description",
        "estimatedSizeMb",
        "id",
        "license",
        "name",
        "provider",
        "updateFrequency",
        "url",
      ]),
      columns: value.columns.map((item: any) =>
        OpenDataColumnResponseSerializer.serialize(item)
      ),
      csv_delimiter: value.csvDelimiter,
      description: value.description,
      estimated_size_mb: value.estimatedSizeMb,
      id: value.id,
      license: value.license,
      name: value.name,
      provider: value.provider,
      update_frequency: value.updateFrequency,
      url: value.url,
    };
  },
};
