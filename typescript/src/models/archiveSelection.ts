// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/**
 * The objects a person picked in one folder, exported as one zip. Zip entry names are the keys minus `base_prefix`, so a picked folder
 * keeps its tree.
 */
export interface ArchiveSelection {
  /** The folder the person is in: `""` or a value ending in `/`. */
  basePrefix: string;
  /** Objects, each under `base_prefix`. */
  keys?: string[] | undefined;
  /** Folders, each under `base_prefix` and ending in `/`. */
  prefixes?: string[] | undefined;
}

/** Converts `ArchiveSelection` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArchiveSelectionSerializer = {
  parse(json: any, path = "$"): ArchiveSelection {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["base_prefix", "keys", "prefixes"]),
      basePrefix: decodeString(json["base_prefix"], path, "base_prefix"),
      keys:
        json["keys"] != null
          ? decodeList(json["keys"], path, "keys", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : undefined,
      prefixes:
        json["prefixes"] != null
          ? decodeList(
              json["prefixes"],
              path,
              "prefixes",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
    };
  },

  serialize(value: ArchiveSelection): any {
    return {
      ...extraProperties(value, ["basePrefix", "keys", "prefixes"]),
      base_prefix: value.basePrefix,
      keys: value.keys,
      prefixes: value.prefixes,
    };
  },
};
