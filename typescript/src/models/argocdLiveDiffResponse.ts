// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type ArgocdResourceDiff,
  ArgocdResourceDiffSerializer,
} from "./argocdResourceDiff.js";

export interface ArgocdLiveDiffResponse {
  items: ArgocdResourceDiff[];
  /** Some resources or changes were left out to stay within the budget. */
  truncated: boolean;
}

/** Converts `ArgocdLiveDiffResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdLiveDiffResponseSerializer = {
  parse(json: any, path = "$"): ArgocdLiveDiffResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["items", "truncated"]),
      items: decodeList(json["items"], path, "items", (item: any, p: string, i: number) =>
        ArgocdResourceDiffSerializer.parse(item, decodePath(p, i))
      ),
      truncated: decodeBoolean(json["truncated"], path, "truncated"),
    };
  },

  serialize(value: ArgocdLiveDiffResponse): any {
    return {
      ...extraProperties(value, ["items", "truncated"]),
      items: value.items.map((item: any) => ArgocdResourceDiffSerializer.serialize(item)),
      truncated: value.truncated,
    };
  },
};
