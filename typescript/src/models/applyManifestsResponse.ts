// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type ManifestResult, ManifestResultSerializer } from "./manifestResult.js";

export interface ApplyManifestsResponse {
  results: ManifestResult[];
}

/** Converts `ApplyManifestsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ApplyManifestsResponseSerializer = {
  parse(json: any, path = "$"): ApplyManifestsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["results"]),
      results: decodeList(
        json["results"],
        path,
        "results",
        (item: any, p: string, i: number) =>
          ManifestResultSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: ApplyManifestsResponse): any {
    return {
      ...extraProperties(value, ["results"]),
      results: value.results.map((item: any) => ManifestResultSerializer.serialize(item)),
    };
  },
};
