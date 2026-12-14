// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The airflow connections API, from the client's
/// [`airflow_connections`](crate::api::Hyperfluid::airflow_connections).
#[derive(Clone)]
pub struct AirflowConnections {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for AirflowConnections {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("AirflowConnections")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl AirflowConnections {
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

    /// The connections API, with the options of this one.
    #[must_use]
    pub fn connections(&self) -> super::AirflowConnectionsConnections {
        super::AirflowConnectionsConnections::new(self.cfg.clone())
            .with_options(self.options.clone())
    }

    /// `GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/foreign-connections`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list_organization_airflow_foreign_connections(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ForeignAirflowConnectionsResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/airflows/{instance_id}/foreign-connections",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("instance_id", instance_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
