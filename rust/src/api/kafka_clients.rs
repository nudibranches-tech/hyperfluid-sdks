// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`KafkaClients::list_kafka_service_clients`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct KafkaClientsListKafkaServiceClientsOptions {
    /// Zero-based page (default 0).
    pub page: Option<i64>,
    /// Page size, 1 to 200 (default 50).
    pub limit: Option<i64>,
    /// Case-insensitive match on the client name.
    pub search: Option<String>,
}

impl KafkaClientsListKafkaServiceClientsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            page: None,
            limit: None,
            search: None,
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

    /// Sets the `search` query parameter.
    #[must_use]
    pub fn search(mut self, search: impl Into<String>) -> Self {
        self.search = Some(search.into());
        self
    }

    /// Sets the `search` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_search(mut self, search: Option<String>) -> Self {
        self.search = search;
        self
    }
}

/// The kafka clients API, from the client's
/// [`kafka_clients`](crate::api::Hyperfluid::kafka_clients).
#[derive(Clone)]
pub struct KafkaClients {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for KafkaClients {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("KafkaClients")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl KafkaClients {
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

    /// The secret API, with the options of this one.
    #[must_use]
    pub fn secret(&self) -> super::KafkaClientsSecret {
        super::KafkaClientsSecret::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// `GET /api/v1/kafka-clients/{client_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve(
        &self,
        client_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::KafkaHfClientResponse> {
        crate::request::Request::new(http::Method::GET, "/api/v1/kafka-clients/{client_id}")
            .with_styled_path_param("client_id", client_id, "simple", false)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `DELETE /api/v1/kafka-clients/{client_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete(&self, client_id: uuid::Uuid) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::DELETE, "/api/v1/kafka-clients/{client_id}")
            .with_styled_path_param("client_id", client_id, "simple", false)
            .with_options(&self.options)
            .empty(&self.cfg)
    }

    /// `PATCH /api/v1/kafka-clients/{client_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn update(
        &self,
        client_id: uuid::Uuid,
        update_kafka_hf_client_request: crate::models::UpdateKafkaHfClientRequest,
    ) -> crate::api::Call<crate::models::KafkaHfClientResponse> {
        crate::request::Request::new(http::Method::PATCH, "/api/v1/kafka-clients/{client_id}")
            .with_styled_path_param("client_id", client_id, "simple", false)
            .with_body_param(update_kafka_hf_client_request)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `GET /api/v1/kafka-clients/{client_id}/connection-info`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_connection_info(
        &self,
        client_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::KafkaClientConnectionInfo> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/kafka-clients/{client_id}/connection-info",
        )
        .with_styled_path_param("client_id", client_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    fn list_kafka_service_clients_request(
        &self,
        kafka_service_id: uuid::Uuid,
        options: impl Into<Option<KafkaClientsListKafkaServiceClientsOptions>>,
    ) -> crate::api::Call<crate::models::KafkaHfClientsPage> {
        let KafkaClientsListKafkaServiceClientsOptions {
            page,
            limit,
            search,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/kafka-services/{kafka_service_id}/clients",
        )
        .with_styled_path_param("kafka_service_id", kafka_service_id, "simple", false)
        .with_optional_query_param("page", page)
        .with_optional_query_param("limit", limit)
        .with_optional_query_param("search", search)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/kafka-services/{kafka_service_id}/clients`, a page at a time: awaiting the call gives the first
    /// [`Page`](crate::api::Page), [`items`](crate::api::PageCall::items) every
    /// [`KafkaHfClientResponse`](crate::models::KafkaHfClientResponse) across pages
    /// and [`pages`](crate::api::PageCall::pages) every page.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_kafka_service_clients(
        &self,
        kafka_service_id: uuid::Uuid,
        options: impl Into<Option<KafkaClientsListKafkaServiceClientsOptions>>,
    ) -> crate::api::PageCall<crate::models::KafkaHfClientsPage, crate::models::KafkaHfClientResponse>
    {
        static WALK: crate::api::pagination::Walk<KafkaClientsListKafkaServiceClientsOptions> =
            crate::api::pagination::Walk::Page {
                first: 0,
                get: |options| options.page,
                set: |options, position| options.page = Some(position),
            };
        let this = self.clone();
        let call = move |options: KafkaClientsListKafkaServiceClientsOptions| {
            this.list_kafka_service_clients_request(kafka_service_id.clone(), options)
        };
        crate::api::PageCall::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::KAFKA_CLIENTS_LIST_KAFKA_SERVICE_CLIENTS,
            call,
        )
    }

    /// `POST /api/v1/kafka-services/{kafka_service_id}/clients`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409).
    pub fn create_kafka_service_client(
        &self,
        kafka_service_id: uuid::Uuid,
        create_kafka_hf_client_request: crate::models::CreateKafkaHfClientRequest,
    ) -> crate::api::Call<crate::models::KafkaHfClientResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/kafka-services/{kafka_service_id}/clients",
        )
        .with_styled_path_param("kafka_service_id", kafka_service_id, "simple", false)
        .with_body_param(create_kafka_hf_client_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
