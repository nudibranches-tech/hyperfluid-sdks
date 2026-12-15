// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type FactOrigin, FactOriginSerializer } from "./factOrigin.js";
import { type LinkKind, LinkKindSerializer } from "./linkKind.js";
/** An arrow of the diagram. */
export interface ArchLink {
  declaredIn: FactOrigin;
  /** A part's slug, or `users`. */
  from: string;
  kind: LinkKind | (string & {});
  /** `:8000`, a version range. */
  label?: string | null | undefined;
  /** `uses` another product's Interface: that product. */
  product?: string | null | undefined;
  /** A part's slug, a database's or resource's id, or an Interface's key. */
  to: string;
}

/** Converts `ArchLink` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArchLinkSerializer = {
  parse(json: any, path = "$"): ArchLink {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["declared_in", "from", "kind", "label", "product", "to"]),
      declaredIn: FactOriginSerializer.parse(
        json["declared_in"],
        decodePath(path, "declared_in")
      ),
      from: decodeString(json["from"], path, "from"),
      kind: LinkKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      label:
        json["label"] != null
          ? decodeString(json["label"], path, "label")
          : json["label"],
      product:
        json["product"] != null
          ? decodeString(json["product"], path, "product")
          : json["product"],
      to: decodeString(json["to"], path, "to"),
    };
  },

  serialize(value: ArchLink): any {
    return {
      ...extraProperties(value, ["declaredIn", "from", "kind", "label", "product", "to"]),
      declared_in: FactOriginSerializer.serialize(value.declaredIn),
      from: value.from,
      kind: LinkKindSerializer.serialize(value.kind),
      label: value.label,
      product: value.product,
      to: value.to,
    };
  },
};
