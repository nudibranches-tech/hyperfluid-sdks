// this file is @generated
import { decodeString } from "../decode.js";
/** The two kinds of pod of a Flink deployment, for narrowing its logs. */
export const FlinkComponent = {
  Jobmanager: "jobmanager",
  Taskmanager: "taskmanager",
} as const;
export type FlinkComponent = (typeof FlinkComponent)[keyof typeof FlinkComponent];

/** Converts `FlinkComponent` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlinkComponentSerializer = {
  parse(json: any, path = "$"): FlinkComponent {
    return decodeString(json, path) as FlinkComponent;
  },

  serialize(value: FlinkComponent | (string & {})): any {
    return value;
  },
};
