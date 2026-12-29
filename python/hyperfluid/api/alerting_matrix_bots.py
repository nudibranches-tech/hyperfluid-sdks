# this file is @generated
"""Alerting matrix bots API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    MatrixBotBody,
    MatrixBotDto,
    MatrixBotPreset,
    MatrixBotPresetLiteral,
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


class AsyncAlertingMatrixBots(ApiBaseAsync):
    """Alerting matrix bots API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAlertingMatrixBotsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAlertingMatrixBotsWithRawResponse(self)

    async def list_organization_alerting_matrix_bots(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[MatrixBotDto]:
        """`GET /api/v1/organizations/{organization_id}/alerting/matrix-bots`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/alerting/matrix-bots",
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
        return decode_response(response, list[MatrixBotDto])

    async def create_organization_alerting_matrix_bot(
        self,
        organization_id: UUID,
        *,
        name: str,
        password_secret_id: UUID,
        preset: MatrixBotPreset | MatrixBotPresetLiteral,
        recovery_key_secret_id: UUID,
        user_id: str,
        allow_unencrypted_rooms: bool | None = None,
        homeserver_url: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> MatrixBotDto:
        """`POST /api/v1/organizations/{organization_id}/alerting/matrix-bots`.

        :param allow_unencrypted_rooms: Whether the bot may post into a room that is not end-to-end encrypted. Off unless set.
        :param homeserver_url: Generic preset only (`https://…`); refused with Tchap, whose homeserver follows from the MXID.
        :param password_secret_id: Plaintext secret holding the bot account's password.
        :param recovery_key_secret_id: Plaintext secret holding the recovery key the account showed at setup.
        :param user_id: The bot's MXID, e.g. `@bot-alerts:agent.example.tchap.gouv.fr`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/alerting/matrix-bots",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    MatrixBotBody(
                        allow_unencrypted_rooms=allow_unencrypted_rooms,
                        homeserver_url=homeserver_url,
                        name=name,
                        password_secret_id=password_secret_id,
                        preset=preset,
                        recovery_key_secret_id=recovery_key_secret_id,
                        user_id=user_id,
                    ),
                    MatrixBotBody,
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
        return decode_response(response, MatrixBotDto)

    async def retrieve_organization_alerting_matrix_bot(
        self,
        organization_id: UUID,
        bot_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> MatrixBotDto:
        """`GET /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "bot_id": encode_path_param("bot_id", bot_id, "simple", False),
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
        return decode_response(response, MatrixBotDto)

    async def update_organization_alerting_matrix_bot(
        self,
        organization_id: UUID,
        bot_id: UUID,
        *,
        name: str,
        password_secret_id: UUID,
        preset: MatrixBotPreset | MatrixBotPresetLiteral,
        recovery_key_secret_id: UUID,
        user_id: str,
        allow_unencrypted_rooms: bool | None = None,
        homeserver_url: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> MatrixBotDto:
        """`PUT /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}`.

        :param allow_unencrypted_rooms: Whether the bot may post into a room that is not end-to-end encrypted. Off unless set.
        :param homeserver_url: Generic preset only (`https://…`); refused with Tchap, whose homeserver follows from the MXID.
        :param password_secret_id: Plaintext secret holding the bot account's password.
        :param recovery_key_secret_id: Plaintext secret holding the recovery key the account showed at setup.
        :param user_id: The bot's MXID, e.g. `@bot-alerts:agent.example.tchap.gouv.fr`."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "bot_id": encode_path_param("bot_id", bot_id, "simple", False),
                },
                json_body=to_json_value(
                    MatrixBotBody(
                        allow_unencrypted_rooms=allow_unencrypted_rooms,
                        homeserver_url=homeserver_url,
                        name=name,
                        password_secret_id=password_secret_id,
                        preset=preset,
                        recovery_key_secret_id=recovery_key_secret_id,
                        user_id=user_id,
                    ),
                    MatrixBotBody,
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
        return decode_response(response, MatrixBotDto)

    async def delete_organization_alerting_matrix_bot(
        self,
        organization_id: UUID,
        bot_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "bot_id": encode_path_param("bot_id", bot_id, "simple", False),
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

    async def relogin_organization_alerting_matrix_bot(
        self,
        organization_id: UUID,
        bot_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> MatrixBotDto:
        """`POST /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}/relogin`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}/relogin",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "bot_id": encode_path_param("bot_id", bot_id, "simple", False),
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
        return decode_response(response, MatrixBotDto)


class AsyncAlertingMatrixBotsWithRawResponse:
    """The methods of :class:`AsyncAlertingMatrixBots`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAlertingMatrixBots) -> None:
        self.list_organization_alerting_matrix_bots = async_to_raw_response_wrapper(
            resource.list_organization_alerting_matrix_bots
        )
        self.create_organization_alerting_matrix_bot = async_to_raw_response_wrapper(
            resource.create_organization_alerting_matrix_bot
        )
        self.retrieve_organization_alerting_matrix_bot = async_to_raw_response_wrapper(
            resource.retrieve_organization_alerting_matrix_bot
        )
        self.update_organization_alerting_matrix_bot = async_to_raw_response_wrapper(
            resource.update_organization_alerting_matrix_bot
        )
        self.delete_organization_alerting_matrix_bot = async_to_raw_response_wrapper(
            resource.delete_organization_alerting_matrix_bot
        )
        self.relogin_organization_alerting_matrix_bot = async_to_raw_response_wrapper(
            resource.relogin_organization_alerting_matrix_bot
        )


class AlertingMatrixBots(ApiBaseSync):
    """Alerting matrix bots API."""

    @property
    def with_raw_response(self) -> AlertingMatrixBotsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AlertingMatrixBotsWithRawResponse(self)

    def list_organization_alerting_matrix_bots(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[MatrixBotDto]:
        """`GET /api/v1/organizations/{organization_id}/alerting/matrix-bots`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/alerting/matrix-bots",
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
        return decode_response(response, list[MatrixBotDto])

    def create_organization_alerting_matrix_bot(
        self,
        organization_id: UUID,
        *,
        name: str,
        password_secret_id: UUID,
        preset: MatrixBotPreset | MatrixBotPresetLiteral,
        recovery_key_secret_id: UUID,
        user_id: str,
        allow_unencrypted_rooms: bool | None = None,
        homeserver_url: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> MatrixBotDto:
        """`POST /api/v1/organizations/{organization_id}/alerting/matrix-bots`.

        :param allow_unencrypted_rooms: Whether the bot may post into a room that is not end-to-end encrypted. Off unless set.
        :param homeserver_url: Generic preset only (`https://…`); refused with Tchap, whose homeserver follows from the MXID.
        :param password_secret_id: Plaintext secret holding the bot account's password.
        :param recovery_key_secret_id: Plaintext secret holding the recovery key the account showed at setup.
        :param user_id: The bot's MXID, e.g. `@bot-alerts:agent.example.tchap.gouv.fr`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/alerting/matrix-bots",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    MatrixBotBody(
                        allow_unencrypted_rooms=allow_unencrypted_rooms,
                        homeserver_url=homeserver_url,
                        name=name,
                        password_secret_id=password_secret_id,
                        preset=preset,
                        recovery_key_secret_id=recovery_key_secret_id,
                        user_id=user_id,
                    ),
                    MatrixBotBody,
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
        return decode_response(response, MatrixBotDto)

    def retrieve_organization_alerting_matrix_bot(
        self,
        organization_id: UUID,
        bot_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> MatrixBotDto:
        """`GET /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "bot_id": encode_path_param("bot_id", bot_id, "simple", False),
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
        return decode_response(response, MatrixBotDto)

    def update_organization_alerting_matrix_bot(
        self,
        organization_id: UUID,
        bot_id: UUID,
        *,
        name: str,
        password_secret_id: UUID,
        preset: MatrixBotPreset | MatrixBotPresetLiteral,
        recovery_key_secret_id: UUID,
        user_id: str,
        allow_unencrypted_rooms: bool | None = None,
        homeserver_url: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> MatrixBotDto:
        """`PUT /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}`.

        :param allow_unencrypted_rooms: Whether the bot may post into a room that is not end-to-end encrypted. Off unless set.
        :param homeserver_url: Generic preset only (`https://…`); refused with Tchap, whose homeserver follows from the MXID.
        :param password_secret_id: Plaintext secret holding the bot account's password.
        :param recovery_key_secret_id: Plaintext secret holding the recovery key the account showed at setup.
        :param user_id: The bot's MXID, e.g. `@bot-alerts:agent.example.tchap.gouv.fr`."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "bot_id": encode_path_param("bot_id", bot_id, "simple", False),
                },
                json_body=to_json_value(
                    MatrixBotBody(
                        allow_unencrypted_rooms=allow_unencrypted_rooms,
                        homeserver_url=homeserver_url,
                        name=name,
                        password_secret_id=password_secret_id,
                        preset=preset,
                        recovery_key_secret_id=recovery_key_secret_id,
                        user_id=user_id,
                    ),
                    MatrixBotBody,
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
        return decode_response(response, MatrixBotDto)

    def delete_organization_alerting_matrix_bot(
        self,
        organization_id: UUID,
        bot_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "bot_id": encode_path_param("bot_id", bot_id, "simple", False),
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

    def relogin_organization_alerting_matrix_bot(
        self,
        organization_id: UUID,
        bot_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> MatrixBotDto:
        """`POST /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}/relogin`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}/relogin",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "bot_id": encode_path_param("bot_id", bot_id, "simple", False),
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
        return decode_response(response, MatrixBotDto)


class AlertingMatrixBotsWithRawResponse:
    """The methods of :class:`AlertingMatrixBots`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AlertingMatrixBots) -> None:
        self.list_organization_alerting_matrix_bots = to_raw_response_wrapper(
            resource.list_organization_alerting_matrix_bots
        )
        self.create_organization_alerting_matrix_bot = to_raw_response_wrapper(
            resource.create_organization_alerting_matrix_bot
        )
        self.retrieve_organization_alerting_matrix_bot = to_raw_response_wrapper(
            resource.retrieve_organization_alerting_matrix_bot
        )
        self.update_organization_alerting_matrix_bot = to_raw_response_wrapper(
            resource.update_organization_alerting_matrix_bot
        )
        self.delete_organization_alerting_matrix_bot = to_raw_response_wrapper(
            resource.delete_organization_alerting_matrix_bot
        )
        self.relogin_organization_alerting_matrix_bot = to_raw_response_wrapper(
            resource.relogin_organization_alerting_matrix_bot
        )
