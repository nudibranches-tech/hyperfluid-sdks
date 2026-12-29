// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`KafkaServices::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct KafkaServicesListOptions {
    /// Zero-based page (default 0).
    pub page: Option<i64>,
    /// Page size, clamped to 1..=200 (default 50).
    pub limit: Option<i64>,
    /// Case-insensitive part of the name.
    pub search: Option<String>,
}

impl KafkaServicesListOptions {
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

/// The kafka services API, from the client's
/// [`kafka_services`](crate::api::Hyperfluid::kafka_services).
#[derive(Clone)]
pub struct KafkaServices {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for KafkaServices {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("KafkaServices")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl KafkaServices {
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

    /// The rebalance API, with the options of this one.
    #[must_use]
    pub fn rebalance(&self) -> super::KafkaServicesRebalance {
        super::KafkaServicesRebalance::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// `GET /api/v1/kafka-services/{kafka_service_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve(
        &self,
        kafka_service_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::KafkaHfServiceResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/kafka-services/{kafka_service_id}",
        )
        .with_styled_path_param("kafka_service_id", kafka_service_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/kafka-services/{kafka_service_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 500).
    pub fn delete_kafka_hf_service(&self, kafka_service_id: uuid::Uuid) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/kafka-services/{kafka_service_id}",
        )
        .with_styled_path_param("kafka_service_id", kafka_service_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PATCH /api/v1/kafka-services/{kafka_service_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 500, 503).
    pub fn update(
        &self,
        kafka_service_id: uuid::Uuid,
        update_kafka_hf_service_request: crate::models::UpdateKafkaHfServiceRequest,
    ) -> crate::api::Call<crate::models::KafkaHfServiceResponse> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/kafka-services/{kafka_service_id}",
        )
        .with_styled_path_param("kafka_service_id", kafka_service_id, "simple", false)
        .with_body_param(update_kafka_hf_service_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/kafka-services/{kafka_service_id}/cluster-ca`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve_cluster_ca(
        &self,
        kafka_service_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::KafkaClusterCaResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/kafka-services/{kafka_service_id}/cluster-ca",
        )
        .with_styled_path_param("kafka_service_id", kafka_service_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The cluster's metadata as the console stored it. Superseded by the live broker routes
    /// (`GET .../broker`, `.../topics`, `.../consumer-groups`): the console no longer calls it.
    ///
    /// `GET /api/v1/kafka-services/{kafka_service_id}/metadata`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    #[deprecated]
    pub fn retrieve_metadata(
        &self,
        kafka_service_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::KafkaMetadata> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/kafka-services/{kafka_service_id}/metadata",
        )
        .with_styled_path_param("kafka_service_id", kafka_service_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/kafka-services/{kafka_service_id}/node-pool-migration`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 500).
    pub fn node_pool_migration(
        &self,
        kafka_service_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::KafkaNodePoolMigrationResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/kafka-services/{kafka_service_id}/node-pool-migration",
        )
        .with_styled_path_param("kafka_service_id", kafka_service_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    fn list_request(
        &self,
        org_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<KafkaServicesListOptions>>,
    ) -> crate::api::Call<crate::models::KafkaHfServicesPage> {
        let KafkaServicesListOptions {
            page,
            limit,
            search,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services",
        )
        .with_styled_path_param("org_id", org_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_optional_query_param("page", page)
        .with_optional_query_param("limit", limit)
        .with_optional_query_param("search", search)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services`, a page at a time: awaiting the call gives the first
    /// [`Page`](crate::api::Page), [`items`](crate::api::PageCall::items) every
    /// [`KafkaHfServiceResponse`](crate::models::KafkaHfServiceResponse) across pages
    /// and [`pages`](crate::api::PageCall::pages) every page.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list(
        &self,
        org_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<KafkaServicesListOptions>>,
    ) -> crate::api::PageCall<
        crate::models::KafkaHfServicesPage,
        crate::models::KafkaHfServiceResponse,
    > {
        static WALK: crate::api::pagination::Walk<KafkaServicesListOptions> =
            crate::api::pagination::Walk::Page {
                first: 0,
                get: |options| options.page,
                set: |options, position| options.page = Some(position),
            };
        let this = self.clone();
        let call = move |options: KafkaServicesListOptions| {
            this.list_request(org_id.clone(), harbor_id.clone(), options)
        };
        crate::api::PageCall::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::KAFKA_SERVICES_LIST,
            call,
        )
    }

    /// `POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 422, 500).
    pub fn create(
        &self,
        org_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        create_kafka_hf_service_request: crate::models::CreateKafkaHfServiceRequest,
    ) -> crate::api::Call<crate::models::KafkaHfServiceResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services",
        )
        .with_styled_path_param("org_id", org_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(create_kafka_hf_service_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Deprecated: superseded by the id-scoped canonical
    /// `DELETE /api/v1/kafka-services/{kafka_service_id}` above. Kept as a
    /// harbor-scoped alias only because hfctl/terraform may still be pinned to
    /// this path — do not remove without a deprecation window.
    ///
    /// Deprecated: use `DELETE /api/v1/kafka-services/{kafka_service_id}` instead. Kept for existing hfctl/terraform callers pinned to the harbor-scoped path.
    ///
    /// `DELETE /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services/{kafka_service_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 500).
    pub fn delete_kafka_hf_service_by_harbor(
        &self,
        org_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        kafka_service_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services/{kafka_service_id}",
        )
        .with_styled_path_param("org_id", org_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_styled_path_param("kafka_service_id", kafka_service_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }
}
