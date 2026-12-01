# this file is @generated
"""Model serving API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateModelServingRequest,
    DecisionServingConfig,
    GpuAvailabilityResponse,
    ModelRuntime,
    ModelRuntimeLiteral,
    ModelServingResponse,
    ModelType,
    ModelTypeLiteral,
    PatchModelServingRequest,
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
        DecisionServingConfigParam,
    )


class AsyncModelServing(ApiBaseAsync):
    """Model serving API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncModelServingWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncModelServingWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[ModelServingResponse]:
        """`GET /api/v1/organizations/{organization_id}/model-servings`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/model-servings",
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
        return decode_response(response, list[ModelServingResponse])

    async def create(
        self,
        organization_id: UUID,
        *,
        display_name: str,
        model_id: str,
        model_type: ModelType | ModelTypeLiteral,
        runtime: ModelRuntime | ModelRuntimeLiteral,
        cpu: str | None | Unset = UNSET,
        decision: DecisionServingConfig
        | DecisionServingConfigParam
        | None
        | Unset = UNSET,
        gpu: int | None = None,
        max_model_len: int | None | Unset = UNSET,
        memory: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ModelServingResponse:
        """`POST /api/v1/organizations/{organization_id}/model-servings`.

        :param cpu: CPU request as a Kubernetes quantity (e.g. "4" or "500m"). Absent requests 2 cores. A transcription model on CPU takes its thread count from it.
        :param display_name: Human-readable display name
        :param gpu: GPU count
        :param max_model_len: Maximum model context length (optional, for generation models)
        :param memory: Memory request (e.g. "8Gi")
        :param model_id: Model identifier (e.g. "meta-llama/Llama-3.1-8B-Instruct")"""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/model-servings",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateModelServingRequest(
                        cpu=cpu,
                        decision=decision,
                        display_name=display_name,
                        gpu=gpu,
                        max_model_len=max_model_len,
                        memory=memory,
                        model_id=model_id,
                        model_type=model_type,
                        runtime=runtime,
                    ),
                    CreateModelServingRequest,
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
        return decode_response(response, ModelServingResponse)

    async def retrieve_gpu_availability(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> GpuAvailabilityResponse:
        """The three admission inputs, read once, for the console's deploy surface.

        Deliberately open with the entitlement OFF and the budget at 0 — an org
        that may not deploy still gets a 200 here describing exactly that, so the
        surface can explain itself instead of rendering a dead form. Nothing here
        leaks another tenant's data: it is this org's own grant plus the fleet
        aggregates the Resources tab already shows."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/model-servings/gpu-availability",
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
        return decode_response(response, GpuAvailabilityResponse)

    async def retrieve(
        self,
        organization_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ModelServingResponse:
        """`GET /api/v1/organizations/{organization_id}/model-servings/{name}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/model-servings/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "name": name,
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
        return decode_response(response, ModelServingResponse)

    async def delete(
        self,
        organization_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/model-servings/{name}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/model-servings/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "name": name,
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

    async def update(
        self,
        organization_id: UUID,
        name: str,
        *,
        enabled: bool | None | Unset = UNSET,
        replicas: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ModelServingResponse:
        """`PATCH /api/v1/organizations/{organization_id}/model-servings/{name}`.

        :param enabled: Start (`true`) or stop (`false`) the workload (#3712).  Stopping releases the GPUs and keeps the resource listed, inspectable and deletable. Starting re-runs the FULL admission preflight — a workload the platform stopped for going over budget cannot be started back into that state by flipping a flag.
        :param replicas: Target replica count for scaling"""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/model-servings/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "name": name,
                },
                json_body=to_json_value(
                    PatchModelServingRequest(
                        enabled=enabled,
                        replicas=replicas,
                    ),
                    PatchModelServingRequest,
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
        return decode_response(response, ModelServingResponse)


class AsyncModelServingWithRawResponse:
    """The methods of :class:`AsyncModelServing`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncModelServing) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.retrieve_gpu_availability = async_to_raw_response_wrapper(
            resource.retrieve_gpu_availability
        )
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.update = async_to_raw_response_wrapper(resource.update)


class ModelServing(ApiBaseSync):
    """Model serving API."""

    @property
    def with_raw_response(self) -> ModelServingWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ModelServingWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[ModelServingResponse]:
        """`GET /api/v1/organizations/{organization_id}/model-servings`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/model-servings",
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
        return decode_response(response, list[ModelServingResponse])

    def create(
        self,
        organization_id: UUID,
        *,
        display_name: str,
        model_id: str,
        model_type: ModelType | ModelTypeLiteral,
        runtime: ModelRuntime | ModelRuntimeLiteral,
        cpu: str | None | Unset = UNSET,
        decision: DecisionServingConfig
        | DecisionServingConfigParam
        | None
        | Unset = UNSET,
        gpu: int | None = None,
        max_model_len: int | None | Unset = UNSET,
        memory: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ModelServingResponse:
        """`POST /api/v1/organizations/{organization_id}/model-servings`.

        :param cpu: CPU request as a Kubernetes quantity (e.g. "4" or "500m"). Absent requests 2 cores. A transcription model on CPU takes its thread count from it.
        :param display_name: Human-readable display name
        :param gpu: GPU count
        :param max_model_len: Maximum model context length (optional, for generation models)
        :param memory: Memory request (e.g. "8Gi")
        :param model_id: Model identifier (e.g. "meta-llama/Llama-3.1-8B-Instruct")"""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/model-servings",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateModelServingRequest(
                        cpu=cpu,
                        decision=decision,
                        display_name=display_name,
                        gpu=gpu,
                        max_model_len=max_model_len,
                        memory=memory,
                        model_id=model_id,
                        model_type=model_type,
                        runtime=runtime,
                    ),
                    CreateModelServingRequest,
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
        return decode_response(response, ModelServingResponse)

    def retrieve_gpu_availability(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> GpuAvailabilityResponse:
        """The three admission inputs, read once, for the console's deploy surface.

        Deliberately open with the entitlement OFF and the budget at 0 — an org
        that may not deploy still gets a 200 here describing exactly that, so the
        surface can explain itself instead of rendering a dead form. Nothing here
        leaks another tenant's data: it is this org's own grant plus the fleet
        aggregates the Resources tab already shows."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/model-servings/gpu-availability",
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
        return decode_response(response, GpuAvailabilityResponse)

    def retrieve(
        self,
        organization_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ModelServingResponse:
        """`GET /api/v1/organizations/{organization_id}/model-servings/{name}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/model-servings/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "name": name,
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
        return decode_response(response, ModelServingResponse)

    def delete(
        self,
        organization_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/model-servings/{name}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/model-servings/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "name": name,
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

    def update(
        self,
        organization_id: UUID,
        name: str,
        *,
        enabled: bool | None | Unset = UNSET,
        replicas: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ModelServingResponse:
        """`PATCH /api/v1/organizations/{organization_id}/model-servings/{name}`.

        :param enabled: Start (`true`) or stop (`false`) the workload (#3712).  Stopping releases the GPUs and keeps the resource listed, inspectable and deletable. Starting re-runs the FULL admission preflight — a workload the platform stopped for going over budget cannot be started back into that state by flipping a flag.
        :param replicas: Target replica count for scaling"""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/model-servings/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "name": name,
                },
                json_body=to_json_value(
                    PatchModelServingRequest(
                        enabled=enabled,
                        replicas=replicas,
                    ),
                    PatchModelServingRequest,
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
        return decode_response(response, ModelServingResponse)


class ModelServingWithRawResponse:
    """The methods of :class:`ModelServing`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ModelServing) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.retrieve_gpu_availability = to_raw_response_wrapper(
            resource.retrieve_gpu_availability
        )
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.update = to_raw_response_wrapper(resource.update)
