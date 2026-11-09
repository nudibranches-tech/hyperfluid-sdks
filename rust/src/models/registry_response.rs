// this file is @generated

/// The `registries` row returned by both the internal (operator) and external
/// (UI) registry routes. Defined once here to avoid the `RegistryResponse` /
/// `RegistryCrdResponse` split that previously existed across the bridge and
/// external create handlers — both structs had identical fields and identical
/// `From<domain::Registry>` impls.
///
/// `is_ready` and `external_endpoint` are operator-synced status fields
/// (persisted via the internal `update_registry_status` endpoint). External
/// read handlers (list, get) serve these from the DB — never from the K8s API
/// server (CLAUDE.md operator architecture rule).
///
/// Referenced in both `InternalRegistriesApi` and `ExternalRegistriesApi`
/// OpenAPI component schemas; utoipa deduplicates by schema name so the single
/// `RegistryResponse` definition is emitted once in each generated spec.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RegistryResponse {
    pub created_at: chrono::DateTime<chrono::Utc>,

    /// The external registry host once the reconciler reconciles the
    /// Gateway/HTTPRoute — the per-org subdomain `<org>.rg.<base-domain>`
    /// (ADR-0014 §Scoping amendment). `None` until ready.
    pub external_endpoint: Option<String>,

    /// Harbor that owns this registry (one-per-harbor, ADR-0014 §Scoping).
    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    /// `true` once the Registry reconciler stamps `Ready=True`.
    pub is_ready: bool,

    pub name: String,

    pub organization_id: uuid::Uuid,

    pub registry_base_domain: String,

    pub slug: String,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RegistryResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        is_ready: bool,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        registry_base_domain: impl Into<String>,
        slug: impl Into<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            created_at,
            external_endpoint: None,
            harbor_id,
            id,
            is_ready,
            name: name.into(),
            organization_id,
            registry_base_domain: registry_base_domain.into(),
            slug: slug.into(),
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RegistryResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.optional("external_endpoint")?;
        let field_2 = fields.required("harbor_id")?;
        let field_3 = fields.required("id")?;
        let field_4 = fields.required("is_ready")?;
        let field_5 = fields.required("name")?;
        let field_6 = fields.required("organization_id")?;
        let field_7 = fields.required("registry_base_domain")?;
        let field_8 = fields.required("slug")?;
        let field_9 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            external_endpoint: field_1,
            harbor_id: field_2,
            id: field_3,
            is_ready: field_4,
            name: field_5,
            organization_id: field_6,
            registry_base_domain: field_7,
            slug: field_8,
            updated_at: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RegistryResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "external_endpoint", &self.external_endpoint)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        out.put("is_ready", &self.is_ready)?;
        out.put("name", &self.name)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("registry_base_domain", &self.registry_base_domain)?;
        out.put("slug", &self.slug)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RegistryResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RegistryResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
