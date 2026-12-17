// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/** The log lines of one container of the import pod. */
export interface ManagedPostgresqlImportContainerLogs {
  /** `fetch` (download and pre-flight checks) or `restore` (psql / pg_restore). */
  container: string;
  lines: string[];
}

/** Converts `ManagedPostgresqlImportContainerLogs` values from (`parse`) and to (`serialize`) their JSON form. */
export const ManagedPostgresqlImportContainerLogsSerializer = {
  parse(json: any, path = "$"): ManagedPostgresqlImportContainerLogs {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["container", "lines"]),
      container: decodeString(json["container"], path, "container"),
      lines: decodeList(json["lines"], path, "lines", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
    };
  },

  serialize(value: ManagedPostgresqlImportContainerLogs): any {
    return {
      ...extraProperties(value, ["container", "lines"]),
      container: value.container,
      lines: value.lines,
    };
  },
};
