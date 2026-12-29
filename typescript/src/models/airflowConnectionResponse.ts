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
  type AirflowConnectionConditionResponse,
  AirflowConnectionConditionResponseSerializer,
} from "./airflowConnectionConditionResponse.js";

export interface AirflowConnectionResponse {
  airflowName: string;
  /**
   * Name of the `HFBucket` a `Bucket` connection targets, and nothing else
   * about it.
   */
  bucketRef?: string | null | undefined;
  /**
   * The Trino catalog this connection opens against. Present only for a
   * `Trino` connection, where it is always set (it is required for the
   * type).
   */
  catalog?: string | null | undefined;
  collision: boolean;
  collisionExistingConnectionType?: string | null | undefined;
  conditions: AirflowConnectionConditionResponse[];
  connId: string;
  connectionType: string;
  /**
   * Whether Airflow's own `POST /connections/test` can say anything true
   * about this connection's type.
   */
  connectivityTestable: boolean;
  createdAt?: string | null | undefined;
  /** Unique id of this connection. It is not the environment's id. */
  id?: string | null | undefined;
  lastConnectionTest?: string | null | undefined;
  lastConnectionTestAt?: string | null | undefined;
  lastDriftCheckAt?: string | null | undefined;
  managedPostgresqlRef?: string | null | undefined;
  name: string;
  /** The level the user PINNED, absent when they said nothing. */
  permissionLevel?: string | null | undefined;
  /** Whether `permission_level` means anything for this connection's type. */
  permissionLevelApplies: boolean;
  phase: string;
  /**
   * The level actually in force: the pin above, or the platform's default
   * when there is none.
   */
  resolvedPermissionLevel: string;
  sourceApplied?: boolean | null | undefined;
  /**
   * `status.observedGeneration == metadata.generation`. Without it a spec
   * the platform has not looked at yet and one it has looked at and cannot
   * satisfy render identically, and the console cannot tell the user which
   * of the two it is looking at.
   */
  specObserved: boolean;
  /** Present only while this exact collision can be explicitly authorized. */
  takeoverChallenge?: string | null | undefined;
  /**
   * Name of the Trino `DataDock` a `Trino` connection targets, and nothing
   * else about it.
   */
  trinoRef?: string | null | undefined;
  updatedAt?: string | null | undefined;
}

/** Converts `AirflowConnectionResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AirflowConnectionResponseSerializer = {
  parse(json: any, path = "$"): AirflowConnectionResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "airflow_name",
        "bucket_ref",
        "catalog",
        "collision",
        "collision_existing_connection_type",
        "conditions",
        "conn_id",
        "connection_type",
        "connectivity_testable",
        "created_at",
        "id",
        "last_connection_test",
        "last_connection_test_at",
        "last_drift_check_at",
        "managed_postgresql_ref",
        "name",
        "permission_level",
        "permission_level_applies",
        "phase",
        "resolved_permission_level",
        "source_applied",
        "spec_observed",
        "takeover_challenge",
        "trino_ref",
        "updated_at",
      ]),
      airflowName: decodeString(json["airflow_name"], path, "airflow_name"),
      bucketRef:
        json["bucket_ref"] != null
          ? decodeString(json["bucket_ref"], path, "bucket_ref")
          : json["bucket_ref"],
      catalog:
        json["catalog"] != null
          ? decodeString(json["catalog"], path, "catalog")
          : json["catalog"],
      collision: decodeBoolean(json["collision"], path, "collision"),
      collisionExistingConnectionType:
        json["collision_existing_connection_type"] != null
          ? decodeString(
              json["collision_existing_connection_type"],
              path,
              "collision_existing_connection_type"
            )
          : json["collision_existing_connection_type"],
      conditions: decodeList(
        json["conditions"],
        path,
        "conditions",
        (item: any, p: string, i: number) =>
          AirflowConnectionConditionResponseSerializer.parse(item, decodePath(p, i))
      ),
      connId: decodeString(json["conn_id"], path, "conn_id"),
      connectionType: decodeString(json["connection_type"], path, "connection_type"),
      connectivityTestable: decodeBoolean(
        json["connectivity_testable"],
        path,
        "connectivity_testable"
      ),
      createdAt:
        json["created_at"] != null
          ? decodeString(json["created_at"], path, "created_at")
          : json["created_at"],
      id: json["id"] != null ? decodeString(json["id"], path, "id") : json["id"],
      lastConnectionTest:
        json["last_connection_test"] != null
          ? decodeString(json["last_connection_test"], path, "last_connection_test")
          : json["last_connection_test"],
      lastConnectionTestAt:
        json["last_connection_test_at"] != null
          ? decodeString(json["last_connection_test_at"], path, "last_connection_test_at")
          : json["last_connection_test_at"],
      lastDriftCheckAt:
        json["last_drift_check_at"] != null
          ? decodeString(json["last_drift_check_at"], path, "last_drift_check_at")
          : json["last_drift_check_at"],
      managedPostgresqlRef:
        json["managed_postgresql_ref"] != null
          ? decodeString(json["managed_postgresql_ref"], path, "managed_postgresql_ref")
          : json["managed_postgresql_ref"],
      name: decodeString(json["name"], path, "name"),
      permissionLevel:
        json["permission_level"] != null
          ? decodeString(json["permission_level"], path, "permission_level")
          : json["permission_level"],
      permissionLevelApplies: decodeBoolean(
        json["permission_level_applies"],
        path,
        "permission_level_applies"
      ),
      phase: decodeString(json["phase"], path, "phase"),
      resolvedPermissionLevel: decodeString(
        json["resolved_permission_level"],
        path,
        "resolved_permission_level"
      ),
      sourceApplied:
        json["source_applied"] != null
          ? decodeBoolean(json["source_applied"], path, "source_applied")
          : json["source_applied"],
      specObserved: decodeBoolean(json["spec_observed"], path, "spec_observed"),
      takeoverChallenge:
        json["takeover_challenge"] != null
          ? decodeString(json["takeover_challenge"], path, "takeover_challenge")
          : json["takeover_challenge"],
      trinoRef:
        json["trino_ref"] != null
          ? decodeString(json["trino_ref"], path, "trino_ref")
          : json["trino_ref"],
      updatedAt:
        json["updated_at"] != null
          ? decodeString(json["updated_at"], path, "updated_at")
          : json["updated_at"],
    };
  },

  serialize(value: AirflowConnectionResponse): any {
    return {
      ...extraProperties(value, [
        "airflowName",
        "bucketRef",
        "catalog",
        "collision",
        "collisionExistingConnectionType",
        "conditions",
        "connId",
        "connectionType",
        "connectivityTestable",
        "createdAt",
        "id",
        "lastConnectionTest",
        "lastConnectionTestAt",
        "lastDriftCheckAt",
        "managedPostgresqlRef",
        "name",
        "permissionLevel",
        "permissionLevelApplies",
        "phase",
        "resolvedPermissionLevel",
        "sourceApplied",
        "specObserved",
        "takeoverChallenge",
        "trinoRef",
        "updatedAt",
      ]),
      airflow_name: value.airflowName,
      bucket_ref: value.bucketRef,
      catalog: value.catalog,
      collision: value.collision,
      collision_existing_connection_type: value.collisionExistingConnectionType,
      conditions: value.conditions.map((item: any) =>
        AirflowConnectionConditionResponseSerializer.serialize(item)
      ),
      conn_id: value.connId,
      connection_type: value.connectionType,
      connectivity_testable: value.connectivityTestable,
      created_at: value.createdAt,
      id: value.id,
      last_connection_test: value.lastConnectionTest,
      last_connection_test_at: value.lastConnectionTestAt,
      last_drift_check_at: value.lastDriftCheckAt,
      managed_postgresql_ref: value.managedPostgresqlRef,
      name: value.name,
      permission_level: value.permissionLevel,
      permission_level_applies: value.permissionLevelApplies,
      phase: value.phase,
      resolved_permission_level: value.resolvedPermissionLevel,
      source_applied: value.sourceApplied,
      spec_observed: value.specObserved,
      takeover_challenge: value.takeoverChallenge,
      trino_ref: value.trinoRef,
      updated_at: value.updatedAt,
    };
  },
};
