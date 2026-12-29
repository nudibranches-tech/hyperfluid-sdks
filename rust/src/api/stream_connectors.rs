// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`StreamConnectors::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct StreamConnectorsListOptions {
    /// The `page` query parameter.
    pub page: Option<i64>,
    /// The `limit` query parameter.
    pub limit: Option<i64>,
    /// Only the connectors of this Kafka cluster.
    pub kafka_service_id: Option<uuid::Uuid>,
}

impl StreamConnectorsListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            page: None,
            limit: None,
            kafka_service_id: None,
        }
    }

    /// Sets the `page` query parameter.
    #[must_use]
    pub fn page(mut self, page: impl Into<i64>) -> Self {
        self.page = Some(page.into());
        self
    }

    /// Sets the `page` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_page(mut self, page: Option<i64>) -> Self {
        self.page = page;
        self
    }

    /// Sets the `limit` query parameter.
    #[must_use]
    pub fn limit(mut self, limit: impl Into<i64>) -> Self {
        self.limit = Some(limit.into());
        self
    }

    /// Sets the `limit` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_limit(mut self, limit: Option<i64>) -> Self {
        self.limit = limit;
        self
    }

    /// Sets the `kafka_service_id` query parameter.
    #[must_use]
    pub fn kafka_service_id(mut self, kafka_service_id: impl Into<uuid::Uuid>) -> Self {
        self.kafka_service_id = Some(kafka_service_id.into());
        self
    }

    /// Sets the `kafka_service_id` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_kafka_service_id(mut self, kafka_service_id: Option<uuid::Uuid>) -> Self {
        self.kafka_service_id = kafka_service_id;
        self
    }
}

/// The stream connectors API, from the client's
/// [`stream_connectors`](crate::api::Hyperfluid::stream_connectors).
#[derive(Clone)]
pub struct StreamConnectors {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for StreamConnectors {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("StreamConnectors")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl StreamConnectors {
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

    fn list_request(
        &self,
        org_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<StreamConnectorsListOptions>>,
    ) -> crate::api::Call<crate::models::StreamConnectorsPage> {
        let StreamConnectorsListOptions {
            page,
            limit,
            kafka_service_id,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors",
        )
        .with_styled_path_param("org_id", org_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_optional_query_param("page", page)
        .with_optional_query_param("limit", limit)
        .with_optional_query_param("kafka_service_id", kafka_service_id)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors`, a page at a time: awaiting the call gives the first
    /// [`Page`](crate::api::Page), [`items`](crate::api::PageCall::items) every
    /// [`StreamConnectorResponse`](crate::models::StreamConnectorResponse) across pages
    /// and [`pages`](crate::api::PageCall::pages) every page.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list(
        &self,
        org_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<StreamConnectorsListOptions>>,
    ) -> crate::api::PageCall<
        crate::models::StreamConnectorsPage,
        crate::models::StreamConnectorResponse,
    > {
        static WALK: crate::api::pagination::Walk<StreamConnectorsListOptions> =
            crate::api::pagination::Walk::Page {
                first: 0,
                get: |options| options.page,
                set: |options, position| options.page = Some(position),
            };
        let this = self.clone();
        let call = move |options: StreamConnectorsListOptions| {
            this.list_request(org_id.clone(), harbor_id.clone(), options)
        };
        crate::api::PageCall::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::STREAM_CONNECTORS_LIST,
            call,
        )
    }

    /// `POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422).
    pub fn create(
        &self,
        org_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        create_stream_connector_request: crate::models::CreateStreamConnectorRequest,
    ) -> crate::api::Call<crate::models::StreamConnectorResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors",
        )
        .with_styled_path_param("org_id", org_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(create_stream_connector_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{org_id}/stream-connectors/catalog`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_catalog(
        &self,
        org_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::StreamConnectorKindResponse>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{org_id}/stream-connectors/catalog",
        )
        .with_styled_path_param("org_id", org_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/stream-connectors/{connector_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve(
        &self,
        connector_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::StreamConnectorResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/stream-connectors/{connector_id}",
        )
        .with_styled_path_param("connector_id", connector_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/stream-connectors/{connector_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete(&self, connector_id: uuid::Uuid) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/stream-connectors/{connector_id}",
        )
        .with_styled_path_param("connector_id", connector_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PATCH /api/v1/stream-connectors/{connector_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422).
    pub fn update(
        &self,
        connector_id: uuid::Uuid,
        update_stream_connector_request: crate::models::UpdateStreamConnectorRequest,
    ) -> crate::api::Call<crate::models::StreamConnectorResponse> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/stream-connectors/{connector_id}",
        )
        .with_styled_path_param("connector_id", connector_id, "simple", false)
        .with_body_param(update_stream_connector_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/stream-connectors/{connector_id}/actions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422).
    pub fn create_action(
        &self,
        connector_id: uuid::Uuid,
        stream_connector_action_request: crate::models::StreamConnectorActionRequest,
    ) -> crate::api::Call<crate::models::StreamConnectorResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/stream-connectors/{connector_id}/actions",
        )
        .with_styled_path_param("connector_id", connector_id, "simple", false)
        .with_body_param(stream_connector_action_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
