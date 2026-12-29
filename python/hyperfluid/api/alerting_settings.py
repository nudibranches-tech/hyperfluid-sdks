# this file is @generated
"""Alerting settings API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AlertEventDto,
)
from ..serialization import UNSET, Unset
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .alerting_settings_bindings import (
    AlertingSettingsBindings,
    AlertingSettingsBindingsWithRawResponse,
    AsyncAlertingSettingsBindings,
    AsyncAlertingSettingsBindingsWithRawResponse,
)
from .alerting_settings_channels import (
    AlertingSettingsChannels,
    AlertingSettingsChannelsWithRawResponse,
    AsyncAlertingSettingsChannels,
    AsyncAlertingSettingsChannelsWithRawResponse,
)
from .alerting_settings_thresholds import (
    AlertingSettingsThresholds,
    AlertingSettingsThresholdsWithRawResponse,
    AsyncAlertingSettingsThresholds,
    AsyncAlertingSettingsThresholdsWithRawResponse,
)
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
    serialize_query_params,
)


class AsyncAlertingSettings(ApiBaseAsync):
    """Alerting settings API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAlertingSettingsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAlertingSettingsWithRawResponse(self)

    @functools.cached_property
    def bindings(self) -> AsyncAlertingSettingsBindings:
        """The bindings API."""
        return AsyncAlertingSettingsBindings(self._cfg, self._httpx_client)

    @functools.cached_property
    def channels(self) -> AsyncAlertingSettingsChannels:
        """The channels API."""
        return AsyncAlertingSettingsChannels(self._cfg, self._httpx_client)

    @functools.cached_property
    def thresholds(self) -> AsyncAlertingSettingsThresholds:
        """The thresholds API."""
        return AsyncAlertingSettingsThresholds(self._cfg, self._httpx_client)

    async def list_organization_alerting_events(
        self,
        organization_id: UUID,
        *,
        limit: int | None = None,
        before: UUID | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[AlertEventDto]:
        """`GET /api/v1/organizations/{organization_id}/alerting/events`.

        :param limit: Page size, 50 by default and at most 500.
        :param before: Id of the last event of the previous page: returns the events older than it. Omit for the newest ones."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/alerting/events",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "limit": limit,
                        "before": before,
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
        return decode_response(response, list[AlertEventDto])


class AsyncAlertingSettingsWithRawResponse:
    """The methods of :class:`AsyncAlertingSettings`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAlertingSettings) -> None:
        self._resource = resource
        self.list_organization_alerting_events = async_to_raw_response_wrapper(
            resource.list_organization_alerting_events
        )

    @property
    def bindings(self) -> AsyncAlertingSettingsBindingsWithRawResponse:
        """The bindings API."""
        return AsyncAlertingSettingsBindingsWithRawResponse(self._resource.bindings)

    @property
    def channels(self) -> AsyncAlertingSettingsChannelsWithRawResponse:
        """The channels API."""
        return AsyncAlertingSettingsChannelsWithRawResponse(self._resource.channels)

    @property
    def thresholds(self) -> AsyncAlertingSettingsThresholdsWithRawResponse:
        """The thresholds API."""
        return AsyncAlertingSettingsThresholdsWithRawResponse(self._resource.thresholds)


class AlertingSettings(ApiBaseSync):
    """Alerting settings API."""

    @property
    def with_raw_response(self) -> AlertingSettingsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AlertingSettingsWithRawResponse(self)

    @functools.cached_property
    def bindings(self) -> AlertingSettingsBindings:
        """The bindings API."""
        return AlertingSettingsBindings(self._cfg, self._httpx_client)

    @functools.cached_property
    def channels(self) -> AlertingSettingsChannels:
        """The channels API."""
        return AlertingSettingsChannels(self._cfg, self._httpx_client)

    @functools.cached_property
    def thresholds(self) -> AlertingSettingsThresholds:
        """The thresholds API."""
        return AlertingSettingsThresholds(self._cfg, self._httpx_client)

    def list_organization_alerting_events(
        self,
        organization_id: UUID,
        *,
        limit: int | None = None,
        before: UUID | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[AlertEventDto]:
        """`GET /api/v1/organizations/{organization_id}/alerting/events`.

        :param limit: Page size, 50 by default and at most 500.
        :param before: Id of the last event of the previous page: returns the events older than it. Omit for the newest ones."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/alerting/events",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "limit": limit,
                        "before": before,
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
        return decode_response(response, list[AlertEventDto])


class AlertingSettingsWithRawResponse:
    """The methods of :class:`AlertingSettings`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AlertingSettings) -> None:
        self._resource = resource
        self.list_organization_alerting_events = to_raw_response_wrapper(
            resource.list_organization_alerting_events
        )

    @property
    def bindings(self) -> AlertingSettingsBindingsWithRawResponse:
        """The bindings API."""
        return AlertingSettingsBindingsWithRawResponse(self._resource.bindings)

    @property
    def channels(self) -> AlertingSettingsChannelsWithRawResponse:
        """The channels API."""
        return AlertingSettingsChannelsWithRawResponse(self._resource.channels)

    @property
    def thresholds(self) -> AlertingSettingsThresholdsWithRawResponse:
        """The thresholds API."""
        return AlertingSettingsThresholdsWithRawResponse(self._resource.thresholds)
