// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`Egress::retrieve_explain`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct EgressRetrieveExplainOptions {
    /// The `host` query parameter.
    pub host: Option<String>,
    /// The `cidr` query parameter.
    pub cidr: Option<String>,
    /// The `port` query parameter.
    pub port: Option<i32>,
    /// The `protocol` query parameter.
    pub protocol: Option<EgressProtocolDto>,
    /// The `harbor_id` query parameter.
    pub harbor_id: Option<String>,
}

impl EgressRetrieveExplainOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            host: None,
            cidr: None,
            port: None,
            protocol: None,
            harbor_id: None,
        }
    }

    /// Sets the `host` query parameter.
    #[must_use]
    pub fn host(mut self, host: impl Into<String>) -> Self {
        self.host = Some(host.into());
        self
    }

    /// Sets the `host` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_host(mut self, host: Option<String>) -> Self {
        self.host = host;
        self
    }

    /// Sets the `cidr` query parameter.
    #[must_use]
    pub fn cidr(mut self, cidr: impl Into<String>) -> Self {
        self.cidr = Some(cidr.into());
        self
    }

    /// Sets the `cidr` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_cidr(mut self, cidr: Option<String>) -> Self {
        self.cidr = cidr;
        self
    }

    /// Sets the `port` query parameter.
    #[must_use]
    pub fn port(mut self, port: impl Into<i32>) -> Self {
        self.port = Some(port.into());
        self
    }

    /// Sets the `port` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_port(mut self, port: Option<i32>) -> Self {
        self.port = port;
        self
    }

    /// Sets the `protocol` query parameter.
    #[must_use]
    pub fn protocol(mut self, protocol: impl Into<EgressProtocolDto>) -> Self {
        self.protocol = Some(protocol.into());
        self
    }

    /// Sets the `protocol` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_protocol(mut self, protocol: Option<EgressProtocolDto>) -> Self {
        self.protocol = protocol;
        self
    }

    /// Sets the `harbor_id` query parameter.
    #[must_use]
    pub fn harbor_id(mut self, harbor_id: impl Into<String>) -> Self {
        self.harbor_id = Some(harbor_id.into());
        self
    }

    /// Sets the `harbor_id` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_harbor_id(mut self, harbor_id: Option<String>) -> Self {
        self.harbor_id = harbor_id;
        self
    }
}

/// Query and header parameters of [`Egress::list_dropped`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct EgressListDroppedOptions {
    /// Default 86400 (one day), at most 30 days.
    pub since_secs: Option<i64>,
}

impl EgressListDroppedOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { since_secs: None }
    }

    /// Sets the `since_secs` query parameter.
    #[must_use]
    pub fn since_secs(mut self, since_secs: impl Into<i64>) -> Self {
        self.since_secs = Some(since_secs.into());
        self
    }

    /// Sets the `since_secs` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_since_secs(mut self, since_secs: Option<i64>) -> Self {
        self.since_secs = since_secs;
        self
    }
}

/// The egress API, from the client's
/// [`egress`](crate::api::Hyperfluid::egress).
#[derive(Clone)]
pub struct Egress {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for Egress {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("Egress")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl Egress {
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

    /// The lists API, with the options of this one.
    #[must_use]
    pub fn lists(&self) -> super::EgressLists {
        super::EgressLists::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The reviews API, with the options of this one.
    #[must_use]
    pub fn reviews(&self) -> super::EgressReviews {
        super::EgressReviews::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The organization's egress list: what it keeps of the platform's, the
    /// offers it does not hold yet, and what the platform opened for it alone.
    ///
    /// `GET /api/v1/organizations/{organization_id}/egress`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn get_organization_egress(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::OrganizationEgressResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/egress",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Follow the platform, or keep an own list within what the platform opens.
    ///
    /// `PUT /api/v1/organizations/{organization_id}/egress`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409).
    pub fn set_organization_egress(
        &self,
        organization_id: uuid::Uuid,
        set_organization_egress_request: crate::models::SetOrganizationEgressRequest,
    ) -> crate::api::Call<crate::models::OrganizationEgressResponse> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/egress",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_body_param(set_organization_egress_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Would this destination be allowed? `allowed`, `not_in_environment` (the
    /// organization holds it, the environment's own list does not),
    /// `not_allowed_by_organization` (the platform offers it: a reviewer may
    /// accept it), or `not_offered_by_platform` (it needs the cockpit).
    ///
    /// `GET /api/v1/organizations/{organization_id}/egress/explain`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn retrieve_explain(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<EgressRetrieveExplainOptions>>,
    ) -> crate::api::Call<crate::models::ExplainEgressResponse> {
        let EgressRetrieveExplainOptions {
            host,
            cidr,
            port,
            protocol,
            harbor_id,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/egress/explain",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("host", host)
        .with_optional_query_param("cidr", cidr)
        .with_optional_query_param("port", port)
        .with_optional_query_param("protocol", protocol)
        .with_optional_query_param("harbor_id", harbor_id)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The resolved tenant egress mode of the installation (set in the cockpit only).
    ///
    /// `GET /api/v1/organizations/{organization_id}/egress/mode`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn retrieve_mode(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::EgressModeResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/egress/mode",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Enable an offered platform rule for the organization: a reference to it
    /// is appended to the organization's list.
    ///
    /// `POST /api/v1/organizations/{organization_id}/egress/offers/{platform_rule}/accept`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn accept_offer(
        &self,
        organization_id: uuid::Uuid,
        platform_rule: &str,
        accept_egress_offer_request: crate::models::AcceptEgressOfferRequest,
    ) -> crate::api::Call<crate::models::OrganizationEgressResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/egress/offers/{platform_rule}/accept",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_path_param("platform_rule", platform_rule)
        .with_body_param(accept_egress_offer_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The environment's egress list and its egress lists.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn get_harbor_egress(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::HarborEgressResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Follow the organization, or keep an own list within the organization's.
    ///
    /// `PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn set_harbor_egress(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        set_harbor_egress_request: crate::models::SetHarborEgressRequest,
    ) -> crate::api::Call<crate::models::HarborEgressResponse> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(set_harbor_egress_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The destinations the environment's workloads were refused, from the
    /// network map. Like the network map, only the flows of resources the caller
    /// may read are listed; the pods no resource owns only to a caller who may
    /// read the environment's service links.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/dropped`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn list_dropped(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<EgressListDroppedOptions>>,
    ) -> crate::api::Call<Vec<crate::models::DroppedDestinationDto>> {
        let EgressListDroppedOptions { since_secs } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/dropped",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_optional_query_param("since_secs", since_secs)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Who manages the environment's egress lists.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/managers`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list_managers(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::EgressManagerDto>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/managers",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
