// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import { type EdgeSpec, EdgeSpecSerializer } from "./edgeSpec.js";
import { type FunctionalSpec, FunctionalSpecSerializer } from "./functionalSpec.js";
import { type InfraSpec, InfraSpecSerializer } from "./infraSpec.js";
import { type ProductSpec, ProductSpecSerializer } from "./productSpec.js";
import { type TechnicalSpec, TechnicalSpecSerializer } from "./technicalSpec.js";

export interface Spec {
  edges?: EdgeSpec | undefined;
  functional?: FunctionalSpec | undefined;
  infra?: InfraSpec | undefined;
  product?: ProductSpec | undefined;
  technical?: TechnicalSpec | undefined;
}

/** Converts `Spec` values from (`parse`) and to (`serialize`) their JSON form. */
export const SpecSerializer = {
  parse(json: any, path = "$"): Spec {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["edges", "functional", "infra", "product", "technical"]),
      edges:
        json["edges"] != null
          ? EdgeSpecSerializer.parse(json["edges"], decodePath(path, "edges"))
          : undefined,
      functional:
        json["functional"] != null
          ? FunctionalSpecSerializer.parse(
              json["functional"],
              decodePath(path, "functional")
            )
          : undefined,
      infra:
        json["infra"] != null
          ? InfraSpecSerializer.parse(json["infra"], decodePath(path, "infra"))
          : undefined,
      product:
        json["product"] != null
          ? ProductSpecSerializer.parse(json["product"], decodePath(path, "product"))
          : undefined,
      technical:
        json["technical"] != null
          ? TechnicalSpecSerializer.parse(
              json["technical"],
              decodePath(path, "technical")
            )
          : undefined,
    };
  },

  serialize(value: Spec): any {
    return {
      ...extraProperties(value, ["edges", "functional", "infra", "product", "technical"]),
      edges: value.edges != null ? EdgeSpecSerializer.serialize(value.edges) : undefined,
      functional:
        value.functional != null
          ? FunctionalSpecSerializer.serialize(value.functional)
          : undefined,
      infra: value.infra != null ? InfraSpecSerializer.serialize(value.infra) : undefined,
      product:
        value.product != null
          ? ProductSpecSerializer.serialize(value.product)
          : undefined,
      technical:
        value.technical != null
          ? TechnicalSpecSerializer.serialize(value.technical)
          : undefined,
    };
  },
};
