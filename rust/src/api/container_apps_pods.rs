// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`ContainerAppsPods::list_logs`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct ContainerAppsPodsListLogsOptions {
    /// Number of tail lines to start from (default: 100)
    pub tail_lines: Option<i64>,
    /// Read logs from the previous (last terminated) container instance so crash-loop output survives a restart (default: false)
    pub previous: Option<bool>,
    /// Container to read. Defaults to the pod's only/main container; name an
    /// init container explicitly to tail its logs. 404 if the pod has no
    /// container of that name.
    pub container: Option<String>,
}

impl ContainerAppsPodsListLogsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            tail_lines: None,
            previous: None,
            container: None,
        }
    }

    /// Sets the `tail_lines` query parameter.
    #[must_use]
    pub fn tail_lines(mut self, tail_lines: impl Into<i64>) -> Self {
        self.tail_lines = Some(tail_lines.into());
        self
    }

    /// Sets the `tail_lines` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_tail_lines(mut self, tail_lines: Option<i64>) -> Self {
        self.tail_lines = tail_lines;
        self
    }

    /// Sets the `previous` query parameter.
    #[must_use]
    pub fn previous(mut self, previous: impl Into<bool>) -> Self {
        self.previous = Some(previous.into());
        self
    }

    /// Sets the `previous` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_previous(mut self, previous: Option<bool>) -> Self {
        self.previous = previous;
        self
    }

    /// Sets the `container` query parameter.
    #[must_use]
    pub fn container(mut self, container: impl Into<String>) -> Self {
        self.container = Some(container.into());
        self
    }

    /// Sets the `container` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_container(mut self, container: Option<String>) -> Self {
        self.container = container;
        self
    }
}

/// The container apps pods API, from
/// [`ContainerApps::pods`](crate::api::ContainerApps::pods).
#[derive(Clone)]
pub struct ContainerAppsPods {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for ContainerAppsPods {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("ContainerAppsPods")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl ContainerAppsPods {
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

    /// `GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/pods`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        app_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::ContainerAppPodInfo>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/container-apps/{app_id}/pods",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("app_id", &app_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/pods/{pod_name}/logs`, as an event stream.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list_logs(
        &self,
        organization_id: uuid::Uuid,
        app_id: uuid::Uuid,
        pod_name: &str,
        options: impl Into<Option<ContainerAppsPodsListLogsOptions>>,
    ) -> crate::api::Call<crate::api::EventStream> {
        let ContainerAppsPodsListLogsOptions {
            tail_lines,
            previous,
            container,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/container-apps/{app_id}/pods/{pod_name}/logs",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("app_id", &app_id, "simple", false)
        .with_path_param("pod_name", pod_name)
        .with_optional_query_param("tail_lines", tail_lines)
        .with_optional_query_param("previous", previous)
        .with_optional_query_param("container", container)
        .with_options(&self.options)
        .events(&self.cfg)
    }
}
