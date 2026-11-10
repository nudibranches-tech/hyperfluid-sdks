# this file is @generated
"""Dev workstations ai API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AiEditRequest,
    AiEditResponse,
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


class AsyncDevWorkstationsAi(ApiBaseAsync):
    """Dev workstations ai API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncDevWorkstationsAiWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncDevWorkstationsAiWithRawResponse(self)

    async def edit_dev_workstation(
        self,
        id: UUID,
        *,
        instruction: str,
        selection: str,
        context: str | None | Unset = UNSET,
        language: str | None | Unset = UNSET,
        model: str | None | Unset = UNSET,
        provider: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiEditResponse:
        """`POST /api/dev/workstations/{id}/ai/edit`.

        :param context: Optional surrounding code (rest of the file / function) for context. Sent for reference only — the model must not echo it back.
        :param instruction: Natural-language instruction, e.g. "add error handling", "make it async".
        :param language: Language id for the prompt (e.g. "typescript", "rust"). Best-effort hint.
        :param model: Override the model id for this edit (paired with `provider`). Falls back to the workstation's configured model when unset.
        :param provider: Override the inference PROVIDER for THIS edit ("sapience" | "openrouter"), so the IDE can pick the inline-edit model independently of the agent (the per-VM inline selector). Falls back to the workstation's configured provider when unset. The key is still resolved server-side from the workstation's own secrets, so the override can't exfiltrate anything.
        :param selection: The code the user selected to rewrite."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/ai/edit",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                json_body=to_json_value(
                    AiEditRequest(
                        context=context,
                        instruction=instruction,
                        language=language,
                        model=model,
                        provider=provider,
                        selection=selection,
                    ),
                    AiEditRequest,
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
        return decode_response(response, AiEditResponse)


class AsyncDevWorkstationsAiWithRawResponse:
    """The methods of :class:`AsyncDevWorkstationsAi`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncDevWorkstationsAi) -> None:
        self.edit_dev_workstation = async_to_raw_response_wrapper(
            resource.edit_dev_workstation
        )


class DevWorkstationsAi(ApiBaseSync):
    """Dev workstations ai API."""

    @property
    def with_raw_response(self) -> DevWorkstationsAiWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return DevWorkstationsAiWithRawResponse(self)

    def edit_dev_workstation(
        self,
        id: UUID,
        *,
        instruction: str,
        selection: str,
        context: str | None | Unset = UNSET,
        language: str | None | Unset = UNSET,
        model: str | None | Unset = UNSET,
        provider: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiEditResponse:
        """`POST /api/dev/workstations/{id}/ai/edit`.

        :param context: Optional surrounding code (rest of the file / function) for context. Sent for reference only — the model must not echo it back.
        :param instruction: Natural-language instruction, e.g. "add error handling", "make it async".
        :param language: Language id for the prompt (e.g. "typescript", "rust"). Best-effort hint.
        :param model: Override the model id for this edit (paired with `provider`). Falls back to the workstation's configured model when unset.
        :param provider: Override the inference PROVIDER for THIS edit ("sapience" | "openrouter"), so the IDE can pick the inline-edit model independently of the agent (the per-VM inline selector). Falls back to the workstation's configured provider when unset. The key is still resolved server-side from the workstation's own secrets, so the override can't exfiltrate anything.
        :param selection: The code the user selected to rewrite."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/ai/edit",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                json_body=to_json_value(
                    AiEditRequest(
                        context=context,
                        instruction=instruction,
                        language=language,
                        model=model,
                        provider=provider,
                        selection=selection,
                    ),
                    AiEditRequest,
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
        return decode_response(response, AiEditResponse)


class DevWorkstationsAiWithRawResponse:
    """The methods of :class:`DevWorkstationsAi`, returning an :class:`APIResponse`."""

    def __init__(self, resource: DevWorkstationsAi) -> None:
        self.edit_dev_workstation = to_raw_response_wrapper(
            resource.edit_dev_workstation
        )
