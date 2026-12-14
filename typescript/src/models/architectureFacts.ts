// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type ArchDatabase, ArchDatabaseSerializer } from "./archDatabase.js";
import { type ArchLink, ArchLinkSerializer } from "./archLink.js";
import { type ArchPart, ArchPartSerializer } from "./archPart.js";
import { type ArchResource, ArchResourceSerializer } from "./archResource.js";
import { type ArchVolume, ArchVolumeSerializer } from "./archVolume.js";
import { type MigrationFile, MigrationFileSerializer } from "./migrationFile.js";
/** The architecture at one commit. */
export interface ArchitectureFacts {
  commitSha: string;
  databases: ArchDatabase[];
  /** What could not be read: shown, never a reason to hide the rest. */
  issues: string[];
  links: ArchLink[];
  /** Every migration file, in the order the app applies them. */
  migrations: MigrationFile[];
  parts: ArchPart[];
  resources: ArchResource[];
  volumes: ArchVolume[];
}

/** Converts `ArchitectureFacts` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArchitectureFactsSerializer = {
  parse(json: any, path = "$"): ArchitectureFacts {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "commit_sha",
        "databases",
        "issues",
        "links",
        "migrations",
        "parts",
        "resources",
        "volumes",
      ]),
      commitSha: decodeString(json["commit_sha"], path, "commit_sha"),
      databases: decodeList(
        json["databases"],
        path,
        "databases",
        (item: any, p: string, i: number) =>
          ArchDatabaseSerializer.parse(item, decodePath(p, i))
      ),
      issues: decodeList(
        json["issues"],
        path,
        "issues",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      links: decodeList(json["links"], path, "links", (item: any, p: string, i: number) =>
        ArchLinkSerializer.parse(item, decodePath(p, i))
      ),
      migrations: decodeList(
        json["migrations"],
        path,
        "migrations",
        (item: any, p: string, i: number) =>
          MigrationFileSerializer.parse(item, decodePath(p, i))
      ),
      parts: decodeList(json["parts"], path, "parts", (item: any, p: string, i: number) =>
        ArchPartSerializer.parse(item, decodePath(p, i))
      ),
      resources: decodeList(
        json["resources"],
        path,
        "resources",
        (item: any, p: string, i: number) =>
          ArchResourceSerializer.parse(item, decodePath(p, i))
      ),
      volumes: decodeList(
        json["volumes"],
        path,
        "volumes",
        (item: any, p: string, i: number) =>
          ArchVolumeSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: ArchitectureFacts): any {
    return {
      ...extraProperties(value, [
        "commitSha",
        "databases",
        "issues",
        "links",
        "migrations",
        "parts",
        "resources",
        "volumes",
      ]),
      commit_sha: value.commitSha,
      databases: value.databases.map((item: any) =>
        ArchDatabaseSerializer.serialize(item)
      ),
      issues: value.issues,
      links: value.links.map((item: any) => ArchLinkSerializer.serialize(item)),
      migrations: value.migrations.map((item: any) =>
        MigrationFileSerializer.serialize(item)
      ),
      parts: value.parts.map((item: any) => ArchPartSerializer.serialize(item)),
      resources: value.resources.map((item: any) =>
        ArchResourceSerializer.serialize(item)
      ),
      volumes: value.volumes.map((item: any) => ArchVolumeSerializer.serialize(item)),
    };
  },
};
