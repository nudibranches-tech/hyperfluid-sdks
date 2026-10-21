# this file is @generated
"""Security settings API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    DataAccessBaseline,
    DataAccessBaselineLiteral,
    DataDockSecuritySettingsResponse,
    OrgSecuritySettingsResponse,
    UpdateDataDockSecuritySettingsBody,
    UpdateOrgSecuritySettingsBody,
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
)


class AsyncSecuritySettings(ApiBaseAsync):
    """Security settings API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncSecuritySettingsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncSecuritySettingsWithRawResponse(self)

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
        data_access_baseline: DataAccessBaseline
        | DataAccessBaselineLiteral
        | None
        | Unset = UNSET,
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
                        data_access_baseline=t.cast(
                            "DataAccessBaseline | None | Unset", data_access_baseline
                        ),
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


class AsyncSecuritySettingsWithRawResponse:
    """The methods of :class:`AsyncSecuritySettings`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncSecuritySettings) -> None:
        self.get_data_dock_security_settings_handler = async_to_raw_response_wrapper(
            resource.get_data_dock_security_settings_handler
        )
        self.update_data_dock_security_settings_handler = async_to_raw_response_wrapper(
            resource.update_data_dock_security_settings_handler
        )
        self.get_org_security_settings_handler = async_to_raw_response_wrapper(
            resource.get_org_security_settings_handler
        )
        self.update_org_security_settings_handler = async_to_raw_response_wrapper(
            resource.update_org_security_settings_handler
        )


class SecuritySettings(ApiBaseSync):
    """Security settings API."""

    @property
    def with_raw_response(self) -> SecuritySettingsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return SecuritySettingsWithRawResponse(self)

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
        data_access_baseline: DataAccessBaseline
        | DataAccessBaselineLiteral
        | None
        | Unset = UNSET,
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
                        data_access_baseline=t.cast(
                            "DataAccessBaseline | None | Unset", data_access_baseline
                        ),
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


class SecuritySettingsWithRawResponse:
    """The methods of :class:`SecuritySettings`, returning an :class:`APIResponse`."""

    def __init__(self, resource: SecuritySettings) -> None:
        self.get_data_dock_security_settings_handler = to_raw_response_wrapper(
            resource.get_data_dock_security_settings_handler
        )
        self.update_data_dock_security_settings_handler = to_raw_response_wrapper(
            resource.update_data_dock_security_settings_handler
        )
        self.get_org_security_settings_handler = to_raw_response_wrapper(
            resource.get_org_security_settings_handler
        )
        self.update_org_security_settings_handler = to_raw_response_wrapper(
            resource.update_org_security_settings_handler
        )
