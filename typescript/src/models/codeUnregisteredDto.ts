// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type CodeSessionConditionDto,
  CodeSessionConditionDtoSerializer,
} from "./codeSessionConditionDto.js";
import {
  type CodeUnregisteredState,
  CodeUnregisteredStateSerializer,
} from "./codeUnregisteredState.js";
/**
 * A session of the caller's without a console id: still waiting for the
 * operator to register it, or refused (an owner it does not resolve, a CR
 * outside its environment's namespace…). It is addressed by its CR name under
 * `/sessions/by-name/{name}`, for deletion and, once refused, retry only.
 */
export interface CodeUnregisteredDto {
  conditions: CodeSessionConditionDto[];
  /** What the operator reported, when it wrote something. */
  message?: string | null | undefined;
  /**
   * Its last activity is under two minutes old (the server's clock): a
   * pending one is worth polling for.
   */
  recent: boolean;
  /**
   * A retry was requested and the operator has not acted on it yet (for
   * at most two minutes).
   */
  retryPending: boolean;
  state: CodeUnregisteredState | (string & {});
}

/** Converts `CodeUnregisteredDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeUnregisteredDtoSerializer = {
  parse(json: any, path = "$"): CodeUnregisteredDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "conditions",
        "message",
        "recent",
        "retry_pending",
        "state",
      ]),
      conditions: decodeList(
        json["conditions"],
        path,
        "conditions",
        (item: any, p: string, i: number) =>
          CodeSessionConditionDtoSerializer.parse(item, decodePath(p, i))
      ),
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      recent: decodeBoolean(json["recent"], path, "recent"),
      retryPending: decodeBoolean(json["retry_pending"], path, "retry_pending"),
      state: CodeUnregisteredStateSerializer.parse(
        json["state"],
        decodePath(path, "state")
      ),
    };
  },

  serialize(value: CodeUnregisteredDto): any {
    return {
      ...extraProperties(value, [
        "conditions",
        "message",
        "recent",
        "retryPending",
        "state",
      ]),
      conditions: value.conditions.map((item: any) =>
        CodeSessionConditionDtoSerializer.serialize(item)
      ),
      message: value.message,
      recent: value.recent,
      retry_pending: value.retryPending,
      state: CodeUnregisteredStateSerializer.serialize(value.state),
    };
  },
};
