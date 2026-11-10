// this file is @generated
use super::permission_level::PermissionLevel;

#[derive(Clone, Debug, Default, PartialEq)]
pub struct PatchAirflowConnectionRequest {
    pub bucket_ref: Option<Option<String>>,

    /// Travels with `trino_ref`, never alone: a target edit replaces the whole
    /// payload (see the `PATCH` handler), so changing the catalog of a Trino
    /// connection names its dock again in the same request. The console form
    /// reads both back from the projection, so it always has them to send.
    ///
    /// Same charset as the create body's, and checked for the same reason.
    pub catalog: Option<Option<String>>,

    pub managed_postgresql_ref: Option<Option<String>>,

    pub permission_level: Option<Option<PermissionLevel>>,

    /// A collision challenge copied from the current safe projection. The
    /// controller consumes it once after its own final observation.
    pub takeover_challenge: Option<Option<uuid::Uuid>>,

    pub trino_ref: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PatchAirflowConnectionRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            bucket_ref: None,
            catalog: None,
            managed_postgresql_ref: None,
            permission_level: None,
            takeover_challenge: None,
            trino_ref: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `bucket_ref`.
    #[must_use]
    pub fn bucket_ref(mut self, bucket_ref: impl Into<String>) -> Self {
        self.bucket_ref = Some(Some(bucket_ref.into()));
        self
    }

    /// Sends `bucket_ref` as `null`, clearing it.
    #[must_use]
    pub fn clear_bucket_ref(mut self) -> Self {
        self.bucket_ref = Some(None);
        self
    }

    /// Sets `catalog`.
    #[must_use]
    pub fn catalog(mut self, catalog: impl Into<String>) -> Self {
        self.catalog = Some(Some(catalog.into()));
        self
    }

    /// Sends `catalog` as `null`, clearing it.
    #[must_use]
    pub fn clear_catalog(mut self) -> Self {
        self.catalog = Some(None);
        self
    }

    /// Sets `managed_postgresql_ref`.
    #[must_use]
    pub fn managed_postgresql_ref(mut self, managed_postgresql_ref: impl Into<String>) -> Self {
        self.managed_postgresql_ref = Some(Some(managed_postgresql_ref.into()));
        self
    }

    /// Sends `managed_postgresql_ref` as `null`, clearing it.
    #[must_use]
    pub fn clear_managed_postgresql_ref(mut self) -> Self {
        self.managed_postgresql_ref = Some(None);
        self
    }

    /// Sets `permission_level`.
    #[must_use]
    pub fn permission_level(mut self, permission_level: impl Into<PermissionLevel>) -> Self {
        self.permission_level = Some(Some(permission_level.into()));
        self
    }

    /// Sends `permission_level` as `null`, clearing it.
    #[must_use]
    pub fn clear_permission_level(mut self) -> Self {
        self.permission_level = Some(None);
        self
    }

    /// Sets `takeover_challenge`.
    #[must_use]
    pub fn takeover_challenge(mut self, takeover_challenge: impl Into<uuid::Uuid>) -> Self {
        self.takeover_challenge = Some(Some(takeover_challenge.into()));
        self
    }

    /// Sends `takeover_challenge` as `null`, clearing it.
    #[must_use]
    pub fn clear_takeover_challenge(mut self) -> Self {
        self.takeover_challenge = Some(None);
        self
    }

    /// Sets `trino_ref`.
    #[must_use]
    pub fn trino_ref(mut self, trino_ref: impl Into<String>) -> Self {
        self.trino_ref = Some(Some(trino_ref.into()));
        self
    }

    /// Sends `trino_ref` as `null`, clearing it.
    #[must_use]
    pub fn clear_trino_ref(mut self) -> Self {
        self.trino_ref = Some(None);
        self
    }
}

impl crate::models::codec::Decode for PatchAirflowConnectionRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("bucket_ref")?;
        let field_1 = fields.nullable("catalog")?;
        let field_2 = fields.nullable("managed_postgresql_ref")?;
        let field_3 = fields.nullable("permission_level")?;
        let field_4 = fields.nullable("takeover_challenge")?;
        let field_5 = fields.nullable("trino_ref")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket_ref: field_0,
            catalog: field_1,
            managed_postgresql_ref: field_2,
            permission_level: field_3,
            takeover_challenge: field_4,
            trino_ref: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PatchAirflowConnectionRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "bucket_ref", &self.bucket_ref)?;
        crate::models::codec::put_some(out, "catalog", &self.catalog)?;
        crate::models::codec::put_some(
            out,
            "managed_postgresql_ref",
            &self.managed_postgresql_ref,
        )?;
        crate::models::codec::put_some(out, "permission_level", &self.permission_level)?;
        crate::models::codec::put_some(out, "takeover_challenge", &self.takeover_challenge)?;
        crate::models::codec::put_some(out, "trino_ref", &self.trino_ref)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PatchAirflowConnectionRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PatchAirflowConnectionRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
