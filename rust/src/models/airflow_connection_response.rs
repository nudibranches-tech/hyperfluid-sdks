// this file is @generated
use super::airflow_connection_condition_response::AirflowConnectionConditionResponse;

#[derive(Clone, Debug, PartialEq)]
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
    pub catalog: Option<String>,

    pub collision: bool,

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

    pub created_at: Option<String>,

    /// Kubernetes UID of this CR only. It is not the environment UID.
    pub id: Option<String>,

    pub last_connection_test: Option<String>,

    pub last_connection_test_at: Option<String>,

    pub last_drift_check_at: Option<String>,

    pub managed_postgresql_ref: Option<String>,

    pub name: String,

    /// The level the user PINNED, absent when they said nothing.
    ///
    /// Absent is not "viewer": the two are distinguishable on purpose (the
    /// platform default is resolved on every reconcile and never written into
    /// the spec), so the console can say "the platform's default" rather than
    /// claiming a choice the user never made. What that default currently
    /// resolves to is `resolved_permission_level` below.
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

    pub source_applied: Option<bool>,

    /// `status.observedGeneration == metadata.generation`. Without it a spec
    /// the operator has not looked at yet and one it has looked at and cannot
    /// satisfy render identically, and the console cannot tell the user which
    /// of the two it is looking at.
    pub spec_observed: bool,

    /// Present only while this exact collision can be explicitly authorized.
    pub takeover_challenge: Option<uuid::Uuid>,

    /// Name of the Trino `DataDock` a `Trino` connection targets, and nothing
    /// else about it.
    ///
    /// The dock's address is what is missing here, deliberately: it is
    /// resolved at reconcile time from the dock's own resource, and the frozen
    /// contract §7 keeps `host`, `port` and `URI` out of this response. The
    /// name is the whole of what the declaration says, and it is the same
    /// value a `PATCH` sends back to retarget.
    pub trino_ref: Option<String>,

    pub updated_at: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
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

impl crate::models::codec::Decode for AirflowConnectionResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("airflow_name")?;
        let field_1 = fields.optional("bucket_ref")?;
        let field_2 = fields.optional("catalog")?;
        let field_3 = fields.required("collision")?;
        let field_4 = fields.optional("collision_existing_connection_type")?;
        let field_5 = fields.required("conditions")?;
        let field_6 = fields.required("conn_id")?;
        let field_7 = fields.required("connection_type")?;
        let field_8 = fields.required("connectivity_testable")?;
        let field_9 = fields.optional("created_at")?;
        let field_10 = fields.optional("id")?;
        let field_11 = fields.optional("last_connection_test")?;
        let field_12 = fields.optional("last_connection_test_at")?;
        let field_13 = fields.optional("last_drift_check_at")?;
        let field_14 = fields.optional("managed_postgresql_ref")?;
        let field_15 = fields.required("name")?;
        let field_16 = fields.optional("permission_level")?;
        let field_17 = fields.required("permission_level_applies")?;
        let field_18 = fields.required("phase")?;
        let field_19 = fields.required("resolved_permission_level")?;
        let field_20 = fields.optional("source_applied")?;
        let field_21 = fields.required("spec_observed")?;
        let field_22 = fields.optional("takeover_challenge")?;
        let field_23 = fields.optional("trino_ref")?;
        let field_24 = fields.optional("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            airflow_name: field_0,
            bucket_ref: field_1,
            catalog: field_2,
            collision: field_3,
            collision_existing_connection_type: field_4,
            conditions: field_5,
            conn_id: field_6,
            connection_type: field_7,
            connectivity_testable: field_8,
            created_at: field_9,
            id: field_10,
            last_connection_test: field_11,
            last_connection_test_at: field_12,
            last_drift_check_at: field_13,
            managed_postgresql_ref: field_14,
            name: field_15,
            permission_level: field_16,
            permission_level_applies: field_17,
            phase: field_18,
            resolved_permission_level: field_19,
            source_applied: field_20,
            spec_observed: field_21,
            takeover_challenge: field_22,
            trino_ref: field_23,
            updated_at: field_24,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AirflowConnectionResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("airflow_name", &self.airflow_name)?;
        crate::models::codec::put_some(out, "bucket_ref", &self.bucket_ref)?;
        crate::models::codec::put_some(out, "catalog", &self.catalog)?;
        out.put("collision", &self.collision)?;
        crate::models::codec::put_some(
            out,
            "collision_existing_connection_type",
            &self.collision_existing_connection_type,
        )?;
        out.put("conditions", &self.conditions)?;
        out.put("conn_id", &self.conn_id)?;
        out.put("connection_type", &self.connection_type)?;
        out.put("connectivity_testable", &self.connectivity_testable)?;
        crate::models::codec::put_some(out, "created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "id", &self.id)?;
        crate::models::codec::put_some(out, "last_connection_test", &self.last_connection_test)?;
        crate::models::codec::put_some(
            out,
            "last_connection_test_at",
            &self.last_connection_test_at,
        )?;
        crate::models::codec::put_some(out, "last_drift_check_at", &self.last_drift_check_at)?;
        crate::models::codec::put_some(
            out,
            "managed_postgresql_ref",
            &self.managed_postgresql_ref,
        )?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "permission_level", &self.permission_level)?;
        out.put("permission_level_applies", &self.permission_level_applies)?;
        out.put("phase", &self.phase)?;
        out.put("resolved_permission_level", &self.resolved_permission_level)?;
        crate::models::codec::put_some(out, "source_applied", &self.source_applied)?;
        out.put("spec_observed", &self.spec_observed)?;
        crate::models::codec::put_some(out, "takeover_challenge", &self.takeover_challenge)?;
        crate::models::codec::put_some(out, "trino_ref", &self.trino_ref)?;
        crate::models::codec::put_some(out, "updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AirflowConnectionResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AirflowConnectionResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
