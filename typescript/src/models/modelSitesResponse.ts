// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type ModelSiteView, ModelSiteViewSerializer } from "./modelSiteView.js";
/**
 * The organization's own certifications are not an input: the response only
 * ever reports what the platform asserted on a site.
 */
export interface ModelSitesResponse {
  model: string;
  sites: ModelSiteView[];
}

/** Converts `ModelSitesResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ModelSitesResponseSerializer = {
  parse(json: any, path = "$"): ModelSitesResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["model", "sites"]),
      model: decodeString(json["model"], path, "model"),
      sites: decodeList(json["sites"], path, "sites", (item: any, p: string, i: number) =>
        ModelSiteViewSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: ModelSitesResponse): any {
    return {
      ...extraProperties(value, ["model", "sites"]),
      model: value.model,
      sites: value.sites.map((item: any) => ModelSiteViewSerializer.serialize(item)),
    };
  },
};
