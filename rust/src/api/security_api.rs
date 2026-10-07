// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]
#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`SecurityApi::list_org_contextual_restrictions`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct SecurityApiListOrgContextualRestrictionsOptions {
    /// Filter by DataDock ID
    pub data_dock_id: Option<uuid::Uuid>,
}

impl SecurityApiListOrgContextualRestrictionsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { data_dock_id: None }
    }

    /// Sets the `data_dock_id` query parameter.
    #[must_use]
    pub fn data_dock_id(mut self, data_dock_id: impl Into<uuid::Uuid>) -> Self {
        self.data_dock_id = Some(data_dock_id.into());
        self
    }
}

/// Query and header parameters of [`SecurityApi::create_org_contextual_restriction`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct SecurityApiCreateOrgContextualRestrictionOptions {
    /// DataDock ID (optional for org-level)
    pub data_dock_id: Option<uuid::Uuid>,
}

impl SecurityApiCreateOrgContextualRestrictionOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { data_dock_id: None }
    }

    /// Sets the `data_dock_id` query parameter.
    #[must_use]
    pub fn data_dock_id(mut self, data_dock_id: impl Into<uuid::Uuid>) -> Self {
        self.data_dock_id = Some(data_dock_id.into());
        self
    }
}

/// The security api API, from the client's
/// [`security_api`](crate::api::Hyperfluid::security_api).
#[derive(Clone)]
pub struct SecurityApi {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for SecurityApi {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("SecurityApi")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl SecurityApi {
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

    /// Get a context provider by ID.
    ///
    /// `GET /api/v1/context-providers/{provider_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_context_provider(
        &self,
        provider_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ContextProviderResponse> {
        crate::request::Request::new(http::Method::GET, "/api/v1/context-providers/{provider_id}")
            .with_styled_path_param("provider_id", &provider_id, "simple", false)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// Update a context provider.
    ///
    /// `PUT /api/v1/context-providers/{provider_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn update_context_provider(
        &self,
        provider_id: uuid::Uuid,
        update_context_provider_body: crate::models::UpdateContextProviderBody,
    ) -> crate::api::Call<crate::models::ContextProviderResponse> {
        crate::request::Request::new(http::Method::PUT, "/api/v1/context-providers/{provider_id}")
            .with_styled_path_param("provider_id", &provider_id, "simple", false)
            .with_body_param(update_context_provider_body)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// Delete a context provider.
    ///
    /// `DELETE /api/v1/context-providers/{provider_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete_context_provider(&self, provider_id: uuid::Uuid) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/context-providers/{provider_id}",
        )
        .with_styled_path_param("provider_id", &provider_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Trigger a manual sync for a context provider.
    ///
    /// `POST /api/v1/context-providers/{provider_id}/sync`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn sync_context_provider(&self, provider_id: uuid::Uuid) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/context-providers/{provider_id}/sync",
        )
        .with_styled_path_param("provider_id", &provider_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Get a contextual restriction by ID.
    ///
    /// `GET /api/v1/contextual-restrictions/{restriction_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_contextual_restriction(
        &self,
        restriction_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ContextualRestrictionResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/contextual-restrictions/{restriction_id}",
        )
        .with_styled_path_param("restriction_id", &restriction_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Update a contextual restriction.
    ///
    /// `PUT /api/v1/contextual-restrictions/{restriction_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn update_contextual_restriction(
        &self,
        restriction_id: uuid::Uuid,
        update_contextual_restriction_body: crate::models::UpdateContextualRestrictionBody,
    ) -> crate::api::Call<crate::models::ContextualRestrictionResponse> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/contextual-restrictions/{restriction_id}",
        )
        .with_styled_path_param("restriction_id", &restriction_id, "simple", false)
        .with_body_param(update_contextual_restriction_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Delete a contextual restriction.
    ///
    /// `DELETE /api/v1/contextual-restrictions/{restriction_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete_contextual_restriction(
        &self,
        restriction_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/contextual-restrictions/{restriction_id}",
        )
        .with_styled_path_param("restriction_id", &restriction_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Get datadock security settings.
    ///
    /// `GET /api/v1/data-docks/{data_dock_id}/security/settings`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn get_data_dock_security_settings_handler(
        &self,
        data_dock_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::DataDockSecuritySettingsResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/data-docks/{data_dock_id}/security/settings",
        )
        .with_styled_path_param("data_dock_id", &data_dock_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Update datadock security settings.
    ///
    /// `PUT /api/v1/data-docks/{data_dock_id}/security/settings`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403).
    pub fn update_data_dock_security_settings_handler(
        &self,
        data_dock_id: uuid::Uuid,
        update_data_dock_security_settings_body: crate::models::UpdateDataDockSecuritySettingsBody,
    ) -> crate::api::Call<crate::models::DataDockSecuritySettingsResponse> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/data-docks/{data_dock_id}/security/settings",
        )
        .with_styled_path_param("data_dock_id", &data_dock_id, "simple", false)
        .with_body_param(update_data_dock_security_settings_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// List context providers for an organization.
    ///
    /// `GET /api/v1/orgs/{organization_id}/context-providers`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_org_context_providers(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ListContextProvidersResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/context-providers",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Create a new context provider.
    ///
    /// `POST /api/v1/orgs/{organization_id}/context-providers`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403).
    pub fn create_org_context_provider(
        &self,
        organization_id: uuid::Uuid,
        create_context_provider_body: crate::models::CreateContextProviderBody,
    ) -> crate::api::Call<crate::models::ContextProviderResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/orgs/{organization_id}/context-providers",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_body_param(create_context_provider_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// List contextual restrictions for an organization.
    ///
    /// `GET /api/v1/orgs/{organization_id}/contextual-restrictions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_org_contextual_restrictions(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<SecurityApiListOrgContextualRestrictionsOptions>>,
    ) -> crate::api::Call<crate::models::ListContextualRestrictionsResponse> {
        let SecurityApiListOrgContextualRestrictionsOptions { data_dock_id } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/contextual-restrictions",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_optional_query_param("data_dock_id", data_dock_id)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Create a new contextual restriction.
    ///
    /// `POST /api/v1/orgs/{organization_id}/contextual-restrictions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403).
    pub fn create_org_contextual_restriction(
        &self,
        organization_id: uuid::Uuid,
        create_contextual_restriction_body: crate::models::CreateContextualRestrictionBody,
        options: impl Into<Option<SecurityApiCreateOrgContextualRestrictionOptions>>,
    ) -> crate::api::Call<crate::models::ContextualRestrictionResponse> {
        let SecurityApiCreateOrgContextualRestrictionOptions { data_dock_id } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/orgs/{organization_id}/contextual-restrictions",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_optional_query_param("data_dock_id", data_dock_id)
        .with_body_param(create_contextual_restriction_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Get effective security settings (org + datadock combined).
    ///
    /// `GET /api/v1/orgs/{organization_id}/data-docks/{data_dock_id}/security/effective`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_effective(
        &self,
        organization_id: uuid::Uuid,
        data_dock_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::EffectiveSecuritySettingsResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/data-docks/{data_dock_id}/security/effective",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("data_dock_id", &data_dock_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Get organization security settings.
    ///
    /// `GET /api/v1/orgs/{organization_id}/security/settings`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn get_org_security_settings_handler(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::OrgSecuritySettingsResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/security/settings",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Update organization security settings.
    ///
    /// `PUT /api/v1/orgs/{organization_id}/security/settings`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403).
    pub fn update_org_security_settings_handler(
        &self,
        organization_id: uuid::Uuid,
        update_org_security_settings_body: crate::models::UpdateOrgSecuritySettingsBody,
    ) -> crate::api::Call<crate::models::OrgSecuritySettingsResponse> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/orgs/{organization_id}/security/settings",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_body_param(update_org_security_settings_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Get aggregated user context.
    ///
    /// `GET /api/v1/orgs/{organization_id}/users/{user_id}/context`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_org_user_context(
        &self,
        organization_id: uuid::Uuid,
        user_id: &str,
    ) -> crate::api::Call<crate::models::UserContextResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/users/{user_id}/context",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_path_param("user_id", user_id)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
