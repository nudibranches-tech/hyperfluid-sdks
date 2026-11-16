# this file is @generated
"""Ai agents widget API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AiAgentWidgetConfig,
    AiAgentWidgetResponse,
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


class AsyncAiAgentsWidget(ApiBaseAsync):
    """Ai agents widget API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAiAgentsWidgetWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAiAgentsWidgetWithRawResponse(self)

    async def retrieve(
        self,
        organization_id: UUID,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiAgentWidgetResponse:
        """`GET /api/v1/organizations/{organization_id}/ai-agents/{id}/widget`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/widget",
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
        return decode_response(response, AiAgentWidgetResponse)

    async def enable(
        self,
        organization_id: UUID,
        id: UUID,
        *,
        privacy_url: str,
        allow_any_origin: bool | None = None,
        allowed_origins: list[str] | None = None,
        colour: str | None | Unset = UNSET,
        greeting: str | None | Unset = UNSET,
        lang: str | None | Unset = UNSET,
        max_question_length: int | None | Unset = UNSET,
        session_retention_hours: int | None | Unset = UNSET,
        suggestions: list[str] | None = None,
        title: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiAgentWidgetResponse:
        """`PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/widget`.

        :param allow_any_origin: Accept any origin. Deliberately explicit; the console flags it.
        :param allowed_origins: Origins allowed to embed the widget, each `https://host[:port]` (`http://` only for localhost). Required unless `allow_any_origin`.
        :param colour: `#rrggbb`. Refused when neither dark nor white text reaches WCAG AA on it.
        :param lang: `fr` or `en`.
        :param max_question_length: Longest visitor question, 1-4000 characters. Unset: 800.
        :param privacy_url: The customer's privacy notice, `https://`. Required.
        :param session_retention_hours: Idle widget conversations are kept this long, 1-720 hours. Unset: 24.
        :param suggestions: Up to 6 suggestion chips, 200 characters each."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/widget",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "id": encode_path_param("id", id, "simple", False),
                },
                json_body=to_json_value(
                    AiAgentWidgetConfig(
                        allow_any_origin=allow_any_origin,
                        allowed_origins=allowed_origins,
                        colour=colour,
                        greeting=greeting,
                        lang=lang,
                        max_question_length=max_question_length,
                        privacy_url=privacy_url,
                        session_retention_hours=session_retention_hours,
                        suggestions=suggestions,
                        title=title,
                    ),
                    AiAgentWidgetConfig,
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
        return decode_response(response, AiAgentWidgetResponse)

    async def update(
        self,
        organization_id: UUID,
        id: UUID,
        *,
        privacy_url: str,
        allow_any_origin: bool | None = None,
        allowed_origins: list[str] | None = None,
        colour: str | None | Unset = UNSET,
        greeting: str | None | Unset = UNSET,
        lang: str | None | Unset = UNSET,
        max_question_length: int | None | Unset = UNSET,
        session_retention_hours: int | None | Unset = UNSET,
        suggestions: list[str] | None = None,
        title: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiAgentWidgetResponse:
        """`PATCH /api/v1/organizations/{organization_id}/ai-agents/{id}/widget`.

        :param allow_any_origin: Accept any origin. Deliberately explicit; the console flags it.
        :param allowed_origins: Origins allowed to embed the widget, each `https://host[:port]` (`http://` only for localhost). Required unless `allow_any_origin`.
        :param colour: `#rrggbb`. Refused when neither dark nor white text reaches WCAG AA on it.
        :param lang: `fr` or `en`.
        :param max_question_length: Longest visitor question, 1-4000 characters. Unset: 800.
        :param privacy_url: The customer's privacy notice, `https://`. Required.
        :param session_retention_hours: Idle widget conversations are kept this long, 1-720 hours. Unset: 24.
        :param suggestions: Up to 6 suggestion chips, 200 characters each."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/widget",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "id": encode_path_param("id", id, "simple", False),
                },
                json_body=to_json_value(
                    AiAgentWidgetConfig(
                        allow_any_origin=allow_any_origin,
                        allowed_origins=allowed_origins,
                        colour=colour,
                        greeting=greeting,
                        lang=lang,
                        max_question_length=max_question_length,
                        privacy_url=privacy_url,
                        session_retention_hours=session_retention_hours,
                        suggestions=suggestions,
                        title=title,
                    ),
                    AiAgentWidgetConfig,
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
        return decode_response(response, AiAgentWidgetResponse)

    async def disable(
        self,
        organization_id: UUID,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiAgentWidgetResponse:
        """`POST /api/v1/organizations/{organization_id}/ai-agents/{id}/widget/disable`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/widget/disable",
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
        return decode_response(response, AiAgentWidgetResponse)

    async def rotate(
        self,
        organization_id: UUID,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiAgentWidgetResponse:
        """`POST /api/v1/organizations/{organization_id}/ai-agents/{id}/widget/rotate`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/widget/rotate",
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
        return decode_response(response, AiAgentWidgetResponse)


class AsyncAiAgentsWidgetWithRawResponse:
    """The methods of :class:`AsyncAiAgentsWidget`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAiAgentsWidget) -> None:
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.enable = async_to_raw_response_wrapper(resource.enable)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.disable = async_to_raw_response_wrapper(resource.disable)
        self.rotate = async_to_raw_response_wrapper(resource.rotate)


class AiAgentsWidget(ApiBaseSync):
    """Ai agents widget API."""

    @property
    def with_raw_response(self) -> AiAgentsWidgetWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AiAgentsWidgetWithRawResponse(self)

    def retrieve(
        self,
        organization_id: UUID,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiAgentWidgetResponse:
        """`GET /api/v1/organizations/{organization_id}/ai-agents/{id}/widget`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/widget",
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
        return decode_response(response, AiAgentWidgetResponse)

    def enable(
        self,
        organization_id: UUID,
        id: UUID,
        *,
        privacy_url: str,
        allow_any_origin: bool | None = None,
        allowed_origins: list[str] | None = None,
        colour: str | None | Unset = UNSET,
        greeting: str | None | Unset = UNSET,
        lang: str | None | Unset = UNSET,
        max_question_length: int | None | Unset = UNSET,
        session_retention_hours: int | None | Unset = UNSET,
        suggestions: list[str] | None = None,
        title: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiAgentWidgetResponse:
        """`PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/widget`.

        :param allow_any_origin: Accept any origin. Deliberately explicit; the console flags it.
        :param allowed_origins: Origins allowed to embed the widget, each `https://host[:port]` (`http://` only for localhost). Required unless `allow_any_origin`.
        :param colour: `#rrggbb`. Refused when neither dark nor white text reaches WCAG AA on it.
        :param lang: `fr` or `en`.
        :param max_question_length: Longest visitor question, 1-4000 characters. Unset: 800.
        :param privacy_url: The customer's privacy notice, `https://`. Required.
        :param session_retention_hours: Idle widget conversations are kept this long, 1-720 hours. Unset: 24.
        :param suggestions: Up to 6 suggestion chips, 200 characters each."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/widget",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "id": encode_path_param("id", id, "simple", False),
                },
                json_body=to_json_value(
                    AiAgentWidgetConfig(
                        allow_any_origin=allow_any_origin,
                        allowed_origins=allowed_origins,
                        colour=colour,
                        greeting=greeting,
                        lang=lang,
                        max_question_length=max_question_length,
                        privacy_url=privacy_url,
                        session_retention_hours=session_retention_hours,
                        suggestions=suggestions,
                        title=title,
                    ),
                    AiAgentWidgetConfig,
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
        return decode_response(response, AiAgentWidgetResponse)

    def update(
        self,
        organization_id: UUID,
        id: UUID,
        *,
        privacy_url: str,
        allow_any_origin: bool | None = None,
        allowed_origins: list[str] | None = None,
        colour: str | None | Unset = UNSET,
        greeting: str | None | Unset = UNSET,
        lang: str | None | Unset = UNSET,
        max_question_length: int | None | Unset = UNSET,
        session_retention_hours: int | None | Unset = UNSET,
        suggestions: list[str] | None = None,
        title: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiAgentWidgetResponse:
        """`PATCH /api/v1/organizations/{organization_id}/ai-agents/{id}/widget`.

        :param allow_any_origin: Accept any origin. Deliberately explicit; the console flags it.
        :param allowed_origins: Origins allowed to embed the widget, each `https://host[:port]` (`http://` only for localhost). Required unless `allow_any_origin`.
        :param colour: `#rrggbb`. Refused when neither dark nor white text reaches WCAG AA on it.
        :param lang: `fr` or `en`.
        :param max_question_length: Longest visitor question, 1-4000 characters. Unset: 800.
        :param privacy_url: The customer's privacy notice, `https://`. Required.
        :param session_retention_hours: Idle widget conversations are kept this long, 1-720 hours. Unset: 24.
        :param suggestions: Up to 6 suggestion chips, 200 characters each."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/widget",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "id": encode_path_param("id", id, "simple", False),
                },
                json_body=to_json_value(
                    AiAgentWidgetConfig(
                        allow_any_origin=allow_any_origin,
                        allowed_origins=allowed_origins,
                        colour=colour,
                        greeting=greeting,
                        lang=lang,
                        max_question_length=max_question_length,
                        privacy_url=privacy_url,
                        session_retention_hours=session_retention_hours,
                        suggestions=suggestions,
                        title=title,
                    ),
                    AiAgentWidgetConfig,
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
        return decode_response(response, AiAgentWidgetResponse)

    def disable(
        self,
        organization_id: UUID,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiAgentWidgetResponse:
        """`POST /api/v1/organizations/{organization_id}/ai-agents/{id}/widget/disable`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/widget/disable",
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
        return decode_response(response, AiAgentWidgetResponse)

    def rotate(
        self,
        organization_id: UUID,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiAgentWidgetResponse:
        """`POST /api/v1/organizations/{organization_id}/ai-agents/{id}/widget/rotate`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/widget/rotate",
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
        return decode_response(response, AiAgentWidgetResponse)


class AiAgentsWidgetWithRawResponse:
    """The methods of :class:`AiAgentsWidget`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AiAgentsWidget) -> None:
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.enable = to_raw_response_wrapper(resource.enable)
        self.update = to_raw_response_wrapper(resource.update)
        self.disable = to_raw_response_wrapper(resource.disable)
        self.rotate = to_raw_response_wrapper(resource.rotate)
