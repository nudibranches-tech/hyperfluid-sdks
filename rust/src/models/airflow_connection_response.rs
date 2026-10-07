// this file is @generated
use serde::{Deserialize, Serialize};

use super::airflow_connection_condition_response::AirflowConnectionConditionResponse;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AirflowConnectionResponse {
    pub airflow_name: String,

    /// Name of the `HFBucket` a `Bucket` connection targets, and nothing else
    /// about it.
    ///
    /// The endpoint, the access key id and the region of the scoped identity
    /// behind it are deliberately absent: they are `PlatformS3Identity`
    /// internals, and the frozen contract §7 keeps host- and login-shaped
    /// fields out of the projection precisely so that a read of the console API
    /// can never assemble half a credential.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub bucket_ref: Option<String>,

    /// The Trino catalog this connection opens against. Present only for a
    /// `Trino` connection, where it is always set (it is required for the
    /// type).
    ///
    /// Projected after reading §7's actual list — "environment UID, ownership
    /// nonce, collision observation digest, secret references, secret
    /// IDs/names, host, port, schema, login, password, URI, raw `extra`" — and
    /// it is none of them. It is not the row's `schema` column either: that is
    /// Airflow's default-schema field, which the reconciler writes as `None`
    /// for this type. What it is is the second half of the target the USER
    /// named, sitting beside `trino_ref` for the same reason §7 admits the
    /// "target display name": a console that could not read it back could not
    /// render the edit form for a connection it just created, and would have to
    /// ask the user to retype the catalog to change the dock.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub catalog: Option<String>,

    pub collision: bool,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub collision_existing_connection_type: Option<String>,

    pub conditions: Vec<AirflowConnectionConditionResponse>,

    pub conn_id: String,

    pub connection_type: String,

    /// Whether Airflow's own `POST /connections/test` can say anything true
    /// about this connection's type (D8).
    ///
    /// `false` for a bucket connection, permanently and on every environment:
    /// the AWS provider tests `sts:GetCallerIdentity` and discards the endpoint
    /// override while doing it, so it would report `Failed` for a bucket a DAG
    /// reads and writes perfectly well. The reconciler does not ask, which is
    /// why `last_connection_test` above stays empty — and a console that read
    /// that emptiness as "never tried" would offer an action that can only
    /// disappoint. Sourced from `AirflowConnectionType`'s own predicate so the
    /// rule has one home.
    pub connectivity_testable: bool,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub created_at: Option<String>,

    /// Kubernetes UID of this CR only. It is not the environment UID.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub id: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub last_connection_test: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub last_connection_test_at: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub last_drift_check_at: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub managed_postgresql_ref: Option<String>,

    pub name: String,

    /// The level the user PINNED, absent when they said nothing.
    ///
    /// Absent is not "viewer": the two are distinguishable on purpose (the
    /// platform default is resolved on every reconcile and never written into
    /// the spec), so the console can say "the platform's default" rather than
    /// claiming a choice the user never made. What that default currently
    /// resolves to is `resolved_permission_level` below.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub permission_level: Option<String>,

    /// Whether `permission_level` means anything for this connection's type
    /// (D2).
    ///
    /// `false` for a Trino connection, permanently: it carries the
    /// environment's own service account, whose grants are the customer's to
    /// assign, so the platform grants the connection no authority for a level
    /// to scale — the API refuses a level on this type with a `400` and the
    /// reconciler refuses the spec with `PermissionLevelNotApplicable`. When
    /// this is `false`, `resolved_permission_level` below describes nothing the
    /// platform granted and must not be rendered. Sourced from a total match on
    /// the type, so a fourth type has to answer the question.
    pub permission_level_applies: bool,

    pub phase: String,

    /// The level actually in force: the pin above, or the platform's default
    /// when there is none.
    ///
    /// Resolved through `PermissionLevel`'s own `Default`, which is the same
    /// `unwrap_or_default()` both sources apply at reconcile time — a second
    /// literal here would let the console display one level while the platform
    /// granted another.
    ///
    /// Only meaningful where the knob applies: read
    /// `permission_level_applies` above first. For a type the platform grants
    /// no authority to, this field describes nothing — it is kept non-optional
    /// because it predates that type and every existing client requires it.
    pub resolved_permission_level: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub source_applied: Option<bool>,

    /// `status.observedGeneration == metadata.generation`. Without it a spec
    /// the operator has not looked at yet and one it has looked at and cannot
    /// satisfy render identically, and the console cannot tell the user which
    /// of the two it is looking at.
    pub spec_observed: bool,

    /// Present only while this exact collision can be explicitly authorized.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub takeover_challenge: Option<uuid::Uuid>,

    /// Name of the Trino `DataDock` a `Trino` connection targets, and nothing
    /// else about it.
    ///
    /// The dock's address is what is missing here, deliberately: it is
    /// resolved at reconcile time from the dock's own resource, and the frozen
    /// contract §7 keeps `host`, `port` and `URI` out of this response. The
    /// name is the whole of what the declaration says, and it is the same
    /// value a `PATCH` sends back to retarget.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub trino_ref: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub updated_at: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AirflowConnectionResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        airflow_name: impl Into<String>,
        collision: bool,
        conditions: Vec<AirflowConnectionConditionResponse>,
        conn_id: impl Into<String>,
        connection_type: impl Into<String>,
        connectivity_testable: bool,
        name: impl Into<String>,
        permission_level_applies: bool,
        phase: impl Into<String>,
        resolved_permission_level: impl Into<String>,
        spec_observed: bool,
    ) -> Self {
        Self {
            airflow_name: airflow_name.into(),
            bucket_ref: None,
            catalog: None,
            collision,
            collision_existing_connection_type: None,
            conditions,
            conn_id: conn_id.into(),
            connection_type: connection_type.into(),
            connectivity_testable,
            created_at: None,
            id: None,
            last_connection_test: None,
            last_connection_test_at: None,
            last_drift_check_at: None,
            managed_postgresql_ref: None,
            name: name.into(),
            permission_level: None,
            permission_level_applies,
            phase: phase.into(),
            resolved_permission_level: resolved_permission_level.into(),
            source_applied: None,
            spec_observed,
            takeover_challenge: None,
            trino_ref: None,
            updated_at: None,
            extra: serde_json::Map::new(),
        }
    }
}
