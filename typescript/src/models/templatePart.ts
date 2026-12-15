// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import { type PartKind, PartKindSerializer } from "./partKind.js";
import { type TemplateBucket, TemplateBucketSerializer } from "./templateBucket.js";
import { type TemplateDatabase, TemplateDatabaseSerializer } from "./templateDatabase.js";
import { type TemplateVolume, TemplateVolumeSerializer } from "./templateVolume.js";
/** One deployable part of a template, with what runs it and what it keeps. */
export interface TemplatePart {
  bucket?: TemplateBucket | null | undefined;
  database?: TemplateDatabase | null | undefined;
  /** The path the platform probes. */
  health: string;
  kind: PartKind | (string & {});
  name: string;
  port: number;
  /** "Python 3.12". */
  runtime: string;
  volume?: TemplateVolume | null | undefined;
}

/** Converts `TemplatePart` values from (`parse`) and to (`serialize`) their JSON form. */
export const TemplatePartSerializer = {
  parse(json: any, path = "$"): TemplatePart {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "bucket",
        "database",
        "health",
        "kind",
        "name",
        "port",
        "runtime",
        "volume",
      ]),
      bucket:
        json["bucket"] != null
          ? TemplateBucketSerializer.parse(json["bucket"], decodePath(path, "bucket"))
          : json["bucket"],
      database:
        json["database"] != null
          ? TemplateDatabaseSerializer.parse(
              json["database"],
              decodePath(path, "database")
            )
          : json["database"],
      health: decodeString(json["health"], path, "health"),
      kind: PartKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      name: decodeString(json["name"], path, "name"),
      port: decodeInteger(json["port"], path, "port"),
      runtime: decodeString(json["runtime"], path, "runtime"),
      volume:
        json["volume"] != null
          ? TemplateVolumeSerializer.parse(json["volume"], decodePath(path, "volume"))
          : json["volume"],
    };
  },

  serialize(value: TemplatePart): any {
    return {
      ...extraProperties(value, [
        "bucket",
        "database",
        "health",
        "kind",
        "name",
        "port",
        "runtime",
        "volume",
      ]),
      bucket:
        value.bucket != null
          ? TemplateBucketSerializer.serialize(value.bucket)
          : value.bucket,
      database:
        value.database != null
          ? TemplateDatabaseSerializer.serialize(value.database)
          : value.database,
      health: value.health,
      kind: PartKindSerializer.serialize(value.kind),
      name: value.name,
      port: value.port,
      runtime: value.runtime,
      volume:
        value.volume != null
          ? TemplateVolumeSerializer.serialize(value.volume)
          : value.volume,
    };
  },
};
