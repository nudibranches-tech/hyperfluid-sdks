// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import {
  type StreamConnectorActionDto,
  StreamConnectorActionDtoSerializer,
} from "./streamConnectorActionDto.js";

export interface StreamConnectorActionRequest {
  action: StreamConnectorActionDto;
}

/** Converts `StreamConnectorActionRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const StreamConnectorActionRequestSerializer = {
  parse(json: any, path = "$"): StreamConnectorActionRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["action"]),
      action: StreamConnectorActionDtoSerializer.parse(
        json["action"],
        decodePath(path, "action")
      ),
    };
  },

  serialize(value: StreamConnectorActionRequest): any {
    return {
      ...extraProperties(value, ["action"]),
      action: StreamConnectorActionDtoSerializer.serialize(value.action),
    };
  },
};
