// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The user attributes API, from the client's
/// [`user_attributes`](crate::api::Hyperfluid::user_attributes).
#[derive(Clone)]
pub struct UserAttributes {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for UserAttributes {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("UserAttributes")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl UserAttributes {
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

    /// List all user attributes for an organization.
    ///
    /// Returns all users and their attributes for the specified organization.
    /// This is useful for administrative views showing all user access configurations.
    /// Only organization viewers and above can access this endpoint.
    ///
    /// `GET /api/v1/organizations/{organization_id}/user-attributes`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::OrgUserAttributesResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/user-attributes",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// List all attributes for a user in an organization.
    ///
    /// Returns all RLS attributes assigned to the user in the specified organization.
    /// Attributes are in `namespace::value` format (e.g., `region::occitanie`).
    ///
    /// `GET /api/v1/organizations/{organization_id}/users/{user_id}/attributes`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list_organization_user_attributes(
        &self,
        organization_id: uuid::Uuid,
        user_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ListUserAttributesResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/users/{user_id}/attributes",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("user_id", &user_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Set all attributes for a user (replaces existing).
    ///
    /// Replaces all existing attributes for the user with the provided list.
    /// All attributes must be in valid `namespace::value` format.
    /// Only organization owners can perform this operation.
    ///
    /// `PUT /api/v1/organizations/{organization_id}/users/{user_id}/attributes`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn update_organization_user_attributes(
        &self,
        organization_id: uuid::Uuid,
        user_id: uuid::Uuid,
        set_user_attributes_request: crate::models::SetUserAttributesRequest,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/users/{user_id}/attributes",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("user_id", &user_id, "simple", false)
        .with_body_param(set_user_attributes_request)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Add a single attribute to a user.
    ///
    /// Adds a new attribute to the user's existing attributes.
    /// The attribute must be in valid `namespace::value` format.
    /// If the attribute already exists, this is a no-op.
    /// Only organization owners can perform this operation.
    ///
    /// `POST /api/v1/organizations/{organization_id}/users/{user_id}/attributes`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn create_organization_user_attribute(
        &self,
        organization_id: uuid::Uuid,
        user_id: uuid::Uuid,
        add_user_attribute_request: crate::models::AddUserAttributeRequest,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/users/{user_id}/attributes",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("user_id", &user_id, "simple", false)
        .with_body_param(add_user_attribute_request)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Remove a single attribute from a user.
    ///
    /// Removes the specified attribute from the user.
    /// The attribute path parameter must be URL-encoded (e.g., `region%3A%3Aoccitanie`).
    /// Only organization owners can perform this operation.
    ///
    /// `DELETE /api/v1/organizations/{organization_id}/users/{user_id}/attributes/{attribute}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn delete_organization_user_attribute(
        &self,
        organization_id: uuid::Uuid,
        user_id: uuid::Uuid,
        attribute: &str,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/users/{user_id}/attributes/{attribute}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("user_id", &user_id, "simple", false)
        .with_path_param("attribute", attribute)
        .with_options(&self.options)
        .empty(&self.cfg)
    }
}
