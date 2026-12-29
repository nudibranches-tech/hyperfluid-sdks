// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import {
  type KafkaExternalAccessModeDto,
  KafkaExternalAccessModeDtoSerializer,
} from "./kafkaExternalAccessModeDto.js";

export interface KafkaExternalAccessDto {
  mode: KafkaExternalAccessModeDto;
}

/** Converts `KafkaExternalAccessDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaExternalAccessDtoSerializer = {
  parse(json: any, path = "$"): KafkaExternalAccessDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["mode"]),
      mode: KafkaExternalAccessModeDtoSerializer.parse(
        json["mode"],
        decodePath(path, "mode")
      ),
    };
  },

  serialize(value: KafkaExternalAccessDto): any {
    return {
      ...extraProperties(value, ["mode"]),
      mode: KafkaExternalAccessModeDtoSerializer.serialize(value.mode),
    };
  },
};
