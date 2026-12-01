// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`NetworkMap::retrieve`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct NetworkMapRetrieveOptions {
    /// Edges seen within this many seconds. Default 30 days; from 60 seconds to
    /// the retention (90 days), anything else is a 400.
    pub since_secs: Option<i64>,
    /// The `direction` query parameter.
    pub direction: Option<NetworkDirection>,
    /// The `verdict` query parameter.
    pub verdict: Option<NetworkVerdict>,
    /// Only the edges with an external peer at one end.
    pub external_only: Option<bool>,
    /// Only the edges of this resource (with `resource_name`): its kind, as the
    /// nodes name it (`ContainerApp`, `ManagedPostgreSQL`, `HfVirtualMachine`…).
    pub resource_kind: Option<String>,
    /// The `resource_name` query parameter.
    pub resource_name: Option<String>,
    /// Adds the declared links that no observed edge matches, as edges with
    /// `observed: false`. Default `false`. Honoured only for a caller who holds
    /// `ServiceLinkRead` on the environment, and only without `verdict` or
    /// `external_only`, and with `direction` unset or `internal`.
    pub include_declared: Option<bool>,
}

impl NetworkMapRetrieveOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            since_secs: None,
            direction: None,
            verdict: None,
            external_only: None,
            resource_kind: None,
            resource_name: None,
            include_declared: None,
        }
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

    /// Sets the `direction` query parameter.
    #[must_use]
    pub fn direction(mut self, direction: impl Into<NetworkDirection>) -> Self {
        self.direction = Some(direction.into());
        self
    }

    /// Sets the `direction` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_direction(mut self, direction: Option<NetworkDirection>) -> Self {
        self.direction = direction;
        self
    }

    /// Sets the `verdict` query parameter.
    #[must_use]
    pub fn verdict(mut self, verdict: impl Into<NetworkVerdict>) -> Self {
        self.verdict = Some(verdict.into());
        self
    }

    /// Sets the `verdict` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_verdict(mut self, verdict: Option<NetworkVerdict>) -> Self {
        self.verdict = verdict;
        self
    }

    /// Sets the `external_only` query parameter.
    #[must_use]
    pub fn external_only(mut self, external_only: impl Into<bool>) -> Self {
        self.external_only = Some(external_only.into());
        self
    }

    /// Sets the `external_only` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_external_only(mut self, external_only: Option<bool>) -> Self {
        self.external_only = external_only;
        self
    }

    /// Sets the `resource_kind` query parameter.
    #[must_use]
    pub fn resource_kind(mut self, resource_kind: impl Into<String>) -> Self {
        self.resource_kind = Some(resource_kind.into());
        self
    }

    /// Sets the `resource_kind` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_resource_kind(mut self, resource_kind: Option<String>) -> Self {
        self.resource_kind = resource_kind;
        self
    }

    /// Sets the `resource_name` query parameter.
    #[must_use]
    pub fn resource_name(mut self, resource_name: impl Into<String>) -> Self {
        self.resource_name = Some(resource_name.into());
        self
    }

    /// Sets the `resource_name` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_resource_name(mut self, resource_name: Option<String>) -> Self {
        self.resource_name = resource_name;
        self
    }

    /// Sets the `include_declared` query parameter.
    #[must_use]
    pub fn include_declared(mut self, include_declared: impl Into<bool>) -> Self {
        self.include_declared = Some(include_declared.into());
        self
    }

    /// Sets the `include_declared` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_include_declared(mut self, include_declared: Option<bool>) -> Self {
        self.include_declared = include_declared;
        self
    }
}

/// The network map API, from the client's
/// [`network_map`](crate::api::Hyperfluid::network_map).
#[derive(Clone)]
pub struct NetworkMap {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for NetworkMap {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("NetworkMap")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl NetworkMap {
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

    /// The edges API, with the options of this one.
    #[must_use]
    pub fn edges(&self) -> super::NetworkMapEdges {
        super::NetworkMapEdges::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The network map of an environment: what talks to what, in both directions,
    /// forwarded and dropped, with the external network at the edge of it.
    ///
    /// With `resource_kind` and `resource_name`, only the edges of that resource.
    /// `collector` says whether the map can be trusted to be complete: an empty map
    /// with an `unavailable` or `disabled` collector is an unobserved network, not
    /// a quiet one.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/network-map`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<NetworkMapRetrieveOptions>>,
    ) -> crate::api::Call<crate::models::NetworkMapResponse> {
        let NetworkMapRetrieveOptions {
            since_secs,
            direction,
            verdict,
            external_only,
            resource_kind,
            resource_name,
            include_declared,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/network-map",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_optional_query_param("since_secs", since_secs)
        .with_optional_query_param("direction", direction)
        .with_optional_query_param("verdict", verdict)
        .with_optional_query_param("external_only", external_only)
        .with_optional_query_param("resource_kind", resource_kind)
        .with_optional_query_param("resource_name", resource_name)
        .with_optional_query_param("include_declared", include_declared)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
