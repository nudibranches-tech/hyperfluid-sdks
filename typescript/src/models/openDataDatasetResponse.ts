// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): OpenDataDatasetResponse {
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
      columns: json["columns"].map((item: any) =>
        OpenDataColumnResponseSerializer.parse(item)
      ),
      csvDelimiter: json["csv_delimiter"],
      description: json["description"],
      estimatedSizeMb: json["estimated_size_mb"],
      id: json["id"],
      license: json["license"],
      name: json["name"],
      provider: json["provider"],
      updateFrequency: json["update_frequency"],
      url: json["url"],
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
