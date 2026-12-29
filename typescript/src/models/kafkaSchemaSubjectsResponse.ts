// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type KafkaSchemaSubjectRef,
  KafkaSchemaSubjectRefSerializer,
} from "./kafkaSchemaSubjectRef.js";

export interface KafkaSchemaSubjectsResponse {
  subjects: KafkaSchemaSubjectRef[];
  /**
   * The registry holds more subjects than one list answers: these are the first ones in
   * name order.
   */
  truncated?: boolean | undefined;
}

/** Converts `KafkaSchemaSubjectsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaSchemaSubjectsResponseSerializer = {
  parse(json: any, path = "$"): KafkaSchemaSubjectsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["subjects", "truncated"]),
      subjects: decodeList(
        json["subjects"],
        path,
        "subjects",
        (item: any, p: string, i: number) =>
          KafkaSchemaSubjectRefSerializer.parse(item, decodePath(p, i))
      ),
      truncated:
        json["truncated"] != null
          ? decodeBoolean(json["truncated"], path, "truncated")
          : undefined,
    };
  },

  serialize(value: KafkaSchemaSubjectsResponse): any {
    return {
      ...extraProperties(value, ["subjects", "truncated"]),
      subjects: value.subjects.map((item: any) =>
        KafkaSchemaSubjectRefSerializer.serialize(item)
      ),
      truncated: value.truncated,
    };
  },
};
