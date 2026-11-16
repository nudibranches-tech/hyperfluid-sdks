# this file is @generated
"""Ai agents channels slack API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AiAgentChannelsResponse,
    AiAgentSlackChannelConfig,
    AiAgentSlackManifestResponse,
)
from ..serialization import UNSET, Unset, to_json_value, with_nulls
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


class AsyncAiAgentsChannelsSlack(ApiBaseAsync):
    """Ai agents channels slack API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAiAgentsChannelsSlackWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAiAgentsChannelsSlackWithRawResponse(self)

    async def update(
        self,
        organization_id: UUID,
        id: UUID,
        *,
        allowed_channels: list[str] | None = None,
        allowed_users: list[str] | None = None,
        app_token_secret_id: UUID | None | Unset = UNSET,
        bot_token_secret_id: UUID | None | Unset = UNSET,
        direct_messages: bool | None | Unset = UNSET,
        team_id: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiAgentChannelsResponse:
        """`PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/slack`.

        :param allowed_channels: Channel ids (`C…`, `G…`) the bot answers in.
        :param allowed_users: User ids (`U…`, `W…`) the bot answers.
        :param app_token_secret_id: Id of a `plaintext` secret holding the app-level token (`xapp-…`, scope `connections:write`). Required.
        :param bot_token_secret_id: Id of a `plaintext` secret holding the bot token (`xoxb-…`). Required.
        :param direct_messages: Answer direct messages; takes effect only with `allowed_users`. Absent: off.
        :param team_id: The workspace id (`T0123…`). Required: every other workspace is dropped."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/channels/slack",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "id": encode_path_param("id", id, "simple", False),
                },
                json_body=to_json_value(
                    with_nulls(
                        AiAgentSlackChannelConfig(
                            allowed_channels=allowed_channels,
                            allowed_users=allowed_users,
                            app_token_secret_id=None
                            if isinstance(app_token_secret_id, Unset)
                            else app_token_secret_id,
                            bot_token_secret_id=None
                            if isinstance(bot_token_secret_id, Unset)
                            else bot_token_secret_id,
                            direct_messages=None
                            if isinstance(direct_messages, Unset)
                            else direct_messages,
                            team_id=None if isinstance(team_id, Unset) else team_id,
                        ),
                        app_token_secret_id=app_token_secret_id,
                        bot_token_secret_id=bot_token_secret_id,
                        direct_messages=direct_messages,
                        team_id=team_id,
                    ),
                    AiAgentSlackChannelConfig,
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

    async def delete(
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
        """`DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/slack`."""
        response = await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/channels/slack",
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

    async def retrieve_manifest(
        self,
        organization_id: UUID,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiAgentSlackManifestResponse:
        """`GET /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/slack/manifest`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/channels/slack/manifest",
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
        return decode_response(response, AiAgentSlackManifestResponse)


class AsyncAiAgentsChannelsSlackWithRawResponse:
    """The methods of :class:`AsyncAiAgentsChannelsSlack`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAiAgentsChannelsSlack) -> None:
        self.update = async_to_raw_response_wrapper(resource.update)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.retrieve_manifest = async_to_raw_response_wrapper(
            resource.retrieve_manifest
        )


class AiAgentsChannelsSlack(ApiBaseSync):
    """Ai agents channels slack API."""

    @property
    def with_raw_response(self) -> AiAgentsChannelsSlackWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AiAgentsChannelsSlackWithRawResponse(self)

    def update(
        self,
        organization_id: UUID,
        id: UUID,
        *,
        allowed_channels: list[str] | None = None,
        allowed_users: list[str] | None = None,
        app_token_secret_id: UUID | None | Unset = UNSET,
        bot_token_secret_id: UUID | None | Unset = UNSET,
        direct_messages: bool | None | Unset = UNSET,
        team_id: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiAgentChannelsResponse:
        """`PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/slack`.

        :param allowed_channels: Channel ids (`C…`, `G…`) the bot answers in.
        :param allowed_users: User ids (`U…`, `W…`) the bot answers.
        :param app_token_secret_id: Id of a `plaintext` secret holding the app-level token (`xapp-…`, scope `connections:write`). Required.
        :param bot_token_secret_id: Id of a `plaintext` secret holding the bot token (`xoxb-…`). Required.
        :param direct_messages: Answer direct messages; takes effect only with `allowed_users`. Absent: off.
        :param team_id: The workspace id (`T0123…`). Required: every other workspace is dropped."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/channels/slack",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "id": encode_path_param("id", id, "simple", False),
                },
                json_body=to_json_value(
                    with_nulls(
                        AiAgentSlackChannelConfig(
                            allowed_channels=allowed_channels,
                            allowed_users=allowed_users,
                            app_token_secret_id=None
                            if isinstance(app_token_secret_id, Unset)
                            else app_token_secret_id,
                            bot_token_secret_id=None
                            if isinstance(bot_token_secret_id, Unset)
                            else bot_token_secret_id,
                            direct_messages=None
                            if isinstance(direct_messages, Unset)
                            else direct_messages,
                            team_id=None if isinstance(team_id, Unset) else team_id,
                        ),
                        app_token_secret_id=app_token_secret_id,
                        bot_token_secret_id=bot_token_secret_id,
                        direct_messages=direct_messages,
                        team_id=team_id,
                    ),
                    AiAgentSlackChannelConfig,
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

    def delete(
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
        """`DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/slack`."""
        response = self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/channels/slack",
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

    def retrieve_manifest(
        self,
        organization_id: UUID,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiAgentSlackManifestResponse:
        """`GET /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/slack/manifest`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/channels/slack/manifest",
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
        return decode_response(response, AiAgentSlackManifestResponse)


class AiAgentsChannelsSlackWithRawResponse:
    """The methods of :class:`AiAgentsChannelsSlack`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AiAgentsChannelsSlack) -> None:
        self.update = to_raw_response_wrapper(resource.update)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.retrieve_manifest = to_raw_response_wrapper(resource.retrieve_manifest)
