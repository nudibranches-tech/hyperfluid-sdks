# this file is @generated
"""Ontology action types API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    ActionParameter,
    ActionResult,
    ActionType,
    CreateActionTypeRequest,
    ExecuteActionRequest,
    UpdateActionTypeRequest,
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
        ActionParameterParam,
    )


class AsyncOntologyActionTypes(ApiBaseAsync):
    """Ontology action types API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncOntologyActionTypesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncOntologyActionTypesWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[ActionType]:
        """`GET /api/v1/orgs/{organization_id}/ontology/action-types`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/ontology/action-types",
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
        return decode_response(response, list[ActionType])

    async def create(
        self,
        organization_id: UUID,
        *,
        api_name: str,
        display_name: str,
        object_type_id: UUID,
        operation: str,
        description: str | None | Unset = UNSET,
        parameters: t.Sequence[ActionParameter | ActionParameterParam] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ActionType:
        """`POST /api/v1/orgs/{organization_id}/ontology/action-types`.

        :param operation: One of [`ACTION_OPERATIONS`] (validated by the service)."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/orgs/{organization_id}/ontology/action-types",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateActionTypeRequest(
                        api_name=api_name,
                        description=description,
                        display_name=display_name,
                        object_type_id=object_type_id,
                        operation=operation,
                        parameters=parameters,
                    ),
                    CreateActionTypeRequest,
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
        return decode_response(response, ActionType)

    async def retrieve(
        self,
        organization_id: UUID,
        action_type_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ActionType:
        """`GET /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "action_type_id": encode_path_param(
                        "action_type_id", action_type_id, "simple", False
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
        return decode_response(response, ActionType)

    async def delete(
        self,
        organization_id: UUID,
        action_type_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "action_type_id": encode_path_param(
                        "action_type_id", action_type_id, "simple", False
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

    async def update(
        self,
        organization_id: UUID,
        action_type_id: UUID,
        *,
        description: str | None | Unset = UNSET,
        display_name: str | None | Unset = UNSET,
        operation: str | None | Unset = UNSET,
        parameters: t.Sequence[ActionParameter | ActionParameterParam]
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ActionType:
        """`PATCH /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}`.

        :param operation: One of [`ACTION_OPERATIONS`] when present (validated by the service)."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "action_type_id": encode_path_param(
                        "action_type_id", action_type_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateActionTypeRequest(
                        description=description,
                        display_name=display_name,
                        operation=operation,
                        parameters=parameters,
                    ),
                    UpdateActionTypeRequest,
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
        return decode_response(response, ActionType)

    async def execute(
        self,
        organization_id: UUID,
        action_type_id: UUID,
        *,
        parameters: dict[str, t.Any] | None = None,
        primary_key: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ActionResult:
        """Execute an action type: build one constrained DML statement from the
        validated parameters and run it through the caller's JWT.

        :param parameters: `parameter api_name -> value`. Each key must name a declared parameter.
        :param primary_key: Primary-key value of the row to modify/delete (rendered via the PK property's typed literal). Required for `modify`/`delete`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}/execute",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "action_type_id": encode_path_param(
                        "action_type_id", action_type_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    ExecuteActionRequest(
                        parameters=parameters,
                        primary_key=primary_key,
                    ),
                    ExecuteActionRequest,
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
        return decode_response(response, ActionResult)


class AsyncOntologyActionTypesWithRawResponse:
    """The methods of :class:`AsyncOntologyActionTypes`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncOntologyActionTypes) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.execute = async_to_raw_response_wrapper(resource.execute)


class OntologyActionTypes(ApiBaseSync):
    """Ontology action types API."""

    @property
    def with_raw_response(self) -> OntologyActionTypesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return OntologyActionTypesWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[ActionType]:
        """`GET /api/v1/orgs/{organization_id}/ontology/action-types`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/ontology/action-types",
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
        return decode_response(response, list[ActionType])

    def create(
        self,
        organization_id: UUID,
        *,
        api_name: str,
        display_name: str,
        object_type_id: UUID,
        operation: str,
        description: str | None | Unset = UNSET,
        parameters: t.Sequence[ActionParameter | ActionParameterParam] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ActionType:
        """`POST /api/v1/orgs/{organization_id}/ontology/action-types`.

        :param operation: One of [`ACTION_OPERATIONS`] (validated by the service)."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/orgs/{organization_id}/ontology/action-types",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateActionTypeRequest(
                        api_name=api_name,
                        description=description,
                        display_name=display_name,
                        object_type_id=object_type_id,
                        operation=operation,
                        parameters=parameters,
                    ),
                    CreateActionTypeRequest,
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
        return decode_response(response, ActionType)

    def retrieve(
        self,
        organization_id: UUID,
        action_type_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ActionType:
        """`GET /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "action_type_id": encode_path_param(
                        "action_type_id", action_type_id, "simple", False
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
        return decode_response(response, ActionType)

    def delete(
        self,
        organization_id: UUID,
        action_type_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "action_type_id": encode_path_param(
                        "action_type_id", action_type_id, "simple", False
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

    def update(
        self,
        organization_id: UUID,
        action_type_id: UUID,
        *,
        description: str | None | Unset = UNSET,
        display_name: str | None | Unset = UNSET,
        operation: str | None | Unset = UNSET,
        parameters: t.Sequence[ActionParameter | ActionParameterParam]
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ActionType:
        """`PATCH /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}`.

        :param operation: One of [`ACTION_OPERATIONS`] when present (validated by the service)."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "action_type_id": encode_path_param(
                        "action_type_id", action_type_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateActionTypeRequest(
                        description=description,
                        display_name=display_name,
                        operation=operation,
                        parameters=parameters,
                    ),
                    UpdateActionTypeRequest,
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
        return decode_response(response, ActionType)

    def execute(
        self,
        organization_id: UUID,
        action_type_id: UUID,
        *,
        parameters: dict[str, t.Any] | None = None,
        primary_key: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ActionResult:
        """Execute an action type: build one constrained DML statement from the
        validated parameters and run it through the caller's JWT.

        :param parameters: `parameter api_name -> value`. Each key must name a declared parameter.
        :param primary_key: Primary-key value of the row to modify/delete (rendered via the PK property's typed literal). Required for `modify`/`delete`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}/execute",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "action_type_id": encode_path_param(
                        "action_type_id", action_type_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    ExecuteActionRequest(
                        parameters=parameters,
                        primary_key=primary_key,
                    ),
                    ExecuteActionRequest,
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
        return decode_response(response, ActionResult)


class OntologyActionTypesWithRawResponse:
    """The methods of :class:`OntologyActionTypes`, returning an :class:`APIResponse`."""

    def __init__(self, resource: OntologyActionTypes) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.update = to_raw_response_wrapper(resource.update)
        self.execute = to_raw_response_wrapper(resource.execute)
