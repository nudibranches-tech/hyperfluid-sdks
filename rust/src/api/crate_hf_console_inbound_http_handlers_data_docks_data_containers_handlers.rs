// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers::list_data_dock_data_containers`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersListDataDockDataContainersOptions
{
    /// Filter by exact data container name (names are unique within a data dock).
    pub name: Option<String>,
}

impl CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersListDataDockDataContainersOptions {
        /// Options with no parameter set.
        #[must_use]
        pub fn new(
            ) -> Self {
            Self {
                name: None,
                }
        }

        /// Sets the `name` query parameter.
        #[must_use]
        pub fn name(mut self, name: impl Into<String>) -> Self {
            self.name = Some(name.into());
            self
        }

        /// Sets the `name` query parameter, or unsets it with `None`.
        #[must_use]
        pub fn maybe_name(mut self, name: Option<String>) -> Self {
            self.name = name;
            self
        }

    }

/// The crate hf console inbound http handlers data docks data containers handlers API, from the client's
/// [`crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers`](crate::api::Hyperfluid::crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers).
#[derive(Clone)]
pub struct CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers {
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

    /// `GET /api/v1/data-docks/{data_dock_id}/data-containers`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_data_dock_data_containers(
        &self,
        data_dock_id: uuid::Uuid,
        options: impl Into<Option<CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersListDataDockDataContainersOptions>>,
    ) -> crate::api::Call<Vec<crate::models::DataContainerOverview>> {
        let CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersListDataDockDataContainersOptions {
                name,

            } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/data-docks/{data_dock_id}/data-containers",
        )
        .with_styled_path_param("data_dock_id", &data_dock_id, "simple", false)
        .with_optional_query_param("name", name)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
