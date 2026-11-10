# this file is @generated
"""Alerting settings thresholds API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    SetThresholdsBody,
    SignalThresholdsDto,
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

if t.TYPE_CHECKING:
    pass


class AsyncAlertingSettingsThresholds(ApiBaseAsync):
    """Alerting settings thresholds API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAlertingSettingsThresholdsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAlertingSettingsThresholdsWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[SignalThresholdsDto]:
        """`GET /api/v1/organizations/{organization_id}/alerting/thresholds`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/alerting/thresholds",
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
        return decode_response(response, list[SignalThresholdsDto])

    async def update(
        self,
        organization_id: UUID,
        signal: str,
        *,
        critical_pct: int,
        warning_pct: int,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SignalThresholdsDto:
        """`PUT /api/v1/organizations/{organization_id}/alerting/thresholds/{signal}`."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/alerting/thresholds/{signal}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "signal": signal,
                },
                json_body=to_json_value(
                    SetThresholdsBody(
                        critical_pct=critical_pct,
                        warning_pct=warning_pct,
                    ),
                    SetThresholdsBody,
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
        return decode_response(response, SignalThresholdsDto)

    async def delete(
        self,
        organization_id: UUID,
        signal: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SignalThresholdsDto:
        """`DELETE /api/v1/organizations/{organization_id}/alerting/thresholds/{signal}`."""
        response = await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/alerting/thresholds/{signal}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "signal": signal,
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
        return decode_response(response, SignalThresholdsDto)


class AsyncAlertingSettingsThresholdsWithRawResponse:
    """The methods of :class:`AsyncAlertingSettingsThresholds`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAlertingSettingsThresholds) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.delete = async_to_raw_response_wrapper(resource.delete)


class AlertingSettingsThresholds(ApiBaseSync):
    """Alerting settings thresholds API."""

    @property
    def with_raw_response(self) -> AlertingSettingsThresholdsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AlertingSettingsThresholdsWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[SignalThresholdsDto]:
        """`GET /api/v1/organizations/{organization_id}/alerting/thresholds`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/alerting/thresholds",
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
        return decode_response(response, list[SignalThresholdsDto])

    def update(
        self,
        organization_id: UUID,
        signal: str,
        *,
        critical_pct: int,
        warning_pct: int,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SignalThresholdsDto:
        """`PUT /api/v1/organizations/{organization_id}/alerting/thresholds/{signal}`."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/alerting/thresholds/{signal}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "signal": signal,
                },
                json_body=to_json_value(
                    SetThresholdsBody(
                        critical_pct=critical_pct,
                        warning_pct=warning_pct,
                    ),
                    SetThresholdsBody,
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
        return decode_response(response, SignalThresholdsDto)

    def delete(
        self,
        organization_id: UUID,
        signal: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SignalThresholdsDto:
        """`DELETE /api/v1/organizations/{organization_id}/alerting/thresholds/{signal}`."""
        response = self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/alerting/thresholds/{signal}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "signal": signal,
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
        return decode_response(response, SignalThresholdsDto)


class AlertingSettingsThresholdsWithRawResponse:
    """The methods of :class:`AlertingSettingsThresholds`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AlertingSettingsThresholds) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.update = to_raw_response_wrapper(resource.update)
        self.delete = to_raw_response_wrapper(resource.delete)
