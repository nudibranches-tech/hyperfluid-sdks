// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type OfferedModelView, OfferedModelViewSerializer } from "./offeredModelView.js";
import { type ResourceKindView, ResourceKindViewSerializer } from "./resourceKindView.js";
/** What a product's Spec may declare as resources, as the organization offers it now. */
export interface ResourceKindsView {
  kinds: ResourceKindView[];
  /** The models a `model` resource may name. */
  models: OfferedModelView[];
  /** What every resource name of the product starts with (`ygg-<product>-`). */
  namePrefix: string;
}

/** Converts `ResourceKindsView` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResourceKindsViewSerializer = {
  parse(json: any, path = "$"): ResourceKindsView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kinds", "models", "name_prefix"]),
      kinds: decodeList(json["kinds"], path, "kinds", (item: any, p: string, i: number) =>
        ResourceKindViewSerializer.parse(item, decodePath(p, i))
      ),
      models: decodeList(
        json["models"],
        path,
        "models",
        (item: any, p: string, i: number) =>
          OfferedModelViewSerializer.parse(item, decodePath(p, i))
      ),
      namePrefix: decodeString(json["name_prefix"], path, "name_prefix"),
    };
  },

  serialize(value: ResourceKindsView): any {
    return {
      ...extraProperties(value, ["kinds", "models", "namePrefix"]),
      kinds: value.kinds.map((item: any) => ResourceKindViewSerializer.serialize(item)),
      models: value.models.map((item: any) => OfferedModelViewSerializer.serialize(item)),
      name_prefix: value.namePrefix,
    };
  },
};
