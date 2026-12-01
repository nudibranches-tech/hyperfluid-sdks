// this file is @generated

/// One access binding at a resource scope, for the resource-anchored "Access"
/// view (who can do what *here*). A flattened `grants` row joined with the
/// principal's display name and the role/permission name, so the UI can list
/// bindings on a resource without N per-principal lookups. Each binding is a
/// `grants` row, so `grant_id` is what the delete-grant endpoint revokes.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AccessBinding {
    /// `"allow"` | `"deny"`.
    pub effect: String,

    /// When set, the binding is temporary and ends at this instant.
    pub expires_at: Option<chrono::DateTime<chrono::Utc>>,

    /// The `grants` row id — pass to the delete-grant endpoint to revoke.
    pub grant_id: uuid::Uuid,

    /// `true` when the binding is not attached to exactly this resource but
    /// reaches it through inheritance — an org-wide grant, an ancestor folder,
    /// or a covering wildcard. Inherited bindings are read-only on this resource
    /// (managed on the ancestor they are attached to). Only populated by the
    /// inheritance-aware listing; defaults to `false` for the exact-scope list.
    pub inherited: Option<bool>,

    /// Set when the binding confers a single permission; `permission_key` is its
    /// `resource:action` label.
    pub permission_id: Option<uuid::Uuid>,

    pub permission_key: Option<String>,

    pub principal_id: uuid::Uuid,

    /// Human-readable principal: a user's email or a service account's name
    /// (falls back to the id for an orphaned row).
    pub principal_name: String,

    /// `"user"` | `"service_account"`.
    pub principal_type: String,

    /// Attached-tier anchor: the concrete resource id when bound from the
    /// resource itself (survives a slug rename). `None` = pattern-tier.
    pub resource_uuid: Option<uuid::Uuid>,

    /// Set when the binding confers a whole role bundle; `role_name` is its label.
    pub role_id: Option<uuid::Uuid>,

    pub role_name: Option<String>,

    /// The resource path the binding is scoped to (matches the query `scope_path`).
    pub scope_path: Option<String>,

    /// The access request (ADR-0077) that produced the binding, if any.
    pub source_request_id: Option<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccessBinding {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        effect: impl Into<String>,
        grant_id: uuid::Uuid,
        principal_id: uuid::Uuid,
        principal_name: impl Into<String>,
        principal_type: impl Into<String>,
    ) -> Self {
        Self {
            effect: effect.into(),
            expires_at: None,
            grant_id,
            inherited: None,
            permission_id: None,
            permission_key: None,
            principal_id,
            principal_name: principal_name.into(),
            principal_type: principal_type.into(),
            resource_uuid: None,
            role_id: None,
            role_name: None,
            scope_path: None,
            source_request_id: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AccessBinding {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("effect")?;
        let field_1 = fields.optional("expires_at")?;
        let field_2 = fields.required("grant_id")?;
        let field_3 = fields.optional("inherited")?;
        let field_4 = fields.optional("permission_id")?;
        let field_5 = fields.optional("permission_key")?;
        let field_6 = fields.required("principal_id")?;
        let field_7 = fields.required("principal_name")?;
        let field_8 = fields.required("principal_type")?;
        let field_9 = fields.optional("resource_uuid")?;
        let field_10 = fields.optional("role_id")?;
        let field_11 = fields.optional("role_name")?;
        let field_12 = fields.optional("scope_path")?;
        let field_13 = fields.optional("source_request_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            effect: field_0,
            expires_at: field_1,
            grant_id: field_2,
            inherited: field_3,
            permission_id: field_4,
            permission_key: field_5,
            principal_id: field_6,
            principal_name: field_7,
            principal_type: field_8,
            resource_uuid: field_9,
            role_id: field_10,
            role_name: field_11,
            scope_path: field_12,
            source_request_id: field_13,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AccessBinding {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("effect", &self.effect)?;
        crate::models::codec::put_some(out, "expires_at", &self.expires_at)?;
        out.put("grant_id", &self.grant_id)?;
        crate::models::codec::put_some(out, "inherited", &self.inherited)?;
        crate::models::codec::put_some(out, "permission_id", &self.permission_id)?;
        crate::models::codec::put_some(out, "permission_key", &self.permission_key)?;
        out.put("principal_id", &self.principal_id)?;
        out.put("principal_name", &self.principal_name)?;
        out.put("principal_type", &self.principal_type)?;
        crate::models::codec::put_some(out, "resource_uuid", &self.resource_uuid)?;
        crate::models::codec::put_some(out, "role_id", &self.role_id)?;
        crate::models::codec::put_some(out, "role_name", &self.role_name)?;
        crate::models::codec::put_some(out, "scope_path", &self.scope_path)?;
        crate::models::codec::put_some(out, "source_request_id", &self.source_request_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AccessBinding {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AccessBinding {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
