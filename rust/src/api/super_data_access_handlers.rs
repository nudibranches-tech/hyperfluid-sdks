// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`SuperDataAccessHandlers::retrieve_org_data_dock_data_access_effective`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct SuperDataAccessHandlersRetrieveOrgDataDockDataAccessEffectiveOptions {
    /// Trino catalog name.
    pub catalog: String,
    /// Schema name inside the catalog.
    pub schema: String,
    /// Table name inside the schema.
    pub table: String,
}

impl SuperDataAccessHandlersRetrieveOrgDataDockDataAccessEffectiveOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(
        catalog: impl Into<String>,
        schema: impl Into<String>,
        table: impl Into<String>,
    ) -> Self {
        Self {
            catalog: catalog.into(),
            schema: schema.into(),
            table: table.into(),
        }
    }
}

/// The super data access handlers API, from the client's
/// [`super_data_access_handlers`](crate::api::Hyperfluid::super_data_access_handlers).
#[derive(Clone)]
pub struct SuperDataAccessHandlers {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for SuperDataAccessHandlers {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("SuperDataAccessHandlers")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl SuperDataAccessHandlers {
    pub(super) fn new(cfg: std::sync::Arc<Configuration>) -> Self {
        Self {
            cfg,
            options: crate::api::RequestOptions::default(),
        }
    }

    /// Applies `options` (headers, timeout, retries, idempotency key) to the calls made
    /// through the returned value.
    #[must_use]
    pub fn with_options(mut self, options: crate::api::RequestOptions) -> Self {
        self.options = options;
        self
    }

    /// What the caller may do on a table, and why not where they may not.
    ///
    /// `GET /api/v1/orgs/{organization_id}/data-docks/{data_dock_id}/data-access/effective`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500, 503).
    pub fn retrieve_org_data_dock_data_access_effective(
        &self,
        organization_id: uuid::Uuid,
        data_dock_id: uuid::Uuid,
        options: SuperDataAccessHandlersRetrieveOrgDataDockDataAccessEffectiveOptions,
    ) -> crate::api::Call<crate::models::EffectiveDataAccessResponse> {
        let SuperDataAccessHandlersRetrieveOrgDataDockDataAccessEffectiveOptions {
            catalog,
            schema,
            table,
        } = options;

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/data-docks/{data_dock_id}/data-access/effective",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("data_dock_id", &data_dock_id, "simple", false)
        .with_query_param("catalog", &catalog)
        .with_query_param("schema", &schema)
        .with_query_param("table", &table)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
