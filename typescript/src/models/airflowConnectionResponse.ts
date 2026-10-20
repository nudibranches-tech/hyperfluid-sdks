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
   *
   * The endpoint, the access key id and the region of the scoped identity
   * behind it are deliberately absent: they are `PlatformS3Identity`
   * internals, and the frozen contract §7 keeps host- and login-shaped
   * fields out of the projection precisely so that a read of the console API
   * can never assemble half a credential.
   */
  bucketRef?: string | null | undefined;
  /**
   * The Trino catalog this connection opens against. Present only for a
   * `Trino` connection, where it is always set (it is required for the
   * type).
   *
   * Projected after reading §7's actual list — "environment UID, ownership
   * nonce, collision observation digest, secret references, secret
   * IDs/names, host, port, schema, login, password, URI, raw `extra`" — and
   * it is none of them. It is not the row's `schema` column either: that is
   * Airflow's default-schema field, which the reconciler writes as `None`
   * for this type. What it is is the second half of the target the USER
   * named, sitting beside `trino_ref` for the same reason §7 admits the
   * "target display name": a console that could not read it back could not
   * render the edit form for a connection it just created, and would have to
   * ask the user to retype the catalog to change the dock.
   */
  catalog?: string | null | undefined;
  collision: boolean;
  collisionExistingConnectionType?: string | null | undefined;
  conditions: AirflowConnectionConditionResponse[];
  connId: string;
  connectionType: string;
  /**
   * Whether Airflow's own `POST /connections/test` can say anything true
   * about this connection's type (D8).
   *
   * `false` for a bucket connection, permanently and on every environment:
   * the AWS provider tests `sts:GetCallerIdentity` and discards the endpoint
   * override while doing it, so it would report `Failed` for a bucket a DAG
   * reads and writes perfectly well. The reconciler does not ask, which is
   * why `last_connection_test` above stays empty — and a console that read
   * that emptiness as "never tried" would offer an action that can only
   * disappoint. Sourced from `AirflowConnectionType`'s own predicate so the
   * rule has one home.
   */
  connectivityTestable: boolean;
  createdAt?: string | null | undefined;
  /** Kubernetes UID of this CR only. It is not the environment UID. */
  id?: string | null | undefined;
  lastConnectionTest?: string | null | undefined;
  lastConnectionTestAt?: string | null | undefined;
  lastDriftCheckAt?: string | null | undefined;
  managedPostgresqlRef?: string | null | undefined;
  name: string;
  /**
   * The level the user PINNED, absent when they said nothing.
   *
   * Absent is not "viewer": the two are distinguishable on purpose (the
   * platform default is resolved on every reconcile and never written into
   * the spec), so the console can say "the platform's default" rather than
   * claiming a choice the user never made. What that default currently
   * resolves to is `resolved_permission_level` below.
   */
  permissionLevel?: string | null | undefined;
  /**
   * Whether `permission_level` means anything for this connection's type
   * (D2).
   *
   * `false` for a Trino connection, permanently: it carries the
   * environment's own service account, whose grants are the customer's to
   * assign, so the platform grants the connection no authority for a level
   * to scale — the API refuses a level on this type with a `400` and the
   * reconciler refuses the spec with `PermissionLevelNotApplicable`. When
   * this is `false`, `resolved_permission_level` below describes nothing the
   * platform granted and must not be rendered. Sourced from a total match on
   * the type, so a fourth type has to answer the question.
   */
  permissionLevelApplies: boolean;
  phase: string;
  /**
   * The level actually in force: the pin above, or the platform's default
   * when there is none.
   *
   * Resolved through `PermissionLevel`'s own `Default`, which is the same
   * `unwrap_or_default()` both sources apply at reconcile time — a second
   * literal here would let the console display one level while the platform
   * granted another.
   *
   * Only meaningful where the knob applies: read
   * `permission_level_applies` above first. For a type the platform grants
   * no authority to, this field describes nothing — it is kept non-optional
   * because it predates that type and every existing client requires it.
   */
  resolvedPermissionLevel: string;
  sourceApplied?: boolean | null | undefined;
  /**
   * `status.observedGeneration == metadata.generation`. Without it a spec
   * the operator has not looked at yet and one it has looked at and cannot
   * satisfy render identically, and the console cannot tell the user which
   * of the two it is looking at.
   */
  specObserved: boolean;
  /** Present only while this exact collision can be explicitly authorized. */
  takeoverChallenge?: string | null | undefined;
  /**
   * Name of the Trino `DataDock` a `Trino` connection targets, and nothing
   * else about it.
   *
   * The dock's address is what is missing here, deliberately: it is
   * resolved at reconcile time from the dock's own resource, and the frozen
   * contract §7 keeps `host`, `port` and `URI` out of this response. The
   * name is the whole of what the declaration says, and it is the same
   * value a `PATCH` sends back to retarget.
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
