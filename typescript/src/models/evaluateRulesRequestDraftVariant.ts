// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type DraftSpec, DraftSpecSerializer } from "./draftSpec.js";
import { type Resource, ResourceSerializer } from "./resource.js";
/**
 * A drafted Spec, before anything is written. With `product_id`, it is compared with what that
 * product's Production runs and exposes the parts that product's `main` exposes; without, it
 * is a first version on the default template, exposing that template's `web` parts.
 */
export interface EvaluateRulesRequestDraftVariant {
  from: "draft";
  productId?: string | null | undefined;
  /** The resources the version needs beside those its `spec.versions` say they need. */
  resources?: Resource[] | undefined;
  spec: DraftSpec;
}

/** Converts `EvaluateRulesRequestDraftVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const EvaluateRulesRequestDraftVariantSerializer = {
  parse(json: any, path = "$"): EvaluateRulesRequestDraftVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["from", "product_id", "resources", "spec"]),
      from:
        json["from"] != null
          ? (decodeString(json["from"], path, "from") as "draft")
          : "draft",
      productId:
        json["product_id"] != null
          ? decodeString(json["product_id"], path, "product_id")
          : json["product_id"],
      resources:
        json["resources"] != null
          ? decodeList(
              json["resources"],
              path,
              "resources",
              (item: any, p: string, i: number) =>
                ResourceSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      spec: DraftSpecSerializer.parse(json["spec"], decodePath(path, "spec")),
    };
  },

  serialize(value: EvaluateRulesRequestDraftVariant): any {
    return {
      ...extraProperties(value, ["from", "productId", "resources", "spec"]),
      from: value.from ?? "draft",
      product_id: value.productId,
      resources:
        value.resources != null
          ? value.resources.map((item: any) => ResourceSerializer.serialize(item))
          : undefined,
      spec: DraftSpecSerializer.serialize(value.spec),
    };
  },
};
