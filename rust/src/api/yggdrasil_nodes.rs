// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The yggdrasil nodes API, from
/// [`Yggdrasil::nodes`](crate::api::Yggdrasil::nodes).
#[derive(Clone)]
pub struct YggdrasilNodes {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for YggdrasilNodes {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("YggdrasilNodes")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl YggdrasilNodes {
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

    /// Create a group or a product owned by one of the caller's teams, or by a team created with
    /// it (`new_owner_team`, the caller its first member), at the root or in a group that the
    /// caller's team owns. A product gets its repository, with
    /// the Spec it starts from (empty, the built-in example, or the Assistant's answer
    /// to a sentence) as the first commit. A part is declared in the repository and
    /// cannot be created here. A product records its template (the one a drafted Spec is put on).
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/nodes`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 409, 422, 502).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        create_node_request: crate::models::CreateNodeRequest,
    ) -> crate::api::Call<crate::models::Node> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/nodes",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(create_node_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Create a group or a product as `POST .../nodes` does, step by step: `steps`, then a `step` as
    /// each begins (checking, the team, the repository, its starting files, version 1), `created` with
    /// the node, and, with `build`, the steps of starting the Builder on version 1 and `started`;
    /// `done` at the end, or `failed` with the refusal of the step under way. A product whose Builder
    /// could not start is kept: `created` came first, and the build is asked again on its own.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/nodes/stream`, as an event stream of [`ProgressEvent`](crate::models::ProgressEvent).
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn stream(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        create_stream_request: crate::models::CreateStreamRequest,
    ) -> crate::api::Call<crate::api::EventStream<crate::models::ProgressEvent>> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/nodes/stream",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(create_stream_request)
        .with_options(&self.options)
        .typed_events(&self.cfg, false)
    }

    /// A node with its owner, where it sits and what is in it.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/nodes/{node_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        node_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::YggNodeView> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/nodes/{node_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_styled_path_param("node_id", node_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Delete a group with nothing in it, or a product with no app and no open Change.
    /// A product's repository is archived, never deleted.
    ///
    /// `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/nodes/{node_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422, 502).
    pub fn delete(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        node_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/nodes/{node_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_styled_path_param("node_id", node_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Rename a node, move it, or change its owner or steward team (the current team
    /// must consent and be a member, a holder of `GroupUpdate` repairs a lost one).
    ///
    /// `PATCH /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/nodes/{node_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        node_id: uuid::Uuid,
        update_node_request: crate::models::UpdateNodeRequest,
    ) -> crate::api::Call<crate::models::YggNodeView> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/nodes/{node_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_styled_path_param("node_id", node_id, "simple", false)
        .with_body_param(update_node_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
