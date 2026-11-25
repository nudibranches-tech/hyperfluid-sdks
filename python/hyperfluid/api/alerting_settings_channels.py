# this file is @generated
"""Alerting settings channels API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    ChannelBody,
    ChannelKind,
    ChannelKindLiteral,
    MatrixChannelBody,
    NotificationChannelDto,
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
    from ..models import (
        MatrixChannelBodyParam,
    )


class AsyncAlertingSettingsChannels(ApiBaseAsync):
    """Alerting settings channels API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAlertingSettingsChannelsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAlertingSettingsChannelsWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[NotificationChannelDto]:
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

    async def create(
        self,
        organization_id: UUID,
        *,
        kind: ChannelKind | ChannelKindLiteral,
        name: str,
        enabled: bool | None = None,
        matrix: MatrixChannelBody | MatrixChannelBodyParam | None | Unset = UNSET,
        recipients: builtins.list[str] | None = None,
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
                        kind=kind,
                        matrix=matrix,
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

    async def update(
        self,
        organization_id: UUID,
        channel_id: UUID,
        *,
        kind: ChannelKind | ChannelKindLiteral,
        name: str,
        enabled: bool | None = None,
        matrix: MatrixChannelBody | MatrixChannelBodyParam | None | Unset = UNSET,
        recipients: builtins.list[str] | None = None,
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
                        kind=kind,
                        matrix=matrix,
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

    async def delete(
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

    async def test(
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


class AsyncAlertingSettingsChannelsWithRawResponse:
    """The methods of :class:`AsyncAlertingSettingsChannels`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAlertingSettingsChannels) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.test = async_to_raw_response_wrapper(resource.test)


class AlertingSettingsChannels(ApiBaseSync):
    """Alerting settings channels API."""

    @property
    def with_raw_response(self) -> AlertingSettingsChannelsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AlertingSettingsChannelsWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[NotificationChannelDto]:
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

    def create(
        self,
        organization_id: UUID,
        *,
        kind: ChannelKind | ChannelKindLiteral,
        name: str,
        enabled: bool | None = None,
        matrix: MatrixChannelBody | MatrixChannelBodyParam | None | Unset = UNSET,
        recipients: builtins.list[str] | None = None,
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
                        kind=kind,
                        matrix=matrix,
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

    def update(
        self,
        organization_id: UUID,
        channel_id: UUID,
        *,
        kind: ChannelKind | ChannelKindLiteral,
        name: str,
        enabled: bool | None = None,
        matrix: MatrixChannelBody | MatrixChannelBodyParam | None | Unset = UNSET,
        recipients: builtins.list[str] | None = None,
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
                        kind=kind,
                        matrix=matrix,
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

    def delete(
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

    def test(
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


class AlertingSettingsChannelsWithRawResponse:
    """The methods of :class:`AlertingSettingsChannels`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AlertingSettingsChannels) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.update = to_raw_response_wrapper(resource.update)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.test = to_raw_response_wrapper(resource.test)
