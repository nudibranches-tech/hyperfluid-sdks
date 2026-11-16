# this file is @generated
"""Ai agents channels API."""

from __future__ import annotations

import builtins
import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AiAgentChannelsResponse,
    AiAgentDiscordChannelConfig,
)
from ..serialization import UNSET, Unset, to_json_value, with_nulls
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .ai_agents_channels_matrix import (
    AiAgentsChannelsMatrix,
    AiAgentsChannelsMatrixWithRawResponse,
    AsyncAiAgentsChannelsMatrix,
    AsyncAiAgentsChannelsMatrixWithRawResponse,
)
from .ai_agents_channels_slack import (
    AiAgentsChannelsSlack,
    AiAgentsChannelsSlackWithRawResponse,
    AsyncAiAgentsChannelsSlack,
    AsyncAiAgentsChannelsSlackWithRawResponse,
)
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


class AsyncAiAgentsChannels(ApiBaseAsync):
    """Ai agents channels API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAiAgentsChannelsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAiAgentsChannelsWithRawResponse(self)

    @functools.cached_property
    def matrix(self) -> AsyncAiAgentsChannelsMatrix:
        """The matrix API."""
        return AsyncAiAgentsChannelsMatrix(self._cfg, self._httpx_client)

    @functools.cached_property
    def slack(self) -> AsyncAiAgentsChannelsSlack:
        """The slack API."""
        return AsyncAiAgentsChannelsSlack(self._cfg, self._httpx_client)

    async def list(
        self,
        organization_id: UUID,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiAgentChannelsResponse:
        """`GET /api/v1/organizations/{organization_id}/ai-agents/{id}/channels`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/channels",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "id": encode_path_param("id", id, "simple", False),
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
        return decode_response(response, AiAgentChannelsResponse)

    async def update_discord(
        self,
        organization_id: UUID,
        id: UUID,
        *,
        allowed_channels: builtins.list[str] | None = None,
        allowed_guilds: builtins.list[str] | None = None,
        allowed_users: builtins.list[str] | None = None,
        bot_token_secret_id: UUID | None | Unset = UNSET,
        direct_messages: bool | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiAgentChannelsResponse:
        """`PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/discord`.

        :param allowed_channels: Channel ids the bot answers in; a thread counts when its parent is listed.
        :param allowed_guilds: Guild (server) ids, digits. Required and non-empty: the bot leaves every other server.
        :param allowed_users: User ids the bot answers.
        :param bot_token_secret_id: Id of a `plaintext` secret holding the bot token. Required.
        :param direct_messages: Answer direct messages; takes effect only with `allowed_users`. Absent: off."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/channels/discord",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "id": encode_path_param("id", id, "simple", False),
                },
                json_body=to_json_value(
                    with_nulls(
                        AiAgentDiscordChannelConfig(
                            allowed_channels=allowed_channels,
                            allowed_guilds=allowed_guilds,
                            allowed_users=allowed_users,
                            bot_token_secret_id=None
                            if isinstance(bot_token_secret_id, Unset)
                            else bot_token_secret_id,
                            direct_messages=None
                            if isinstance(direct_messages, Unset)
                            else direct_messages,
                        ),
                        bot_token_secret_id=bot_token_secret_id,
                        direct_messages=direct_messages,
                    ),
                    AiAgentDiscordChannelConfig,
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
        return decode_response(response, AiAgentChannelsResponse)

    async def delete_discord(
        self,
        organization_id: UUID,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiAgentChannelsResponse:
        """`DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/discord`."""
        response = await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/channels/discord",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "id": encode_path_param("id", id, "simple", False),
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
        return decode_response(response, AiAgentChannelsResponse)


class AsyncAiAgentsChannelsWithRawResponse:
    """The methods of :class:`AsyncAiAgentsChannels`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAiAgentsChannels) -> None:
        self._resource = resource
        self.list = async_to_raw_response_wrapper(resource.list)
        self.update_discord = async_to_raw_response_wrapper(resource.update_discord)
        self.delete_discord = async_to_raw_response_wrapper(resource.delete_discord)

    @property
    def matrix(self) -> AsyncAiAgentsChannelsMatrixWithRawResponse:
        """The matrix API."""
        return AsyncAiAgentsChannelsMatrixWithRawResponse(self._resource.matrix)

    @property
    def slack(self) -> AsyncAiAgentsChannelsSlackWithRawResponse:
        """The slack API."""
        return AsyncAiAgentsChannelsSlackWithRawResponse(self._resource.slack)


class AiAgentsChannels(ApiBaseSync):
    """Ai agents channels API."""

    @property
    def with_raw_response(self) -> AiAgentsChannelsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AiAgentsChannelsWithRawResponse(self)

    @functools.cached_property
    def matrix(self) -> AiAgentsChannelsMatrix:
        """The matrix API."""
        return AiAgentsChannelsMatrix(self._cfg, self._httpx_client)

    @functools.cached_property
    def slack(self) -> AiAgentsChannelsSlack:
        """The slack API."""
        return AiAgentsChannelsSlack(self._cfg, self._httpx_client)

    def list(
        self,
        organization_id: UUID,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiAgentChannelsResponse:
        """`GET /api/v1/organizations/{organization_id}/ai-agents/{id}/channels`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/channels",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "id": encode_path_param("id", id, "simple", False),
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
        return decode_response(response, AiAgentChannelsResponse)

    def update_discord(
        self,
        organization_id: UUID,
        id: UUID,
        *,
        allowed_channels: builtins.list[str] | None = None,
        allowed_guilds: builtins.list[str] | None = None,
        allowed_users: builtins.list[str] | None = None,
        bot_token_secret_id: UUID | None | Unset = UNSET,
        direct_messages: bool | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiAgentChannelsResponse:
        """`PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/discord`.

        :param allowed_channels: Channel ids the bot answers in; a thread counts when its parent is listed.
        :param allowed_guilds: Guild (server) ids, digits. Required and non-empty: the bot leaves every other server.
        :param allowed_users: User ids the bot answers.
        :param bot_token_secret_id: Id of a `plaintext` secret holding the bot token. Required.
        :param direct_messages: Answer direct messages; takes effect only with `allowed_users`. Absent: off."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/channels/discord",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "id": encode_path_param("id", id, "simple", False),
                },
                json_body=to_json_value(
                    with_nulls(
                        AiAgentDiscordChannelConfig(
                            allowed_channels=allowed_channels,
                            allowed_guilds=allowed_guilds,
                            allowed_users=allowed_users,
                            bot_token_secret_id=None
                            if isinstance(bot_token_secret_id, Unset)
                            else bot_token_secret_id,
                            direct_messages=None
                            if isinstance(direct_messages, Unset)
                            else direct_messages,
                        ),
                        bot_token_secret_id=bot_token_secret_id,
                        direct_messages=direct_messages,
                    ),
                    AiAgentDiscordChannelConfig,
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
        return decode_response(response, AiAgentChannelsResponse)

    def delete_discord(
        self,
        organization_id: UUID,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiAgentChannelsResponse:
        """`DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/discord`."""
        response = self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/channels/discord",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "id": encode_path_param("id", id, "simple", False),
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
        return decode_response(response, AiAgentChannelsResponse)


class AiAgentsChannelsWithRawResponse:
    """The methods of :class:`AiAgentsChannels`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AiAgentsChannels) -> None:
        self._resource = resource
        self.list = to_raw_response_wrapper(resource.list)
        self.update_discord = to_raw_response_wrapper(resource.update_discord)
        self.delete_discord = to_raw_response_wrapper(resource.delete_discord)

    @property
    def matrix(self) -> AiAgentsChannelsMatrixWithRawResponse:
        """The matrix API."""
        return AiAgentsChannelsMatrixWithRawResponse(self._resource.matrix)

    @property
    def slack(self) -> AiAgentsChannelsSlackWithRawResponse:
        """The slack API."""
        return AiAgentsChannelsSlackWithRawResponse(self._resource.slack)
