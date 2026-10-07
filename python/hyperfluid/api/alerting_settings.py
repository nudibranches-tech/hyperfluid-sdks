# this file is @generated
"""Alerting settings API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AlertEventDto,
    ChannelBody,
    ChannelKind,
    ChannelKindLiteral,
    NotificationChannelDto,
    SetBindingsBody,
    SetThresholdsBody,
    SignalBindingsDto,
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
    serialize_query_params,
)


class AsyncAlertingSettings(ApiBaseAsync):
    """Alerting settings API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAlertingSettingsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAlertingSettingsWithRawResponse(self)

    async def list_organization_alerting_bindings(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[SignalBindingsDto]:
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

    async def update_organization_alerting_binding(
        self,
        organization_id: UUID,
        signal: str,
        *,
        channel_ids: list[UUID],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PUT /api/v1/organizations/{organization_id}/alerting/bindings/{signal}`.

        :param channel_ids: Channels that receive this signal. Empty = every enabled channel."""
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

    async def list_organization_alerting_channels(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[NotificationChannelDto]:
        """`GET /api/v1/organizations/{organization_id}/alerting/channels`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/alerting/channels",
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
        return decode_response(response, list[NotificationChannelDto])

    async def create_organization_alerting_channel(
        self,
        organization_id: UUID,
        *,
        kind: ChannelKind | ChannelKindLiteral,
        name: str,
        enabled: bool | None = None,
        recipients: list[str] | None = None,
        url: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> NotificationChannelDto:
        """`POST /api/v1/organizations/{organization_id}/alerting/channels`.

        :param url: Webhook kinds only, rejected for email. Required on create; on update, omitting it keeps the stored URL — reads never return it in full, so a caller cannot echo it back."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/alerting/channels",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    ChannelBody(
                        enabled=enabled,
                        kind=t.cast("ChannelKind", kind),
                        name=name,
                        recipients=recipients,
                        url=url,
                    ),
                    ChannelBody,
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
        return decode_response(response, NotificationChannelDto)

    async def update_organization_alerting_channel(
        self,
        organization_id: UUID,
        channel_id: UUID,
        *,
        kind: ChannelKind | ChannelKindLiteral,
        name: str,
        enabled: bool | None = None,
        recipients: list[str] | None = None,
        url: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> NotificationChannelDto:
        """`PUT /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}`.

        :param url: Webhook kinds only, rejected for email. Required on create; on update, omitting it keeps the stored URL — reads never return it in full, so a caller cannot echo it back."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/alerting/channels/{channel_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "channel_id": encode_path_param(
                        "channel_id", channel_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    ChannelBody(
                        enabled=enabled,
                        kind=t.cast("ChannelKind", kind),
                        name=name,
                        recipients=recipients,
                        url=url,
                    ),
                    ChannelBody,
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
        return decode_response(response, NotificationChannelDto)

    async def delete_organization_alerting_channel(
        self,
        organization_id: UUID,
        channel_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/alerting/channels/{channel_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "channel_id": encode_path_param(
                        "channel_id", channel_id, "simple", False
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

    async def test_organization_alerting_channel(
        self,
        organization_id: UUID,
        channel_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}/test`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/alerting/channels/{channel_id}/test",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "channel_id": encode_path_param(
                        "channel_id", channel_id, "simple", False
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

    async def list_organization_alerting_events(
        self,
        organization_id: UUID,
        *,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[AlertEventDto]:
        """`GET /api/v1/organizations/{organization_id}/alerting/events`."""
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

    async def list_organization_alerting_thresholds(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[SignalThresholdsDto]:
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

    async def update_organization_alerting_threshold(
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

    async def delete_organization_alerting_threshold(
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


class AsyncAlertingSettingsWithRawResponse:
    """The methods of :class:`AsyncAlertingSettings`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAlertingSettings) -> None:
        self.list_organization_alerting_bindings = async_to_raw_response_wrapper(
            resource.list_organization_alerting_bindings
        )
        self.update_organization_alerting_binding = async_to_raw_response_wrapper(
            resource.update_organization_alerting_binding
        )
        self.list_organization_alerting_channels = async_to_raw_response_wrapper(
            resource.list_organization_alerting_channels
        )
        self.create_organization_alerting_channel = async_to_raw_response_wrapper(
            resource.create_organization_alerting_channel
        )
        self.update_organization_alerting_channel = async_to_raw_response_wrapper(
            resource.update_organization_alerting_channel
        )
        self.delete_organization_alerting_channel = async_to_raw_response_wrapper(
            resource.delete_organization_alerting_channel
        )
        self.test_organization_alerting_channel = async_to_raw_response_wrapper(
            resource.test_organization_alerting_channel
        )
        self.list_organization_alerting_events = async_to_raw_response_wrapper(
            resource.list_organization_alerting_events
        )
        self.list_organization_alerting_thresholds = async_to_raw_response_wrapper(
            resource.list_organization_alerting_thresholds
        )
        self.update_organization_alerting_threshold = async_to_raw_response_wrapper(
            resource.update_organization_alerting_threshold
        )
        self.delete_organization_alerting_threshold = async_to_raw_response_wrapper(
            resource.delete_organization_alerting_threshold
        )


class AlertingSettings(ApiBaseSync):
    """Alerting settings API."""

    @property
    def with_raw_response(self) -> AlertingSettingsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AlertingSettingsWithRawResponse(self)

    def list_organization_alerting_bindings(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[SignalBindingsDto]:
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

    def update_organization_alerting_binding(
        self,
        organization_id: UUID,
        signal: str,
        *,
        channel_ids: list[UUID],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PUT /api/v1/organizations/{organization_id}/alerting/bindings/{signal}`.

        :param channel_ids: Channels that receive this signal. Empty = every enabled channel."""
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

    def list_organization_alerting_channels(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[NotificationChannelDto]:
        """`GET /api/v1/organizations/{organization_id}/alerting/channels`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/alerting/channels",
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
        return decode_response(response, list[NotificationChannelDto])

    def create_organization_alerting_channel(
        self,
        organization_id: UUID,
        *,
        kind: ChannelKind | ChannelKindLiteral,
        name: str,
        enabled: bool | None = None,
        recipients: list[str] | None = None,
        url: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> NotificationChannelDto:
        """`POST /api/v1/organizations/{organization_id}/alerting/channels`.

        :param url: Webhook kinds only, rejected for email. Required on create; on update, omitting it keeps the stored URL — reads never return it in full, so a caller cannot echo it back."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/alerting/channels",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    ChannelBody(
                        enabled=enabled,
                        kind=t.cast("ChannelKind", kind),
                        name=name,
                        recipients=recipients,
                        url=url,
                    ),
                    ChannelBody,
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
        return decode_response(response, NotificationChannelDto)

    def update_organization_alerting_channel(
        self,
        organization_id: UUID,
        channel_id: UUID,
        *,
        kind: ChannelKind | ChannelKindLiteral,
        name: str,
        enabled: bool | None = None,
        recipients: list[str] | None = None,
        url: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> NotificationChannelDto:
        """`PUT /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}`.

        :param url: Webhook kinds only, rejected for email. Required on create; on update, omitting it keeps the stored URL — reads never return it in full, so a caller cannot echo it back."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/alerting/channels/{channel_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "channel_id": encode_path_param(
                        "channel_id", channel_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    ChannelBody(
                        enabled=enabled,
                        kind=t.cast("ChannelKind", kind),
                        name=name,
                        recipients=recipients,
                        url=url,
                    ),
                    ChannelBody,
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
        return decode_response(response, NotificationChannelDto)

    def delete_organization_alerting_channel(
        self,
        organization_id: UUID,
        channel_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/alerting/channels/{channel_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "channel_id": encode_path_param(
                        "channel_id", channel_id, "simple", False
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

    def test_organization_alerting_channel(
        self,
        organization_id: UUID,
        channel_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}/test`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/alerting/channels/{channel_id}/test",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "channel_id": encode_path_param(
                        "channel_id", channel_id, "simple", False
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

    def list_organization_alerting_events(
        self,
        organization_id: UUID,
        *,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[AlertEventDto]:
        """`GET /api/v1/organizations/{organization_id}/alerting/events`."""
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

    def list_organization_alerting_thresholds(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[SignalThresholdsDto]:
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

    def update_organization_alerting_threshold(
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

    def delete_organization_alerting_threshold(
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


class AlertingSettingsWithRawResponse:
    """The methods of :class:`AlertingSettings`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AlertingSettings) -> None:
        self.list_organization_alerting_bindings = to_raw_response_wrapper(
            resource.list_organization_alerting_bindings
        )
        self.update_organization_alerting_binding = to_raw_response_wrapper(
            resource.update_organization_alerting_binding
        )
        self.list_organization_alerting_channels = to_raw_response_wrapper(
            resource.list_organization_alerting_channels
        )
        self.create_organization_alerting_channel = to_raw_response_wrapper(
            resource.create_organization_alerting_channel
        )
        self.update_organization_alerting_channel = to_raw_response_wrapper(
            resource.update_organization_alerting_channel
        )
        self.delete_organization_alerting_channel = to_raw_response_wrapper(
            resource.delete_organization_alerting_channel
        )
        self.test_organization_alerting_channel = to_raw_response_wrapper(
            resource.test_organization_alerting_channel
        )
        self.list_organization_alerting_events = to_raw_response_wrapper(
            resource.list_organization_alerting_events
        )
        self.list_organization_alerting_thresholds = to_raw_response_wrapper(
            resource.list_organization_alerting_thresholds
        )
        self.update_organization_alerting_threshold = to_raw_response_wrapper(
            resource.update_organization_alerting_threshold
        )
        self.delete_organization_alerting_threshold = to_raw_response_wrapper(
            resource.delete_organization_alerting_threshold
        )
