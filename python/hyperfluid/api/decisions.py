# this file is @generated
"""Decisions API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    SystemOneQuestion,
    SystemOneRequest,
    SystemOneResponse,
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
        SystemOneQuestionParam,
    )


class AsyncDecisions(ApiBaseAsync):
    """Decisions API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncDecisionsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncDecisionsWithRawResponse(self)

    async def decide_model_serving(
        self,
        organization_id: UUID,
        name: str,
        *,
        questions: t.Mapping[str, SystemOneQuestion | SystemOneQuestionParam],
        state: t.Any,
        assets: t.Any = None,
        model: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SystemOneResponse:
        """Ask an organization's own decision `ModelServing` one or more closed
        questions about a state.

        :param assets: Not supported: a request carrying assets is refused.
        :param model: Required on the org-scoped surface; ignored on per-model routes.
        :param questions: Question name → question, asked and answered in this order.
        :param state: A string, or an object or array sent to the model as its JSON text."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/model-servings/{name}/decisions",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "name": name,
                },
                json_body=to_json_value(
                    SystemOneRequest(
                        assets=assets,
                        model=model,
                        questions=questions,
                        state=state,
                    ),
                    SystemOneRequest,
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
        return decode_response(response, SystemOneResponse)

    async def decide_shared_model(
        self,
        organization_id: UUID,
        name: str,
        *,
        questions: t.Mapping[str, SystemOneQuestion | SystemOneQuestionParam],
        state: t.Any,
        assets: t.Any = None,
        model: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SystemOneResponse:
        """Ask a platform shared decision model (e.g. `decide-s`) one or more closed
        questions about a state. Metered and, when priced, debited per decision
        to the calling organization by the gateway (§7).

        :param assets: Not supported: a request carrying assets is refused.
        :param model: Required on the org-scoped surface; ignored on per-model routes.
        :param questions: Question name → question, asked and answered in this order.
        :param state: A string, or an object or array sent to the model as its JSON text."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/shared-models/{name}/decisions",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "name": name,
                },
                json_body=to_json_value(
                    SystemOneRequest(
                        assets=assets,
                        model=model,
                        questions=questions,
                        state=state,
                    ),
                    SystemOneRequest,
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
        return decode_response(response, SystemOneResponse)


class AsyncDecisionsWithRawResponse:
    """The methods of :class:`AsyncDecisions`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncDecisions) -> None:
        self.decide_model_serving = async_to_raw_response_wrapper(
            resource.decide_model_serving
        )
        self.decide_shared_model = async_to_raw_response_wrapper(
            resource.decide_shared_model
        )


class Decisions(ApiBaseSync):
    """Decisions API."""

    @property
    def with_raw_response(self) -> DecisionsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return DecisionsWithRawResponse(self)

    def decide_model_serving(
        self,
        organization_id: UUID,
        name: str,
        *,
        questions: t.Mapping[str, SystemOneQuestion | SystemOneQuestionParam],
        state: t.Any,
        assets: t.Any = None,
        model: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SystemOneResponse:
        """Ask an organization's own decision `ModelServing` one or more closed
        questions about a state.

        :param assets: Not supported: a request carrying assets is refused.
        :param model: Required on the org-scoped surface; ignored on per-model routes.
        :param questions: Question name → question, asked and answered in this order.
        :param state: A string, or an object or array sent to the model as its JSON text."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/model-servings/{name}/decisions",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "name": name,
                },
                json_body=to_json_value(
                    SystemOneRequest(
                        assets=assets,
                        model=model,
                        questions=questions,
                        state=state,
                    ),
                    SystemOneRequest,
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
        return decode_response(response, SystemOneResponse)

    def decide_shared_model(
        self,
        organization_id: UUID,
        name: str,
        *,
        questions: t.Mapping[str, SystemOneQuestion | SystemOneQuestionParam],
        state: t.Any,
        assets: t.Any = None,
        model: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SystemOneResponse:
        """Ask a platform shared decision model (e.g. `decide-s`) one or more closed
        questions about a state. Metered and, when priced, debited per decision
        to the calling organization by the gateway (§7).

        :param assets: Not supported: a request carrying assets is refused.
        :param model: Required on the org-scoped surface; ignored on per-model routes.
        :param questions: Question name → question, asked and answered in this order.
        :param state: A string, or an object or array sent to the model as its JSON text."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/shared-models/{name}/decisions",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "name": name,
                },
                json_body=to_json_value(
                    SystemOneRequest(
                        assets=assets,
                        model=model,
                        questions=questions,
                        state=state,
                    ),
                    SystemOneRequest,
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
        return decode_response(response, SystemOneResponse)


class DecisionsWithRawResponse:
    """The methods of :class:`Decisions`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Decisions) -> None:
        self.decide_model_serving = to_raw_response_wrapper(
            resource.decide_model_serving
        )
        self.decide_shared_model = to_raw_response_wrapper(resource.decide_shared_model)
