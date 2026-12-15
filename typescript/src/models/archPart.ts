// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import { type FactOrigin, FactOriginSerializer } from "./factOrigin.js";
import { type PartKind, PartKindSerializer } from "./partKind.js";
/** A deployable part: what builds it, what the Spec says of it, what it runs on. */
export interface ArchPart {
  builtFrom?: FactOrigin | null | undefined;
  declaredIn?: FactOrigin | null | undefined;
  health?: string | null | undefined;
  /** The base image (`python:3.12-slim`). */
  image?: string | null | undefined;
  kind?: (PartKind | (string & {})) | null | undefined;
  port?: number | null | undefined;
  /** "Python 3.12", read from the Dockerfile's base image. */
  runtime?: string | null | undefined;
  runtimeFrom?: FactOrigin | null | undefined;
  slug: string;
}

/** Converts `ArchPart` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArchPartSerializer = {
  parse(json: any, path = "$"): ArchPart {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "built_from",
        "declared_in",
        "health",
        "image",
        "kind",
        "port",
        "runtime",
        "runtime_from",
        "slug",
      ]),
      builtFrom:
        json["built_from"] != null
          ? FactOriginSerializer.parse(json["built_from"], decodePath(path, "built_from"))
          : json["built_from"],
      declaredIn:
        json["declared_in"] != null
          ? FactOriginSerializer.parse(
              json["declared_in"],
              decodePath(path, "declared_in")
            )
          : json["declared_in"],
      health:
        json["health"] != null
          ? decodeString(json["health"], path, "health")
          : json["health"],
      image:
        json["image"] != null
          ? decodeString(json["image"], path, "image")
          : json["image"],
      kind:
        json["kind"] != null
          ? PartKindSerializer.parse(json["kind"], decodePath(path, "kind"))
          : json["kind"],
      port:
        json["port"] != null ? decodeInteger(json["port"], path, "port") : json["port"],
      runtime:
        json["runtime"] != null
          ? decodeString(json["runtime"], path, "runtime")
          : json["runtime"],
      runtimeFrom:
        json["runtime_from"] != null
          ? FactOriginSerializer.parse(
              json["runtime_from"],
              decodePath(path, "runtime_from")
            )
          : json["runtime_from"],
      slug: decodeString(json["slug"], path, "slug"),
    };
  },

  serialize(value: ArchPart): any {
    return {
      ...extraProperties(value, [
        "builtFrom",
        "declaredIn",
        "health",
        "image",
        "kind",
        "port",
        "runtime",
        "runtimeFrom",
        "slug",
      ]),
      built_from:
        value.builtFrom != null
          ? FactOriginSerializer.serialize(value.builtFrom)
          : value.builtFrom,
      declared_in:
        value.declaredIn != null
          ? FactOriginSerializer.serialize(value.declaredIn)
          : value.declaredIn,
      health: value.health,
      image: value.image,
      kind: value.kind != null ? PartKindSerializer.serialize(value.kind) : value.kind,
      port: value.port,
      runtime: value.runtime,
      runtime_from:
        value.runtimeFrom != null
          ? FactOriginSerializer.serialize(value.runtimeFrom)
          : value.runtimeFrom,
      slug: value.slug,
    };
  },
};
