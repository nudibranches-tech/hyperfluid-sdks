// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";

export interface KafkaConfigEntry {
  name: string;
  readOnly: boolean;
  sensitive: boolean;
  source: string;
  /** Absent for a sensitive entry. */
  value?: string | null | undefined;
}

/** Converts `KafkaConfigEntry` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaConfigEntrySerializer = {
  parse(json: any, path = "$"): KafkaConfigEntry {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["name", "read_only", "sensitive", "source", "value"]),
      name: decodeString(json["name"], path, "name"),
      readOnly: decodeBoolean(json["read_only"], path, "read_only"),
      sensitive: decodeBoolean(json["sensitive"], path, "sensitive"),
      source: decodeString(json["source"], path, "source"),
      value:
        json["value"] != null
          ? decodeString(json["value"], path, "value")
          : json["value"],
    };
  },

  serialize(value: KafkaConfigEntry): any {
    return {
      ...extraProperties(value, ["name", "readOnly", "sensitive", "source", "value"]),
      name: value.name,
      read_only: value.readOnly,
      sensitive: value.sensitive,
      source: value.source,
      value: value.value,
    };
  },
};
