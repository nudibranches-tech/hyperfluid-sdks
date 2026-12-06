// this file is @generated

/// A persisted authorization grant. Exactly one of `role_id` / `permission_id`
/// is set (role-bundle grant vs fine-grained grant). The resource *type* is not
/// stored: it is derived from each permission's family at projection time, so a
/// grant can't drift from the permission it gates.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct Grant {
    /// Optional principal-attribute condition (JSONB), echoed verbatim.
    pub condition: Option<serde_json::Value>,

    /// When the row was written.
    pub created_at: chrono::DateTime<chrono::Utc>,

    /// Who wrote it: `user:<id>`, `service_account:<id>`, `request:<id>` or
    /// `system`. `None` for a row that predates the column.
    pub created_by: Option<String>,

    /// `"allow"` | `"deny"`.
    pub effect: String,

    /// When set, the grant is temporary: every reader ignores it from this
    /// instant on and a job deletes it afterwards. Only a plain, unconditional
    /// allow can expire (`grants_expiring_is_plain_allow`).
    pub expires_at: Option<chrono::DateTime<chrono::Utc>>,

    pub id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    pub permission_id: Option<uuid::Uuid>,

    pub principal_id: uuid::Uuid,

    /// `"user"` | `"service_account"`.
    pub principal_type: String,

    /// Two-tier key. `Some` = ATTACHED tier: bound to one concrete resource by
    /// its immutable DB id, so it survives a slug rename and is cascade-GC'd by
    /// exact uuid match on that resource's delete (and `scope_path` is that
    /// resource's exact path, never a wildcard). `None` = PATTERN tier: keyed
    /// only by `scope_path`. Never enters the OPA projection — GC/identity only.
    pub resource_uuid: Option<uuid::Uuid>,

    pub role_id: Option<uuid::Uuid>,

    /// A path in the org's resource tree the grant is scoped to: exact, an
    /// ancestor folder (matches descendants), or a `*`-suffixed wildcard. `None`
    /// = org-wide. The enforcement key the OPA projection composes into an HRN.
    pub scope_path: Option<String>,

    /// The access request (ADR-0077) that produced this grant, if any.
    pub source_request_id: Option<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Grant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        effect: impl Into<String>,
        id: uuid::Uuid,
        organization_id: uuid::Uuid,
        principal_id: uuid::Uuid,
        principal_type: impl Into<String>,
    ) -> Self {
        Self {
            condition: None,
            created_at,
            created_by: None,
            effect: effect.into(),
            expires_at: None,
            id,
            organization_id,
            permission_id: None,
            principal_id,
            principal_type: principal_type.into(),
            resource_uuid: None,
            role_id: None,
            scope_path: None,
            source_request_id: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Grant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("condition")?;
        let field_1 = fields.required("created_at")?;
        let field_2 = fields.optional("created_by")?;
        let field_3 = fields.required("effect")?;
        let field_4 = fields.optional("expires_at")?;
        let field_5 = fields.required("id")?;
        let field_6 = fields.required("organization_id")?;
        let field_7 = fields.optional("permission_id")?;
        let field_8 = fields.required("principal_id")?;
        let field_9 = fields.required("principal_type")?;
        let field_10 = fields.optional("resource_uuid")?;
        let field_11 = fields.optional("role_id")?;
        let field_12 = fields.optional("scope_path")?;
        let field_13 = fields.optional("source_request_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            condition: field_0,
            created_at: field_1,
            created_by: field_2,
            effect: field_3,
            expires_at: field_4,
            id: field_5,
            organization_id: field_6,
            permission_id: field_7,
            principal_id: field_8,
            principal_type: field_9,
            resource_uuid: field_10,
            role_id: field_11,
            scope_path: field_12,
            source_request_id: field_13,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Grant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "condition", &self.condition)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "created_by", &self.created_by)?;
        out.put("effect", &self.effect)?;
        crate::models::codec::put_some(out, "expires_at", &self.expires_at)?;
        out.put("id", &self.id)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "permission_id", &self.permission_id)?;
        out.put("principal_id", &self.principal_id)?;
        out.put("principal_type", &self.principal_type)?;
        crate::models::codec::put_some(out, "resource_uuid", &self.resource_uuid)?;
        crate::models::codec::put_some(out, "role_id", &self.role_id)?;
        crate::models::codec::put_some(out, "scope_path", &self.scope_path)?;
        crate::models::codec::put_some(out, "source_request_id", &self.source_request_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Grant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Grant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
