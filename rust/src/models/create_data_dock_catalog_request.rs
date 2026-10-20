// this file is @generated
use serde::{Deserialize, Serialize};

use super::data_dock_catalog_kind::DataDockCatalogKind;

/// Request body for `POST /api/v1/data-docks/{data_dock_id}/catalogs`.
///
/// Declaratively applies a `TrinoCatalog` CRD in the dock namespace. Returns
/// immediately with 201; the operator reconciles asynchronously.
/// `wait_for_trino_catalog_ready` is **never** called.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateDataDockCatalogRequest {
    /// `HFBucket` name that backs the Iceberg warehouse. Required when
    /// `kind = Iceberg`; ignored for all other kinds.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub bucket_name: Option<String>,

    /// Organization secret holding the JSON credential bundle for a catalog
    /// pointing at an **external** system. Required for every connector kind
    /// the registry has a descriptor for, unless the kind is `Postgresql` and
    /// `managed_postgresql_user_id` is given instead.
    ///
    /// One field for all 29 external connectors of epic #3559, rather than one
    /// optional field per connector: the bundle's *shape* is per-connector and
    /// lives in the registry
    /// (`GET /api/v1/organizations/{id}/trino/connectors`), not in this DTO.
    ///
    /// The console reads the secret once, here, only to validate it against
    /// that descriptor — so an unusable bundle is a 400 naming the field
    /// rather than a `Terminal` condition the user discovers minutes later.
    /// The value is never stored on the CR; the operator re-resolves it,
    /// org-scoped, at every reconcile.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub connection_secret_name: Option<String>,

    pub kind: DataDockCatalogKind,

    /// Managed PostgreSQL user whose credentials back the catalog. Valid
    /// **only** when `kind = Postgresql`, where it is one of the two accepted
    /// credential sources (the other being `connection_secret_name`); passing
    /// it for any other kind is a 400 rather than being ignored, so a
    /// mistargeted request fails loudly instead of silently producing an
    /// unconfigured catalog.
    ///
    /// Must be a read-only (`viewer`) user of a DBaaS cluster in the same
    /// organization, already synced on the cluster
    /// (`observed_permission_level = viewer`) — the console derives the
    /// connection secret from the user's CRD status, so arbitrary secrets
    /// can't be linked. Mirrors
    /// `CreatePostgresqlDataContainerRequestBody::managed_postgresql_user_id`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub managed_postgresql_user_id: Option<uuid::Uuid>,

    /// Catalog name — becomes both `metadata.name` and `spec.name` on the
    /// `TrinoCatalog` CR. Must be a K8s RFC1123 DNS label: lowercase
    /// alphanumeric + hyphens, no leading/trailing hyphens, ≤ 63 characters.
    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateDataDockCatalogRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(kind: DataDockCatalogKind, name: impl Into<String>) -> Self {
        Self {
            bucket_name: None,
            connection_secret_name: None,
            kind,
            managed_postgresql_user_id: None,
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `bucket_name`.
    #[must_use]
    pub fn bucket_name(mut self, bucket_name: impl Into<String>) -> Self {
        self.bucket_name = Some(bucket_name.into());
        self
    }

    /// Sets `connection_secret_name`.
    #[must_use]
    pub fn connection_secret_name(mut self, connection_secret_name: impl Into<String>) -> Self {
        self.connection_secret_name = Some(connection_secret_name.into());
        self
    }

    /// Sets `managed_postgresql_user_id`.
    #[must_use]
    pub fn managed_postgresql_user_id(
        mut self,
        managed_postgresql_user_id: impl Into<uuid::Uuid>,
    ) -> Self {
        self.managed_postgresql_user_id = Some(managed_postgresql_user_id.into());
        self
    }
}
