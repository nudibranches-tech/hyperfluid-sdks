// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface FlinkJobGraphVertex {
  /** `ok`, `low` or `high`; absent while Flink has not sampled the vertex. */
  backpressure?: string | null | undefined;
  id: string;
  name: string;
  parallelism: number;
  recordsIn: number;
  recordsOut: number;
  status: string;
}

/** Converts `FlinkJobGraphVertex` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlinkJobGraphVertexSerializer = {
  parse(json: any, path = "$"): FlinkJobGraphVertex {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "backpressure",
        "id",
        "name",
        "parallelism",
        "records_in",
        "records_out",
        "status",
      ]),
      backpressure:
        json["backpressure"] != null
          ? decodeString(json["backpressure"], path, "backpressure")
          : json["backpressure"],
      id: decodeString(json["id"], path, "id"),
      name: decodeString(json["name"], path, "name"),
      parallelism: decodeInteger(json["parallelism"], path, "parallelism"),
      recordsIn: decodeInteger(json["records_in"], path, "records_in"),
      recordsOut: decodeInteger(json["records_out"], path, "records_out"),
      status: decodeString(json["status"], path, "status"),
    };
  },

  serialize(value: FlinkJobGraphVertex): any {
    return {
      ...extraProperties(value, [
        "backpressure",
        "id",
        "name",
        "parallelism",
        "recordsIn",
        "recordsOut",
        "status",
      ]),
      backpressure: value.backpressure,
      id: value.id,
      name: value.name,
      parallelism: value.parallelism,
      records_in: value.recordsIn,
      records_out: value.recordsOut,
      status: value.status,
    };
  },
};
