// this file is @generated

/// An organization is a collection of [Users](super::user::User) and [DataDocks](super::datadock::DataDock)
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct Org {
    pub created_at: chrono::DateTime<chrono::Utc>,

    /// External HTTPS S3 endpoint for this org's shared object storage — s0's
    /// own external endpoint (`https://<slug>.s3-gateway.<domain>`), set by
    /// the operator's OrgStorage reconciler once it is published. `None`
    /// until provisioned. Never RGW's (ADR-0048 Amendment 1 / decommission
    /// PR 7, decision 7, 2026-09-30: RGW has no external endpoint at all any
    /// more).
    pub external_s3_endpoint: Option<String>,

    pub id: uuid::Uuid,

    /// Per-organization logs retention, in days (ADR-0020). A query-time
    /// visibility clamp: the console never surfaces logs older than this to the
    /// org's members. `None` = no org-specific clamp (the org sees the full
    /// global window). When set, the valid range is `1..=30` (the global
    /// vlsingle disk retention, which stays global regardless of this setting).
    pub logs_retention_days: Option<i32>,

    pub name: String,

    pub slug: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Org {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        name: impl Into<String>,
        slug: impl Into<String>,
    ) -> Self {
        Self {
            created_at,
            external_s3_endpoint: None,
            id,
            logs_retention_days: None,
            name: name.into(),
            slug: slug.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Org {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.optional("external_s3_endpoint")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.optional("logs_retention_days")?;
        let field_4 = fields.required("name")?;
        let field_5 = fields.required("slug")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            external_s3_endpoint: field_1,
            id: field_2,
            logs_retention_days: field_3,
            name: field_4,
            slug: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Org {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "external_s3_endpoint", &self.external_s3_endpoint)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "logs_retention_days", &self.logs_retention_days)?;
        out.put("name", &self.name)?;
        out.put("slug", &self.slug)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Org {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Org {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
