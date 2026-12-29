// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/** A jar of the harbor's artifact store. */
export interface FlinkJarDto {
  args?: string[] | undefined;
  artifactId: string;
  entryClass?: string | null | undefined;
}

/** Converts `FlinkJarDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlinkJarDtoSerializer = {
  parse(json: any, path = "$"): FlinkJarDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["args", "artifact_id", "entry_class"]),
      args:
        json["args"] != null
          ? decodeList(json["args"], path, "args", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : undefined,
      artifactId: decodeString(json["artifact_id"], path, "artifact_id"),
      entryClass:
        json["entry_class"] != null
          ? decodeString(json["entry_class"], path, "entry_class")
          : json["entry_class"],
    };
  },

  serialize(value: FlinkJarDto): any {
    return {
      ...extraProperties(value, ["args", "artifactId", "entryClass"]),
      args: value.args,
      artifact_id: value.artifactId,
      entry_class: value.entryClass,
    };
  },
};
