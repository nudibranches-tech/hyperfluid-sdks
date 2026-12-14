// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodePath } from "../decode.js";
import { type ModelCheck, ModelCheckSerializer } from "./modelCheck.js";
import { type ReadinessItem, ReadinessItemSerializer } from "./readinessItem.js";
/**
 * What `GET …/yggdrasil/readiness` returns: what the environment still needs, empty when an app
 * can go from a need to a running build.
 */
export interface SetupReadiness {
  items: ReadinessItem[];
  model?: ModelCheck | null | undefined;
  /** Nothing blocks: Start is offered. */
  ready: boolean;
}

/** Converts `SetupReadiness` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetupReadinessSerializer = {
  parse(json: any, path = "$"): SetupReadiness {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["items", "model", "ready"]),
      items: decodeList(json["items"], path, "items", (item: any, p: string, i: number) =>
        ReadinessItemSerializer.parse(item, decodePath(p, i))
      ),
      model:
        json["model"] != null
          ? ModelCheckSerializer.parse(json["model"], decodePath(path, "model"))
          : json["model"],
      ready: decodeBoolean(json["ready"], path, "ready"),
    };
  },

  serialize(value: SetupReadiness): any {
    return {
      ...extraProperties(value, ["items", "model", "ready"]),
      items: value.items.map((item: any) => ReadinessItemSerializer.serialize(item)),
      model:
        value.model != null ? ModelCheckSerializer.serialize(value.model) : value.model,
      ready: value.ready,
    };
  },
};
