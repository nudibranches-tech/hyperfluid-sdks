# this file is @generated
"""Security API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    ContextProviderResponse,
    ContextualRestrictionResponse,
    CreateContextProviderBody,
    CreateContextualRestrictionBody,
    DataDockSecuritySettingsResponse,
    EffectiveSecuritySettingsResponse,
    ListContextProvidersResponse,
    ListContextualRestrictionsResponse,
    OrgSecuritySettingsResponse,
    UpdateContextProviderBody,
    UpdateContextualRestrictionBody,
    UpdateDataDockSecuritySettingsBody,
    UpdateOrgSecuritySettingsBody,
    UserContextResponse,
)
from ..serialization import UNSET, Unset, to_json_value
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
    serialize_query_params,
)


class AsyncSecurity(ApiBaseAsync):
    """Security API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncSecurityWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncSecurityWithRawResponse(self)

    async def retrieve_context_provider(
        self,
        provider_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ContextProviderResponse:
        """Get a context provider by ID."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/context-providers/{provider_id}",
                path_params={
                    "provider_id": encode_path_param(
                        "provider_id", provider_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, ContextProviderResponse)

    async def update_context_provider(
        self,
        provider_id: UUID,
        *,
        config: t.Any = None,
        enabled: bool | None | Unset = UNSET,
        name: str | None | Unset = UNSET,
        sync_interval_seconds: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ContextProviderResponse:
        """Update a context provider."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/context-providers/{provider_id}",
                path_params={
                    "provider_id": encode_path_param(
                        "provider_id", provider_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateContextProviderBody(
                        config=config,
                        enabled=enabled,
                        name=name,
                        sync_interval_seconds=sync_interval_seconds,
                    ),
                    UpdateContextProviderBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, ContextProviderResponse)

    async def delete_context_provider(
        self,
        provider_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Delete a context provider."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/context-providers/{provider_id}",
                path_params={
                    "provider_id": encode_path_param(
                        "provider_id", provider_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    async def sync_context_provider(
        self,
        provider_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Trigger a manual sync for a context provider."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/context-providers/{provider_id}/sync",
                path_params={
                    "provider_id": encode_path_param(
                        "provider_id", provider_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    async def retrieve_contextual_restriction(
        self,
        restriction_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ContextualRestrictionResponse:
        """Get a contextual restriction by ID."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/contextual-restrictions/{restriction_id}",
                path_params={
                    "restriction_id": encode_path_param(
                        "restriction_id", restriction_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, ContextualRestrictionResponse)

    async def update_contextual_restriction(
        self,
        restriction_id: UUID,
        *,
        data_selector: t.Any = None,
        description: str | None | Unset = UNSET,
        enabled: bool | None | Unset = UNSET,
        name: str | None | Unset = UNSET,
        priority: int | None | Unset = UNSET,
        user_requirement: t.Any = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ContextualRestrictionResponse:
        """Update a contextual restriction."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/contextual-restrictions/{restriction_id}",
                path_params={
                    "restriction_id": encode_path_param(
                        "restriction_id", restriction_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateContextualRestrictionBody(
                        data_selector=data_selector,
                        description=description,
                        enabled=enabled,
                        name=name,
                        priority=priority,
                        user_requirement=user_requirement,
                    ),
                    UpdateContextualRestrictionBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, ContextualRestrictionResponse)

    async def delete_contextual_restriction(
        self,
        restriction_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Delete a contextual restriction."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/contextual-restrictions/{restriction_id}",
                path_params={
                    "restriction_id": encode_path_param(
                        "restriction_id", restriction_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    async def get_data_dock_security_settings_handler(
        self,
        data_dock_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DataDockSecuritySettingsResponse:
        """Get datadock security settings."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-docks/{data_dock_id}/security/settings",
                path_params={
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, DataDockSecuritySettingsResponse)

    async def update_data_dock_security_settings_handler(
        self,
        data_dock_id: UUID,
        *,
        column_label_matching: bool | None | Unset = UNSET,
        contextual_restrictions_enabled: bool | None | Unset = UNSET,
        office_hours_override: str | None | Unset = UNSET,
        read_only_mode: bool | None | Unset = UNSET,
        rls_enabled_catalogs: list[str] | None | Unset = UNSET,
        rls_enabled_schemas: list[str] | None | Unset = UNSET,
        rls_enabled_tables: list[str] | None | Unset = UNSET,
        rls_label_column: str | None | Unset = UNSET,
        sensitivity_enforcement: bool | None | Unset = UNSET,
        table_label_matching: bool | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DataDockSecuritySettingsResponse:
        """Update datadock security settings.

        :param office_hours_override: Office hours override: "inherit", "enabled", or "disabled" """
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/data-docks/{data_dock_id}/security/settings",
                path_params={
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateDataDockSecuritySettingsBody(
                        column_label_matching=column_label_matching,
                        contextual_restrictions_enabled=contextual_restrictions_enabled,
                        office_hours_override=office_hours_override,
                        read_only_mode=read_only_mode,
                        rls_enabled_catalogs=rls_enabled_catalogs,
                        rls_enabled_schemas=rls_enabled_schemas,
                        rls_enabled_tables=rls_enabled_tables,
                        rls_label_column=rls_label_column,
                        sensitivity_enforcement=sensitivity_enforcement,
                        table_label_matching=table_label_matching,
                    ),
                    UpdateDataDockSecuritySettingsBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, DataDockSecuritySettingsResponse)

    async def list_org_context_providers(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ListContextProvidersResponse:
        """List context providers for an organization."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/context-providers",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, ListContextProvidersResponse)

    async def create_org_context_provider(
        self,
        organization_id: UUID,
        *,
        config: t.Any,
        name: str,
        provider_type: str,
        enabled: bool | None | Unset = UNSET,
        sync_interval_seconds: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ContextProviderResponse:
        """Create a new context provider.

        :param config: Configuration JSON based on provider type
        :param provider_type: Provider type: "csv" or "http_api" """
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/orgs/{organization_id}/context-providers",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateContextProviderBody(
                        config=config,
                        enabled=enabled,
                        name=name,
                        provider_type=provider_type,
                        sync_interval_seconds=sync_interval_seconds,
                    ),
                    CreateContextProviderBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, ContextProviderResponse)

    async def list_org_contextual_restrictions(
        self,
        organization_id: UUID,
        *,
        data_dock_id: UUID | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ListContextualRestrictionsResponse:
        """List contextual restrictions for an organization.

        :param data_dock_id: Filter by DataDock ID"""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/contextual-restrictions",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "data_dock_id": data_dock_id,
                    },
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, ListContextualRestrictionsResponse)

    async def create_org_contextual_restriction(
        self,
        organization_id: UUID,
        *,
        data_selector: t.Any,
        name: str,
        user_requirement: t.Any,
        description: str | None | Unset = UNSET,
        enabled: bool | None | Unset = UNSET,
        priority: int | None | Unset = UNSET,
        data_dock_id: UUID | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ContextualRestrictionResponse:
        """Create a new contextual restriction.

        :param data_dock_id: DataDock ID (optional for org-level)"""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/orgs/{organization_id}/contextual-restrictions",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "data_dock_id": data_dock_id,
                    },
                ),
                json_body=to_json_value(
                    CreateContextualRestrictionBody(
                        data_selector=data_selector,
                        description=description,
                        enabled=enabled,
                        name=name,
                        priority=priority,
                        user_requirement=user_requirement,
                    ),
                    CreateContextualRestrictionBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, ContextualRestrictionResponse)

    async def retrieve_effective(
        self,
        organization_id: UUID,
        data_dock_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EffectiveSecuritySettingsResponse:
        """Get effective security settings (org + datadock combined)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/data-docks/{data_dock_id}/security/effective",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, EffectiveSecuritySettingsResponse)

    async def get_org_security_settings_handler(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrgSecuritySettingsResponse:
        """Get organization security settings."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/security/settings",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, OrgSecuritySettingsResponse)

    async def update_org_security_settings_handler(
        self,
        organization_id: UUID,
        *,
        office_hours_enabled: bool | None | Unset = UNSET,
        office_hours_end_utc: str | None | Unset = UNSET,
        office_hours_start_utc: str | None | Unset = UNSET,
        zero_trust_mode: bool | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrgSecuritySettingsResponse:
        """Update organization security settings."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/orgs/{organization_id}/security/settings",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateOrgSecuritySettingsBody(
                        office_hours_enabled=office_hours_enabled,
                        office_hours_end_utc=office_hours_end_utc,
                        office_hours_start_utc=office_hours_start_utc,
                        zero_trust_mode=zero_trust_mode,
                    ),
                    UpdateOrgSecuritySettingsBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, OrgSecuritySettingsResponse)

    async def retrieve_org_user_context(
        self,
        organization_id: UUID,
        user_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> UserContextResponse:
        """Get aggregated user context."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/users/{user_id}/context",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "user_id": user_id,
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, UserContextResponse)


class AsyncSecurityWithRawResponse:
    """The methods of :class:`AsyncSecurity`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncSecurity) -> None:
        self.retrieve_context_provider = async_to_raw_response_wrapper(
            resource.retrieve_context_provider
        )
        self.update_context_provider = async_to_raw_response_wrapper(
            resource.update_context_provider
        )
        self.delete_context_provider = async_to_raw_response_wrapper(
            resource.delete_context_provider
        )
        self.sync_context_provider = async_to_raw_response_wrapper(
            resource.sync_context_provider
        )
        self.retrieve_contextual_restriction = async_to_raw_response_wrapper(
            resource.retrieve_contextual_restriction
        )
        self.update_contextual_restriction = async_to_raw_response_wrapper(
            resource.update_contextual_restriction
        )
        self.delete_contextual_restriction = async_to_raw_response_wrapper(
            resource.delete_contextual_restriction
        )
        self.get_data_dock_security_settings_handler = async_to_raw_response_wrapper(
            resource.get_data_dock_security_settings_handler
        )
        self.update_data_dock_security_settings_handler = async_to_raw_response_wrapper(
            resource.update_data_dock_security_settings_handler
        )
        self.list_org_context_providers = async_to_raw_response_wrapper(
            resource.list_org_context_providers
        )
        self.create_org_context_provider = async_to_raw_response_wrapper(
            resource.create_org_context_provider
        )
        self.list_org_contextual_restrictions = async_to_raw_response_wrapper(
            resource.list_org_contextual_restrictions
        )
        self.create_org_contextual_restriction = async_to_raw_response_wrapper(
            resource.create_org_contextual_restriction
        )
        self.retrieve_effective = async_to_raw_response_wrapper(
            resource.retrieve_effective
        )
        self.get_org_security_settings_handler = async_to_raw_response_wrapper(
            resource.get_org_security_settings_handler
        )
        self.update_org_security_settings_handler = async_to_raw_response_wrapper(
            resource.update_org_security_settings_handler
        )
        self.retrieve_org_user_context = async_to_raw_response_wrapper(
            resource.retrieve_org_user_context
        )


class Security(ApiBaseSync):
    """Security API."""

    @property
    def with_raw_response(self) -> SecurityWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return SecurityWithRawResponse(self)

    def retrieve_context_provider(
        self,
        provider_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ContextProviderResponse:
        """Get a context provider by ID."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/context-providers/{provider_id}",
                path_params={
                    "provider_id": encode_path_param(
                        "provider_id", provider_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, ContextProviderResponse)

    def update_context_provider(
        self,
        provider_id: UUID,
        *,
        config: t.Any = None,
        enabled: bool | None | Unset = UNSET,
        name: str | None | Unset = UNSET,
        sync_interval_seconds: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ContextProviderResponse:
        """Update a context provider."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/context-providers/{provider_id}",
                path_params={
                    "provider_id": encode_path_param(
                        "provider_id", provider_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateContextProviderBody(
                        config=config,
                        enabled=enabled,
                        name=name,
                        sync_interval_seconds=sync_interval_seconds,
                    ),
                    UpdateContextProviderBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, ContextProviderResponse)

    def delete_context_provider(
        self,
        provider_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Delete a context provider."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/context-providers/{provider_id}",
                path_params={
                    "provider_id": encode_path_param(
                        "provider_id", provider_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    def sync_context_provider(
        self,
        provider_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Trigger a manual sync for a context provider."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/context-providers/{provider_id}/sync",
                path_params={
                    "provider_id": encode_path_param(
                        "provider_id", provider_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    def retrieve_contextual_restriction(
        self,
        restriction_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ContextualRestrictionResponse:
        """Get a contextual restriction by ID."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/contextual-restrictions/{restriction_id}",
                path_params={
                    "restriction_id": encode_path_param(
                        "restriction_id", restriction_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, ContextualRestrictionResponse)

    def update_contextual_restriction(
        self,
        restriction_id: UUID,
        *,
        data_selector: t.Any = None,
        description: str | None | Unset = UNSET,
        enabled: bool | None | Unset = UNSET,
        name: str | None | Unset = UNSET,
        priority: int | None | Unset = UNSET,
        user_requirement: t.Any = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ContextualRestrictionResponse:
        """Update a contextual restriction."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/contextual-restrictions/{restriction_id}",
                path_params={
                    "restriction_id": encode_path_param(
                        "restriction_id", restriction_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateContextualRestrictionBody(
                        data_selector=data_selector,
                        description=description,
                        enabled=enabled,
                        name=name,
                        priority=priority,
                        user_requirement=user_requirement,
                    ),
                    UpdateContextualRestrictionBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, ContextualRestrictionResponse)

    def delete_contextual_restriction(
        self,
        restriction_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Delete a contextual restriction."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/contextual-restrictions/{restriction_id}",
                path_params={
                    "restriction_id": encode_path_param(
                        "restriction_id", restriction_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )

    def get_data_dock_security_settings_handler(
        self,
        data_dock_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DataDockSecuritySettingsResponse:
        """Get datadock security settings."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-docks/{data_dock_id}/security/settings",
                path_params={
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, DataDockSecuritySettingsResponse)

    def update_data_dock_security_settings_handler(
        self,
        data_dock_id: UUID,
        *,
        column_label_matching: bool | None | Unset = UNSET,
        contextual_restrictions_enabled: bool | None | Unset = UNSET,
        office_hours_override: str | None | Unset = UNSET,
        read_only_mode: bool | None | Unset = UNSET,
        rls_enabled_catalogs: list[str] | None | Unset = UNSET,
        rls_enabled_schemas: list[str] | None | Unset = UNSET,
        rls_enabled_tables: list[str] | None | Unset = UNSET,
        rls_label_column: str | None | Unset = UNSET,
        sensitivity_enforcement: bool | None | Unset = UNSET,
        table_label_matching: bool | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DataDockSecuritySettingsResponse:
        """Update datadock security settings.

        :param office_hours_override: Office hours override: "inherit", "enabled", or "disabled" """
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/data-docks/{data_dock_id}/security/settings",
                path_params={
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateDataDockSecuritySettingsBody(
                        column_label_matching=column_label_matching,
                        contextual_restrictions_enabled=contextual_restrictions_enabled,
                        office_hours_override=office_hours_override,
                        read_only_mode=read_only_mode,
                        rls_enabled_catalogs=rls_enabled_catalogs,
                        rls_enabled_schemas=rls_enabled_schemas,
                        rls_enabled_tables=rls_enabled_tables,
                        rls_label_column=rls_label_column,
                        sensitivity_enforcement=sensitivity_enforcement,
                        table_label_matching=table_label_matching,
                    ),
                    UpdateDataDockSecuritySettingsBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, DataDockSecuritySettingsResponse)

    def list_org_context_providers(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ListContextProvidersResponse:
        """List context providers for an organization."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/context-providers",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, ListContextProvidersResponse)

    def create_org_context_provider(
        self,
        organization_id: UUID,
        *,
        config: t.Any,
        name: str,
        provider_type: str,
        enabled: bool | None | Unset = UNSET,
        sync_interval_seconds: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ContextProviderResponse:
        """Create a new context provider.

        :param config: Configuration JSON based on provider type
        :param provider_type: Provider type: "csv" or "http_api" """
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/orgs/{organization_id}/context-providers",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateContextProviderBody(
                        config=config,
                        enabled=enabled,
                        name=name,
                        provider_type=provider_type,
                        sync_interval_seconds=sync_interval_seconds,
                    ),
                    CreateContextProviderBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, ContextProviderResponse)

    def list_org_contextual_restrictions(
        self,
        organization_id: UUID,
        *,
        data_dock_id: UUID | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ListContextualRestrictionsResponse:
        """List contextual restrictions for an organization.

        :param data_dock_id: Filter by DataDock ID"""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/contextual-restrictions",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "data_dock_id": data_dock_id,
                    },
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, ListContextualRestrictionsResponse)

    def create_org_contextual_restriction(
        self,
        organization_id: UUID,
        *,
        data_selector: t.Any,
        name: str,
        user_requirement: t.Any,
        description: str | None | Unset = UNSET,
        enabled: bool | None | Unset = UNSET,
        priority: int | None | Unset = UNSET,
        data_dock_id: UUID | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ContextualRestrictionResponse:
        """Create a new contextual restriction.

        :param data_dock_id: DataDock ID (optional for org-level)"""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/orgs/{organization_id}/contextual-restrictions",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "data_dock_id": data_dock_id,
                    },
                ),
                json_body=to_json_value(
                    CreateContextualRestrictionBody(
                        data_selector=data_selector,
                        description=description,
                        enabled=enabled,
                        name=name,
                        priority=priority,
                        user_requirement=user_requirement,
                    ),
                    CreateContextualRestrictionBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, ContextualRestrictionResponse)

    def retrieve_effective(
        self,
        organization_id: UUID,
        data_dock_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EffectiveSecuritySettingsResponse:
        """Get effective security settings (org + datadock combined)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/data-docks/{data_dock_id}/security/effective",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, EffectiveSecuritySettingsResponse)

    def get_org_security_settings_handler(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrgSecuritySettingsResponse:
        """Get organization security settings."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/security/settings",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, OrgSecuritySettingsResponse)

    def update_org_security_settings_handler(
        self,
        organization_id: UUID,
        *,
        office_hours_enabled: bool | None | Unset = UNSET,
        office_hours_end_utc: str | None | Unset = UNSET,
        office_hours_start_utc: str | None | Unset = UNSET,
        zero_trust_mode: bool | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrgSecuritySettingsResponse:
        """Update organization security settings."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/orgs/{organization_id}/security/settings",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateOrgSecuritySettingsBody(
                        office_hours_enabled=office_hours_enabled,
                        office_hours_end_utc=office_hours_end_utc,
                        office_hours_start_utc=office_hours_start_utc,
                        zero_trust_mode=zero_trust_mode,
                    ),
                    UpdateOrgSecuritySettingsBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, OrgSecuritySettingsResponse)

    def retrieve_org_user_context(
        self,
        organization_id: UUID,
        user_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> UserContextResponse:
        """Get aggregated user context."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/users/{user_id}/context",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "user_id": user_id,
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, UserContextResponse)


class SecurityWithRawResponse:
    """The methods of :class:`Security`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Security) -> None:
        self.retrieve_context_provider = to_raw_response_wrapper(
            resource.retrieve_context_provider
        )
        self.update_context_provider = to_raw_response_wrapper(
            resource.update_context_provider
        )
        self.delete_context_provider = to_raw_response_wrapper(
            resource.delete_context_provider
        )
        self.sync_context_provider = to_raw_response_wrapper(
            resource.sync_context_provider
        )
        self.retrieve_contextual_restriction = to_raw_response_wrapper(
            resource.retrieve_contextual_restriction
        )
        self.update_contextual_restriction = to_raw_response_wrapper(
            resource.update_contextual_restriction
        )
        self.delete_contextual_restriction = to_raw_response_wrapper(
            resource.delete_contextual_restriction
        )
        self.get_data_dock_security_settings_handler = to_raw_response_wrapper(
            resource.get_data_dock_security_settings_handler
        )
        self.update_data_dock_security_settings_handler = to_raw_response_wrapper(
            resource.update_data_dock_security_settings_handler
        )
        self.list_org_context_providers = to_raw_response_wrapper(
            resource.list_org_context_providers
        )
        self.create_org_context_provider = to_raw_response_wrapper(
            resource.create_org_context_provider
        )
        self.list_org_contextual_restrictions = to_raw_response_wrapper(
            resource.list_org_contextual_restrictions
        )
        self.create_org_contextual_restriction = to_raw_response_wrapper(
            resource.create_org_contextual_restriction
        )
        self.retrieve_effective = to_raw_response_wrapper(resource.retrieve_effective)
        self.get_org_security_settings_handler = to_raw_response_wrapper(
            resource.get_org_security_settings_handler
        )
        self.update_org_security_settings_handler = to_raw_response_wrapper(
            resource.update_org_security_settings_handler
        )
        self.retrieve_org_user_context = to_raw_response_wrapper(
            resource.retrieve_org_user_context
        )
