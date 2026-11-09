// this file is @generated
import { decodeString } from "../decode.js";
/**
 * The service kinds an environment may be granted egress to — exactly the
 * kinds the ServiceLink controller's `pod_selector_labels` can resolve into a
 * pod selector + port (`Pipeline` is deliberately absent: nothing connects
 * *to* a pipeline). Serialised PascalCase like `ServiceLinkKind` so the
 * operator maps 1:1.
 *
 * `Trino` is the door a managed Trino connection needs. It is not the
 * governed-SQL path from DAG code — that one goes through Bifrost and is part
 * of the task-egress baseline, which is why this kind used to be absent —
 * but a connection that hands `TrinoHook` a coordinator address needs the
 * coordinator reachable, and a connection implies its own link so the path
 * opens with the connection and closes when it is withdrawn.
 */
export const AirflowLinkKind = {
  ManagedPostgreSql: "ManagedPostgreSQL",
  ContainerApp: "ContainerApp",
  Kafka: "Kafka",
  HfKeyValueCache: "HfKeyValueCache",
  Trino: "Trino",
} as const;
export type AirflowLinkKind = (typeof AirflowLinkKind)[keyof typeof AirflowLinkKind];

/** Converts `AirflowLinkKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const AirflowLinkKindSerializer = {
  parse(json: any, path = "$"): AirflowLinkKind {
    return decodeString(json, path) as AirflowLinkKind;
  },

  serialize(value: AirflowLinkKind | (string & {})): any {
    return value;
  },
};
