// this file is @generated
import { extraProperties } from "../json.js";
import {
  type ImportApiExtraFilter,
  ImportApiExtraFilterSerializer,
} from "./importApiExtraFilter.js";
/** Copy pipeline source configuration (Import API) */
export interface CopySourceConfig {
  extraFilter?: ImportApiExtraFilter | null | undefined;
  /** Import API Key for authentication */
  importApiKey: string;
  /** Import API URL (source endpoint) */
  importApiUrl: string;
}

/** Converts `CopySourceConfig` values from (`parse`) and to (`serialize`) their JSON form. */
export const CopySourceConfigSerializer = {
  parse(json: any): CopySourceConfig {
    return {
      ...extraProperties(json, ["extra_filter", "import_api_key", "import_api_url"]),
      extraFilter:
        json["extra_filter"] != null
          ? ImportApiExtraFilterSerializer.parse(json["extra_filter"])
          : json["extra_filter"],
      importApiKey: json["import_api_key"],
      importApiUrl: json["import_api_url"],
    };
  },

  serialize(value: CopySourceConfig): any {
    return {
      ...extraProperties(value, ["extraFilter", "importApiKey", "importApiUrl"]),
      extra_filter:
        value.extraFilter != null
          ? ImportApiExtraFilterSerializer.serialize(value.extraFilter)
          : value.extraFilter,
      import_api_key: value.importApiKey,
      import_api_url: value.importApiUrl,
    };
  },
};
