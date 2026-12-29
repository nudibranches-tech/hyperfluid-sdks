// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type KafkaOperationDto,
  KafkaOperationDtoSerializer,
} from "./kafkaOperationDto.js";
import {
  type KafkaPatternTypeDto,
  KafkaPatternTypeDtoSerializer,
} from "./kafkaPatternTypeDto.js";
import {
  type KafkaResourceTypeDto,
  KafkaResourceTypeDtoSerializer,
} from "./kafkaResourceTypeDto.js";

export interface KafkaGrantDto {
  /** 1 to 249 characters. A topic name uses the characters Kafka accepts for one. */
  name: string;
  /**
   * At least one operation. `write` does not imply `read`; `describe` is implied by any
   * other operation on the resource.
   */
  operations: KafkaOperationDto[];
  patternType: KafkaPatternTypeDto;
  resourceType: KafkaResourceTypeDto;
}

/** Converts `KafkaGrantDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaGrantDtoSerializer = {
  parse(json: any, path = "$"): KafkaGrantDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["name", "operations", "pattern_type", "resource_type"]),
      name: decodeString(json["name"], path, "name"),
      operations: decodeList(
        json["operations"],
        path,
        "operations",
        (item: any, p: string, i: number) =>
          KafkaOperationDtoSerializer.parse(item, decodePath(p, i))
      ),
      patternType: KafkaPatternTypeDtoSerializer.parse(
        json["pattern_type"],
        decodePath(path, "pattern_type")
      ),
      resourceType: KafkaResourceTypeDtoSerializer.parse(
        json["resource_type"],
        decodePath(path, "resource_type")
      ),
    };
  },

  serialize(value: KafkaGrantDto): any {
    return {
      ...extraProperties(value, ["name", "operations", "patternType", "resourceType"]),
      name: value.name,
      operations: value.operations.map((item: any) =>
        KafkaOperationDtoSerializer.serialize(item)
      ),
      pattern_type: KafkaPatternTypeDtoSerializer.serialize(value.patternType),
      resource_type: KafkaResourceTypeDtoSerializer.serialize(value.resourceType),
    };
  },
};
