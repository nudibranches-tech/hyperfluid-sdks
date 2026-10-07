// this file is @generated
use serde::{Deserialize, Serialize};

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
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct RegistryResponse {
    pub created_at: chrono::DateTime<chrono::Utc>,

    /// The external registry host once the reconciler reconciles the
    /// Gateway/HTTPRoute — the per-org subdomain `<org>.rg.<base-domain>`
    /// (ADR-0014 §Scoping amendment). `None` until ready.
    #[serde(skip_serializing_if = "Option::is_none")]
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
    #[serde(flatten)]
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
