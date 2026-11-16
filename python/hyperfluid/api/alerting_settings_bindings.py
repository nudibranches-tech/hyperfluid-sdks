# this file is @generated
"""Alerting settings bindings API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    SetBindingsBody,
    SignalBindingsDto,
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


class AsyncAlertingSettingsBindings(ApiBaseAsync):
    """Alerting settings bindings API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAlertingSettingsBindingsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAlertingSettingsBindingsWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[SignalBindingsDto]:
        """`GET /api/v1/organizations/{organization_id}/alerting/bindings`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/alerting/bindings",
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
        return decode_response(response, list[SignalBindingsDto])

    async def update(
        self,
        organization_id: UUID,
        signal: str,
        *,
        channel_ids: builtins.list[UUID],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PUT /api/v1/organizations/{organization_id}/alerting/bindings/{signal}`.

        :param channel_ids: Channels that receive this signal. Empty = every enabled channel. An alert rule that names its own channels ignores these."""
        await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/alerting/bindings/{signal}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "signal": signal,
                },
                json_body=to_json_value(
                    SetBindingsBody(
                        channel_ids=channel_ids,
                    ),
                    SetBindingsBody,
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


class AsyncAlertingSettingsBindingsWithRawResponse:
    """The methods of :class:`AsyncAlertingSettingsBindings`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAlertingSettingsBindings) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.update = async_to_raw_response_wrapper(resource.update)


class AlertingSettingsBindings(ApiBaseSync):
    """Alerting settings bindings API."""

    @property
    def with_raw_response(self) -> AlertingSettingsBindingsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AlertingSettingsBindingsWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[SignalBindingsDto]:
        """`GET /api/v1/organizations/{organization_id}/alerting/bindings`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/alerting/bindings",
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
        return decode_response(response, list[SignalBindingsDto])

    def update(
        self,
        organization_id: UUID,
        signal: str,
        *,
        channel_ids: builtins.list[UUID],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PUT /api/v1/organizations/{organization_id}/alerting/bindings/{signal}`.

        :param channel_ids: Channels that receive this signal. Empty = every enabled channel. An alert rule that names its own channels ignores these."""
        self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/alerting/bindings/{signal}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "signal": signal,
                },
                json_body=to_json_value(
                    SetBindingsBody(
                        channel_ids=channel_ids,
                    ),
                    SetBindingsBody,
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


class AlertingSettingsBindingsWithRawResponse:
    """The methods of :class:`AlertingSettingsBindings`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AlertingSettingsBindings) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.update = to_raw_response_wrapper(resource.update)
