# this file is @generated
"""Ai agents channels matrix API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AiAgentChannelsResponse,
    AiAgentMatrixChannelConfig,
    MatrixAutoJoinDto,
    MatrixAutoJoinDtoLiteral,
    MatrixPresetDto,
    MatrixPresetDtoLiteral,
    MatrixUnencryptedRoomsDto,
    MatrixUnencryptedRoomsDtoLiteral,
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


class AsyncAiAgentsChannelsMatrix(ApiBaseAsync):
    """Ai agents channels matrix API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAiAgentsChannelsMatrixWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAiAgentsChannelsMatrixWithRawResponse(self)

    async def update(
        self,
        organization_id: UUID,
        id: UUID,
        *,
        allow_external_inference: bool | None | Unset = UNSET,
        allowed_rooms: list[str] | None = None,
        allowed_users: list[str] | None = None,
        auto_join: MatrixAutoJoinDto | MatrixAutoJoinDtoLiteral | None | Unset = UNSET,
        direct_messages: bool | None | Unset = UNSET,
        extra_auth_hosts: list[str] | None = None,
        homeserver_url: str | None | Unset = UNSET,
        password_secret_id: UUID | None | Unset = UNSET,
        preset: MatrixPresetDto | MatrixPresetDtoLiteral | None | Unset = UNSET,
        recovery_key_secret_id: UUID | None | Unset = UNSET,
        unencrypted_rooms: MatrixUnencryptedRoomsDto
        | MatrixUnencryptedRoomsDtoLiteral
        | None
        | Unset = UNSET,
        user_id: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiAgentChannelsResponse:
        """`PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix`.

        :param allow_external_inference: Lets a Tchap bot hand decrypted messages to a model outside the cluster.
        :param allowed_rooms: Room ids (`!opaque:server.name`) the bot answers in.
        :param allowed_users: MXID globs (`*`, `?`) of the people the bot answers.
        :param direct_messages: Answer direct messages; needs a non-empty `allowed_users`. Absent: `true` with an `allowed_users`, else off.
        :param extra_auth_hosts: Extra MAS hosts, for the gateway's `.well-known` check.
        :param homeserver_url: Client-server API base URL, `https://`. Required with `generic`; refused with `tchap`, whose homeserver is `https://matrix.<server name>` of the MXID, a server under `tchap.gouv.fr`.
        :param password_secret_id: Id of a `plaintext` Passe Partout secret of this organization holding the bot's password. Required. Used only while the bot has no device.
        :param recovery_key_secret_id: Id of a `plaintext` secret holding the recovery key Tchap web showed at account setup. Required. Used only while the bot has no device.
        :param user_id: The bot's MXID (`@localpart:server.name`). Required."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "id": encode_path_param("id", id, "simple", False),
                },
                json_body=to_json_value(
                    with_nulls(
                        AiAgentMatrixChannelConfig(
                            allow_external_inference=None
                            if isinstance(allow_external_inference, Unset)
                            else allow_external_inference,
                            allowed_rooms=allowed_rooms,
                            allowed_users=allowed_users,
                            auto_join=t.cast(
                                "MatrixAutoJoinDto | None",
                                None if isinstance(auto_join, Unset) else auto_join,
                            ),
                            direct_messages=None
                            if isinstance(direct_messages, Unset)
                            else direct_messages,
                            extra_auth_hosts=extra_auth_hosts,
                            homeserver_url=None
                            if isinstance(homeserver_url, Unset)
                            else homeserver_url,
                            password_secret_id=None
                            if isinstance(password_secret_id, Unset)
                            else password_secret_id,
                            preset=t.cast(
                                "MatrixPresetDto | None",
                                None if isinstance(preset, Unset) else preset,
                            ),
                            recovery_key_secret_id=None
                            if isinstance(recovery_key_secret_id, Unset)
                            else recovery_key_secret_id,
                            unencrypted_rooms=t.cast(
                                "MatrixUnencryptedRoomsDto | None",
                                None
                                if isinstance(unencrypted_rooms, Unset)
                                else unencrypted_rooms,
                            ),
                            user_id=None if isinstance(user_id, Unset) else user_id,
                        ),
                        allow_external_inference=allow_external_inference,
                        auto_join=auto_join,
                        direct_messages=direct_messages,
                        homeserver_url=homeserver_url,
                        password_secret_id=password_secret_id,
                        preset=preset,
                        recovery_key_secret_id=recovery_key_secret_id,
                        unencrypted_rooms=unencrypted_rooms,
                        user_id=user_id,
                    ),
                    AiAgentMatrixChannelConfig,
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
        """`DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix`."""
        response = await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix",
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

    async def relogin(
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
        """`POST /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix/relogin`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix/relogin",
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


class AsyncAiAgentsChannelsMatrixWithRawResponse:
    """The methods of :class:`AsyncAiAgentsChannelsMatrix`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAiAgentsChannelsMatrix) -> None:
        self.update = async_to_raw_response_wrapper(resource.update)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.relogin = async_to_raw_response_wrapper(resource.relogin)


class AiAgentsChannelsMatrix(ApiBaseSync):
    """Ai agents channels matrix API."""

    @property
    def with_raw_response(self) -> AiAgentsChannelsMatrixWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AiAgentsChannelsMatrixWithRawResponse(self)

    def update(
        self,
        organization_id: UUID,
        id: UUID,
        *,
        allow_external_inference: bool | None | Unset = UNSET,
        allowed_rooms: list[str] | None = None,
        allowed_users: list[str] | None = None,
        auto_join: MatrixAutoJoinDto | MatrixAutoJoinDtoLiteral | None | Unset = UNSET,
        direct_messages: bool | None | Unset = UNSET,
        extra_auth_hosts: list[str] | None = None,
        homeserver_url: str | None | Unset = UNSET,
        password_secret_id: UUID | None | Unset = UNSET,
        preset: MatrixPresetDto | MatrixPresetDtoLiteral | None | Unset = UNSET,
        recovery_key_secret_id: UUID | None | Unset = UNSET,
        unencrypted_rooms: MatrixUnencryptedRoomsDto
        | MatrixUnencryptedRoomsDtoLiteral
        | None
        | Unset = UNSET,
        user_id: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiAgentChannelsResponse:
        """`PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix`.

        :param allow_external_inference: Lets a Tchap bot hand decrypted messages to a model outside the cluster.
        :param allowed_rooms: Room ids (`!opaque:server.name`) the bot answers in.
        :param allowed_users: MXID globs (`*`, `?`) of the people the bot answers.
        :param direct_messages: Answer direct messages; needs a non-empty `allowed_users`. Absent: `true` with an `allowed_users`, else off.
        :param extra_auth_hosts: Extra MAS hosts, for the gateway's `.well-known` check.
        :param homeserver_url: Client-server API base URL, `https://`. Required with `generic`; refused with `tchap`, whose homeserver is `https://matrix.<server name>` of the MXID, a server under `tchap.gouv.fr`.
        :param password_secret_id: Id of a `plaintext` Passe Partout secret of this organization holding the bot's password. Required. Used only while the bot has no device.
        :param recovery_key_secret_id: Id of a `plaintext` secret holding the recovery key Tchap web showed at account setup. Required. Used only while the bot has no device.
        :param user_id: The bot's MXID (`@localpart:server.name`). Required."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "id": encode_path_param("id", id, "simple", False),
                },
                json_body=to_json_value(
                    with_nulls(
                        AiAgentMatrixChannelConfig(
                            allow_external_inference=None
                            if isinstance(allow_external_inference, Unset)
                            else allow_external_inference,
                            allowed_rooms=allowed_rooms,
                            allowed_users=allowed_users,
                            auto_join=t.cast(
                                "MatrixAutoJoinDto | None",
                                None if isinstance(auto_join, Unset) else auto_join,
                            ),
                            direct_messages=None
                            if isinstance(direct_messages, Unset)
                            else direct_messages,
                            extra_auth_hosts=extra_auth_hosts,
                            homeserver_url=None
                            if isinstance(homeserver_url, Unset)
                            else homeserver_url,
                            password_secret_id=None
                            if isinstance(password_secret_id, Unset)
                            else password_secret_id,
                            preset=t.cast(
                                "MatrixPresetDto | None",
                                None if isinstance(preset, Unset) else preset,
                            ),
                            recovery_key_secret_id=None
                            if isinstance(recovery_key_secret_id, Unset)
                            else recovery_key_secret_id,
                            unencrypted_rooms=t.cast(
                                "MatrixUnencryptedRoomsDto | None",
                                None
                                if isinstance(unencrypted_rooms, Unset)
                                else unencrypted_rooms,
                            ),
                            user_id=None if isinstance(user_id, Unset) else user_id,
                        ),
                        allow_external_inference=allow_external_inference,
                        auto_join=auto_join,
                        direct_messages=direct_messages,
                        homeserver_url=homeserver_url,
                        password_secret_id=password_secret_id,
                        preset=preset,
                        recovery_key_secret_id=recovery_key_secret_id,
                        unencrypted_rooms=unencrypted_rooms,
                        user_id=user_id,
                    ),
                    AiAgentMatrixChannelConfig,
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
        """`DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix`."""
        response = self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix",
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

    def relogin(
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
        """`POST /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix/relogin`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix/relogin",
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


class AiAgentsChannelsMatrixWithRawResponse:
    """The methods of :class:`AiAgentsChannelsMatrix`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AiAgentsChannelsMatrix) -> None:
        self.update = to_raw_response_wrapper(resource.update)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.relogin = to_raw_response_wrapper(resource.relogin)
