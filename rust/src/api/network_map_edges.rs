// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The network map edges API, from
/// [`NetworkMap::edges`](crate::api::NetworkMap::edges).
#[derive(Clone)]
pub struct NetworkMapEdges {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for NetworkMapEdges {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("NetworkMapEdges")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl NetworkMapEdges {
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

    /// Cut an edge: revoke the access it represents.
    ///
    /// Writes the cut on the Hyperfluid object that declares the access (a
    /// `ContainerApp`'s public ingress or internet egress, a `ServiceLink`); the
    /// operator reconciles it. Needs the write permission on that resource.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/network-map/edges/{edge_id}/cut`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 503).
    pub fn cut(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        edge_id: uuid::Uuid,
        edge_action_body: crate::models::EdgeActionBody,
    ) -> crate::api::Call<crate::models::EdgeActionResponse> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/network-map/edges/{edge_id}/cut")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("edge_id", edge_id, "simple", false)
            .with_body_param(edge_action_body)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Restore a cut edge: bring the access back.
    ///
    /// A cut a platform administrator made cannot be restored by the organization.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/network-map/edges/{edge_id}/restore`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 503).
    pub fn restore(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        edge_id: uuid::Uuid,
        edge_action_body: crate::models::EdgeActionBody,
    ) -> crate::api::Call<crate::models::EdgeActionResponse> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/network-map/edges/{edge_id}/restore")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("edge_id", edge_id, "simple", false)
            .with_body_param(edge_action_body)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
