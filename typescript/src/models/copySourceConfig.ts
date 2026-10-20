// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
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
  parse(json: any, path = "$"): CopySourceConfig {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["extra_filter", "import_api_key", "import_api_url"]),
      extraFilter:
        json["extra_filter"] != null
          ? ImportApiExtraFilterSerializer.parse(
              json["extra_filter"],
              decodePath(path, "extra_filter")
            )
          : json["extra_filter"],
      importApiKey: decodeString(json["import_api_key"], path, "import_api_key"),
      importApiUrl: decodeString(json["import_api_url"], path, "import_api_url"),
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
