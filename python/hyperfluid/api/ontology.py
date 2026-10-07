# this file is @generated
"""Ontology API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    ActionParameter,
    ActionResult,
    ActionType,
    AppliedProposal,
    ApplyOntologyProposalRequest,
    AssistantAnswer,
    AssistantRequest,
    CreateActionTypeRequest,
    CreateLinkTypeRequest,
    CreateObjectTypeRequest,
    CreatePropertyDefinitionRequest,
    ExecuteActionRequest,
    GenerateOntologyRequest,
    InstancePage,
    LinkType,
    ObjectInstance,
    ObjectType,
    ObjectTypeWithProperties,
    OntologyProposal,
    PropertyDefinition,
    UpdateActionTypeRequest,
    UpdateLinkTypeRequest,
    UpdateObjectTypeRequest,
    UpdatePropertyDefinitionRequest,
)
from ..serialization import UNSET, Unset, to_json_value
from ._pagination import (
    AsyncPaginator,
    OffsetPaging,
    SyncPage,
    async_first_page,
    first_page,
)
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
    serialize_query_params,
)


class AsyncOntology(ApiBaseAsync):
    """Ontology API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncOntologyWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncOntologyWithRawResponse(self)

    async def list_action_types(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[ActionType]:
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

    async def create_action_type(
        self,
        organization_id: UUID,
        *,
        api_name: str,
        display_name: str,
        object_type_id: UUID,
        operation: str,
        description: str | None | Unset = UNSET,
        parameters: list[ActionParameter] | None = None,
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

    async def retrieve_action_type(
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

    async def delete_action_type(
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

    async def update_action_type(
        self,
        organization_id: UUID,
        action_type_id: UUID,
        *,
        description: str | None | Unset = UNSET,
        display_name: str | None | Unset = UNSET,
        operation: str | None | Unset = UNSET,
        parameters: list[ActionParameter] | None | Unset = UNSET,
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

    async def execute_action_type(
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

    async def apply(
        self,
        organization_id: UUID,
        *,
        catalog: str,
        data_dock_id: UUID,
        proposal: OntologyProposal,
        schema: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AppliedProposal:
        """One-click persist of a reviewed (possibly user-edited) proposal. Not
        idempotent in the HTTP sense but idempotent-*ish* in effect: object types
        and link types that already exist (by `api_name`) are skipped rather than
        erroring, so re-submitting after editing only creates what's missing."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/orgs/{organization_id}/ontology/apply",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    ApplyOntologyProposalRequest(
                        catalog=catalog,
                        data_dock_id=data_dock_id,
                        proposal=proposal,
                        schema=schema,
                    ),
                    ApplyOntologyProposalRequest,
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
        return decode_response(response, AppliedProposal)

    async def assistant(
        self,
        organization_id: UUID,
        *,
        question: str,
        model: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AssistantAnswer:
        """Natural-language Q&A over the org's semantic model. Grounds the LLM on the
        ontology DEFINITIONS only (object types, properties, links, actions — pure
        console-DB metadata, no Trino), so it answers "how do X and Y relate?" /
        "what can I do to Z?" and returns validated `api_name` pointers the UI turns
        into one-click chips. Invented suggestions are dropped server-side.

        :param model: Model override, same contract as [`GenerateOntologyRequest::model`]; `None` uses the deployment's configured copilot model."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/orgs/{organization_id}/ontology/assistant",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    AssistantRequest(
                        model=model,
                        question=question,
                    ),
                    AssistantRequest,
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
        return decode_response(response, AssistantAnswer)

    async def generate(
        self,
        organization_id: UUID,
        *,
        data_dock_id: UUID,
        catalog: str | None | Unset = UNSET,
        instructions: str | None | Unset = UNSET,
        model: str | None | Unset = UNSET,
        schema: str | None | Unset = UNSET,
        tables: list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OntologyProposal:
        """Data Dock schema in, semantic-model proposal out. The schema is fetched
        through `tiny_query_service.get_schema` with the caller's own JWT —
        EXACTLY the grounding call `generate_dashboard_widgets` makes — so
        generation can never see more of the dock than the caller is themselves
        authorized to query.

        :param catalog: Narrow grounding to one catalog (defaults to every catalog visible through the dock).
        :param data_dock_id: Data Dock whose schema grounds the generation (fetched with the caller's own JWT — same trust boundary as the dashboard copilot and the SQL editor).
        :param instructions: Free-form extra guidance appended to the system prompt ("skip the audit_* tables", "prefer plural display names in French"...).
        :param model: Model override; defaults to the platform's generation model.
        :param schema: Narrow grounding to one schema within `catalog`.
        :param tables: Narrow grounding to specific tables (by name, any schema/catalog matched above). Empty means "every table in scope"."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/orgs/{organization_id}/ontology/generate",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    GenerateOntologyRequest(
                        catalog=catalog,
                        data_dock_id=data_dock_id,
                        instructions=instructions,
                        model=model,
                        schema=schema,
                        tables=tables,
                    ),
                    GenerateOntologyRequest,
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
        return decode_response(response, OntologyProposal)

    async def list_link_types(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[LinkType]:
        """`GET /api/v1/orgs/{organization_id}/ontology/link-types`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/ontology/link-types",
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
        return decode_response(response, list[LinkType])

    async def create_link_type(
        self,
        organization_id: UUID,
        *,
        api_name: str,
        cardinality: str,
        display_name: str,
        source_object_type_id: UUID,
        target_object_type_id: UUID,
        description: str | None | Unset = UNSET,
        source_property: str | None | Unset = UNSET,
        target_property: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> LinkType:
        """`POST /api/v1/orgs/{organization_id}/ontology/link-types`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/orgs/{organization_id}/ontology/link-types",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateLinkTypeRequest(
                        api_name=api_name,
                        cardinality=cardinality,
                        description=description,
                        display_name=display_name,
                        source_object_type_id=source_object_type_id,
                        source_property=source_property,
                        target_object_type_id=target_object_type_id,
                        target_property=target_property,
                    ),
                    CreateLinkTypeRequest,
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
        return decode_response(response, LinkType)

    async def retrieve_link_type(
        self,
        organization_id: UUID,
        link_type_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> LinkType:
        """`GET /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "link_type_id": encode_path_param(
                        "link_type_id", link_type_id, "simple", False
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
        return decode_response(response, LinkType)

    async def delete_link_type(
        self,
        organization_id: UUID,
        link_type_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "link_type_id": encode_path_param(
                        "link_type_id", link_type_id, "simple", False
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

    async def update_link_type(
        self,
        organization_id: UUID,
        link_type_id: UUID,
        *,
        cardinality: str | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        display_name: str | None | Unset = UNSET,
        source_property: str | None | Unset = UNSET,
        target_property: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> LinkType:
        """`PATCH /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}`."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "link_type_id": encode_path_param(
                        "link_type_id", link_type_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateLinkTypeRequest(
                        cardinality=cardinality,
                        description=description,
                        display_name=display_name,
                        source_property=source_property,
                        target_property=target_property,
                    ),
                    UpdateLinkTypeRequest,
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
        return decode_response(response, LinkType)

    async def list_object_types(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[ObjectType]:
        """`GET /api/v1/orgs/{organization_id}/ontology/object-types`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/ontology/object-types",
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
        return decode_response(response, list[ObjectType])

    async def create_object_type(
        self,
        organization_id: UUID,
        *,
        api_name: str,
        display_name: str,
        backing_catalog: str | None | Unset = UNSET,
        backing_schema: str | None | Unset = UNSET,
        backing_table: str | None | Unset = UNSET,
        color: str | None | Unset = UNSET,
        data_dock_id: UUID | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        icon: str | None | Unset = UNSET,
        plural_display_name: str | None | Unset = UNSET,
        primary_key_column: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ObjectType:
        """`POST /api/v1/orgs/{organization_id}/ontology/object-types`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/orgs/{organization_id}/ontology/object-types",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateObjectTypeRequest(
                        api_name=api_name,
                        backing_catalog=backing_catalog,
                        backing_schema=backing_schema,
                        backing_table=backing_table,
                        color=color,
                        data_dock_id=data_dock_id,
                        description=description,
                        display_name=display_name,
                        icon=icon,
                        plural_display_name=plural_display_name,
                        primary_key_column=primary_key_column,
                    ),
                    CreateObjectTypeRequest,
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
        return decode_response(response, ObjectType)

    async def retrieve_object_type(
        self,
        organization_id: UUID,
        object_type_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ObjectTypeWithProperties:
        """`GET /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "object_type_id": encode_path_param(
                        "object_type_id", object_type_id, "simple", False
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
        return decode_response(response, ObjectTypeWithProperties)

    async def delete_object_type(
        self,
        organization_id: UUID,
        object_type_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "object_type_id": encode_path_param(
                        "object_type_id", object_type_id, "simple", False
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

    async def update_object_type(
        self,
        organization_id: UUID,
        object_type_id: UUID,
        *,
        backing_catalog: str | None | Unset = UNSET,
        backing_schema: str | None | Unset = UNSET,
        backing_table: str | None | Unset = UNSET,
        color: str | None | Unset = UNSET,
        data_dock_id: UUID | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        display_name: str | None | Unset = UNSET,
        icon: str | None | Unset = UNSET,
        plural_display_name: str | None | Unset = UNSET,
        primary_key_column: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ObjectType:
        """`PATCH /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}`."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "object_type_id": encode_path_param(
                        "object_type_id", object_type_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateObjectTypeRequest(
                        backing_catalog=backing_catalog,
                        backing_schema=backing_schema,
                        backing_table=backing_table,
                        color=color,
                        data_dock_id=data_dock_id,
                        description=description,
                        display_name=display_name,
                        icon=icon,
                        plural_display_name=plural_display_name,
                        primary_key_column=primary_key_column,
                    ),
                    UpdateObjectTypeRequest,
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
        return decode_response(response, ObjectType)

    def list_object_type_instances(
        self,
        organization_id: UUID,
        object_type_id: UUID,
        *,
        limit: int | None = None,
        offset: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncPaginator[ObjectInstance, InstancePage]:
        """A page of an object type's instances (real rows of its backing table).

        :param limit: Page size (1–200, default 50)
        :param offset: Rows to skip (default 0)"""

        async def fetch(page_param: int | None) -> InstancePage:
            response = await self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/instances",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                        "object_type_id": encode_path_param(
                            "object_type_id", object_type_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "limit": limit,
                            "offset": page_param,
                        },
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
            return decode_response(response, InstancePage)

        paging = OffsetPaging[InstancePage, ObjectInstance](
            items=lambda body: body.instances,
            has_more=lambda body: body.has_more,
        )
        return AsyncPaginator(lambda: async_first_page(fetch, offset, paging))

    async def retrieve_object_type_instance(
        self,
        organization_id: UUID,
        object_type_id: UUID,
        primary_key: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ObjectInstance:
        """One instance by its primary-key value."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/instances/{primary_key}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "object_type_id": encode_path_param(
                        "object_type_id", object_type_id, "simple", False
                    ),
                    "primary_key": primary_key,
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
        return decode_response(response, ObjectInstance)

    def retrieve_object_type_instance_link(
        self,
        organization_id: UUID,
        object_type_id: UUID,
        primary_key: str,
        link_type_id: UUID,
        *,
        limit: int | None = None,
        offset: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncPaginator[ObjectInstance, InstancePage]:
        """Instances reachable from one instance across a link type — the graph
        traversal (e.g. a patient's encounters). Resolves the link direction, reads
        the join value off the source instance, then queries the other side.

        :param limit: Page size (1–200, default 50)
        :param offset: Rows to skip (default 0)"""

        async def fetch(page_param: int | None) -> InstancePage:
            response = await self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/instances/{primary_key}/links/{link_type_id}",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                        "object_type_id": encode_path_param(
                            "object_type_id", object_type_id, "simple", False
                        ),
                        "primary_key": primary_key,
                        "link_type_id": encode_path_param(
                            "link_type_id", link_type_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "limit": limit,
                            "offset": page_param,
                        },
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
            return decode_response(response, InstancePage)

        paging = OffsetPaging[InstancePage, ObjectInstance](
            items=lambda body: body.instances,
            has_more=lambda body: body.has_more,
        )
        return AsyncPaginator(lambda: async_first_page(fetch, offset, paging))

    async def create_object_type_property(
        self,
        organization_id: UUID,
        object_type_id: UUID,
        *,
        api_name: str,
        data_type: str,
        display_name: str,
        description: str | None | Unset = UNSET,
        is_primary_key: bool | None = None,
        is_title: bool | None = None,
        source_column: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PropertyDefinition:
        """`POST /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/properties`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/properties",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "object_type_id": encode_path_param(
                        "object_type_id", object_type_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreatePropertyDefinitionRequest(
                        api_name=api_name,
                        data_type=data_type,
                        description=description,
                        display_name=display_name,
                        is_primary_key=is_primary_key,
                        is_title=is_title,
                        source_column=source_column,
                    ),
                    CreatePropertyDefinitionRequest,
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
        return decode_response(response, PropertyDefinition)

    async def delete_property(
        self,
        organization_id: UUID,
        property_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/orgs/{organization_id}/ontology/properties/{property_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/orgs/{organization_id}/ontology/properties/{property_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "property_id": encode_path_param(
                        "property_id", property_id, "simple", False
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

    async def update_property(
        self,
        organization_id: UUID,
        property_id: UUID,
        *,
        data_type: str | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        display_name: str | None | Unset = UNSET,
        is_primary_key: bool | None | Unset = UNSET,
        is_title: bool | None | Unset = UNSET,
        source_column: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PropertyDefinition:
        """`PATCH /api/v1/orgs/{organization_id}/ontology/properties/{property_id}`."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/orgs/{organization_id}/ontology/properties/{property_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "property_id": encode_path_param(
                        "property_id", property_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdatePropertyDefinitionRequest(
                        data_type=data_type,
                        description=description,
                        display_name=display_name,
                        is_primary_key=is_primary_key,
                        is_title=is_title,
                        source_column=source_column,
                    ),
                    UpdatePropertyDefinitionRequest,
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
        return decode_response(response, PropertyDefinition)


class AsyncOntologyWithRawResponse:
    """The methods of :class:`AsyncOntology`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncOntology) -> None:
        self.list_action_types = async_to_raw_response_wrapper(
            resource.list_action_types
        )
        self.create_action_type = async_to_raw_response_wrapper(
            resource.create_action_type
        )
        self.retrieve_action_type = async_to_raw_response_wrapper(
            resource.retrieve_action_type
        )
        self.delete_action_type = async_to_raw_response_wrapper(
            resource.delete_action_type
        )
        self.update_action_type = async_to_raw_response_wrapper(
            resource.update_action_type
        )
        self.execute_action_type = async_to_raw_response_wrapper(
            resource.execute_action_type
        )
        self.apply = async_to_raw_response_wrapper(resource.apply)
        self.assistant = async_to_raw_response_wrapper(resource.assistant)
        self.generate = async_to_raw_response_wrapper(resource.generate)
        self.list_link_types = async_to_raw_response_wrapper(resource.list_link_types)
        self.create_link_type = async_to_raw_response_wrapper(resource.create_link_type)
        self.retrieve_link_type = async_to_raw_response_wrapper(
            resource.retrieve_link_type
        )
        self.delete_link_type = async_to_raw_response_wrapper(resource.delete_link_type)
        self.update_link_type = async_to_raw_response_wrapper(resource.update_link_type)
        self.list_object_types = async_to_raw_response_wrapper(
            resource.list_object_types
        )
        self.create_object_type = async_to_raw_response_wrapper(
            resource.create_object_type
        )
        self.retrieve_object_type = async_to_raw_response_wrapper(
            resource.retrieve_object_type
        )
        self.delete_object_type = async_to_raw_response_wrapper(
            resource.delete_object_type
        )
        self.update_object_type = async_to_raw_response_wrapper(
            resource.update_object_type
        )
        self.list_object_type_instances = async_to_raw_response_wrapper(
            resource.list_object_type_instances
        )
        self.retrieve_object_type_instance = async_to_raw_response_wrapper(
            resource.retrieve_object_type_instance
        )
        self.retrieve_object_type_instance_link = async_to_raw_response_wrapper(
            resource.retrieve_object_type_instance_link
        )
        self.create_object_type_property = async_to_raw_response_wrapper(
            resource.create_object_type_property
        )
        self.delete_property = async_to_raw_response_wrapper(resource.delete_property)
        self.update_property = async_to_raw_response_wrapper(resource.update_property)


class Ontology(ApiBaseSync):
    """Ontology API."""

    @property
    def with_raw_response(self) -> OntologyWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return OntologyWithRawResponse(self)

    def list_action_types(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[ActionType]:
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

    def create_action_type(
        self,
        organization_id: UUID,
        *,
        api_name: str,
        display_name: str,
        object_type_id: UUID,
        operation: str,
        description: str | None | Unset = UNSET,
        parameters: list[ActionParameter] | None = None,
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

    def retrieve_action_type(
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

    def delete_action_type(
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

    def update_action_type(
        self,
        organization_id: UUID,
        action_type_id: UUID,
        *,
        description: str | None | Unset = UNSET,
        display_name: str | None | Unset = UNSET,
        operation: str | None | Unset = UNSET,
        parameters: list[ActionParameter] | None | Unset = UNSET,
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

    def execute_action_type(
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

    def apply(
        self,
        organization_id: UUID,
        *,
        catalog: str,
        data_dock_id: UUID,
        proposal: OntologyProposal,
        schema: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AppliedProposal:
        """One-click persist of a reviewed (possibly user-edited) proposal. Not
        idempotent in the HTTP sense but idempotent-*ish* in effect: object types
        and link types that already exist (by `api_name`) are skipped rather than
        erroring, so re-submitting after editing only creates what's missing."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/orgs/{organization_id}/ontology/apply",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    ApplyOntologyProposalRequest(
                        catalog=catalog,
                        data_dock_id=data_dock_id,
                        proposal=proposal,
                        schema=schema,
                    ),
                    ApplyOntologyProposalRequest,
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
        return decode_response(response, AppliedProposal)

    def assistant(
        self,
        organization_id: UUID,
        *,
        question: str,
        model: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AssistantAnswer:
        """Natural-language Q&A over the org's semantic model. Grounds the LLM on the
        ontology DEFINITIONS only (object types, properties, links, actions — pure
        console-DB metadata, no Trino), so it answers "how do X and Y relate?" /
        "what can I do to Z?" and returns validated `api_name` pointers the UI turns
        into one-click chips. Invented suggestions are dropped server-side.

        :param model: Model override, same contract as [`GenerateOntologyRequest::model`]; `None` uses the deployment's configured copilot model."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/orgs/{organization_id}/ontology/assistant",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    AssistantRequest(
                        model=model,
                        question=question,
                    ),
                    AssistantRequest,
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
        return decode_response(response, AssistantAnswer)

    def generate(
        self,
        organization_id: UUID,
        *,
        data_dock_id: UUID,
        catalog: str | None | Unset = UNSET,
        instructions: str | None | Unset = UNSET,
        model: str | None | Unset = UNSET,
        schema: str | None | Unset = UNSET,
        tables: list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OntologyProposal:
        """Data Dock schema in, semantic-model proposal out. The schema is fetched
        through `tiny_query_service.get_schema` with the caller's own JWT —
        EXACTLY the grounding call `generate_dashboard_widgets` makes — so
        generation can never see more of the dock than the caller is themselves
        authorized to query.

        :param catalog: Narrow grounding to one catalog (defaults to every catalog visible through the dock).
        :param data_dock_id: Data Dock whose schema grounds the generation (fetched with the caller's own JWT — same trust boundary as the dashboard copilot and the SQL editor).
        :param instructions: Free-form extra guidance appended to the system prompt ("skip the audit_* tables", "prefer plural display names in French"...).
        :param model: Model override; defaults to the platform's generation model.
        :param schema: Narrow grounding to one schema within `catalog`.
        :param tables: Narrow grounding to specific tables (by name, any schema/catalog matched above). Empty means "every table in scope"."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/orgs/{organization_id}/ontology/generate",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    GenerateOntologyRequest(
                        catalog=catalog,
                        data_dock_id=data_dock_id,
                        instructions=instructions,
                        model=model,
                        schema=schema,
                        tables=tables,
                    ),
                    GenerateOntologyRequest,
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
        return decode_response(response, OntologyProposal)

    def list_link_types(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[LinkType]:
        """`GET /api/v1/orgs/{organization_id}/ontology/link-types`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/ontology/link-types",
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
        return decode_response(response, list[LinkType])

    def create_link_type(
        self,
        organization_id: UUID,
        *,
        api_name: str,
        cardinality: str,
        display_name: str,
        source_object_type_id: UUID,
        target_object_type_id: UUID,
        description: str | None | Unset = UNSET,
        source_property: str | None | Unset = UNSET,
        target_property: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> LinkType:
        """`POST /api/v1/orgs/{organization_id}/ontology/link-types`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/orgs/{organization_id}/ontology/link-types",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateLinkTypeRequest(
                        api_name=api_name,
                        cardinality=cardinality,
                        description=description,
                        display_name=display_name,
                        source_object_type_id=source_object_type_id,
                        source_property=source_property,
                        target_object_type_id=target_object_type_id,
                        target_property=target_property,
                    ),
                    CreateLinkTypeRequest,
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
        return decode_response(response, LinkType)

    def retrieve_link_type(
        self,
        organization_id: UUID,
        link_type_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> LinkType:
        """`GET /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "link_type_id": encode_path_param(
                        "link_type_id", link_type_id, "simple", False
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
        return decode_response(response, LinkType)

    def delete_link_type(
        self,
        organization_id: UUID,
        link_type_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "link_type_id": encode_path_param(
                        "link_type_id", link_type_id, "simple", False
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

    def update_link_type(
        self,
        organization_id: UUID,
        link_type_id: UUID,
        *,
        cardinality: str | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        display_name: str | None | Unset = UNSET,
        source_property: str | None | Unset = UNSET,
        target_property: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> LinkType:
        """`PATCH /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}`."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "link_type_id": encode_path_param(
                        "link_type_id", link_type_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateLinkTypeRequest(
                        cardinality=cardinality,
                        description=description,
                        display_name=display_name,
                        source_property=source_property,
                        target_property=target_property,
                    ),
                    UpdateLinkTypeRequest,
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
        return decode_response(response, LinkType)

    def list_object_types(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[ObjectType]:
        """`GET /api/v1/orgs/{organization_id}/ontology/object-types`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/ontology/object-types",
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
        return decode_response(response, list[ObjectType])

    def create_object_type(
        self,
        organization_id: UUID,
        *,
        api_name: str,
        display_name: str,
        backing_catalog: str | None | Unset = UNSET,
        backing_schema: str | None | Unset = UNSET,
        backing_table: str | None | Unset = UNSET,
        color: str | None | Unset = UNSET,
        data_dock_id: UUID | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        icon: str | None | Unset = UNSET,
        plural_display_name: str | None | Unset = UNSET,
        primary_key_column: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ObjectType:
        """`POST /api/v1/orgs/{organization_id}/ontology/object-types`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/orgs/{organization_id}/ontology/object-types",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateObjectTypeRequest(
                        api_name=api_name,
                        backing_catalog=backing_catalog,
                        backing_schema=backing_schema,
                        backing_table=backing_table,
                        color=color,
                        data_dock_id=data_dock_id,
                        description=description,
                        display_name=display_name,
                        icon=icon,
                        plural_display_name=plural_display_name,
                        primary_key_column=primary_key_column,
                    ),
                    CreateObjectTypeRequest,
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
        return decode_response(response, ObjectType)

    def retrieve_object_type(
        self,
        organization_id: UUID,
        object_type_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ObjectTypeWithProperties:
        """`GET /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "object_type_id": encode_path_param(
                        "object_type_id", object_type_id, "simple", False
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
        return decode_response(response, ObjectTypeWithProperties)

    def delete_object_type(
        self,
        organization_id: UUID,
        object_type_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "object_type_id": encode_path_param(
                        "object_type_id", object_type_id, "simple", False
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

    def update_object_type(
        self,
        organization_id: UUID,
        object_type_id: UUID,
        *,
        backing_catalog: str | None | Unset = UNSET,
        backing_schema: str | None | Unset = UNSET,
        backing_table: str | None | Unset = UNSET,
        color: str | None | Unset = UNSET,
        data_dock_id: UUID | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        display_name: str | None | Unset = UNSET,
        icon: str | None | Unset = UNSET,
        plural_display_name: str | None | Unset = UNSET,
        primary_key_column: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ObjectType:
        """`PATCH /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}`."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "object_type_id": encode_path_param(
                        "object_type_id", object_type_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateObjectTypeRequest(
                        backing_catalog=backing_catalog,
                        backing_schema=backing_schema,
                        backing_table=backing_table,
                        color=color,
                        data_dock_id=data_dock_id,
                        description=description,
                        display_name=display_name,
                        icon=icon,
                        plural_display_name=plural_display_name,
                        primary_key_column=primary_key_column,
                    ),
                    UpdateObjectTypeRequest,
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
        return decode_response(response, ObjectType)

    def list_object_type_instances(
        self,
        organization_id: UUID,
        object_type_id: UUID,
        *,
        limit: int | None = None,
        offset: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SyncPage[ObjectInstance, InstancePage]:
        """A page of an object type's instances (real rows of its backing table).

        :param limit: Page size (1–200, default 50)
        :param offset: Rows to skip (default 0)"""

        def fetch(page_param: int | None) -> InstancePage:
            response = self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/instances",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                        "object_type_id": encode_path_param(
                            "object_type_id", object_type_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "limit": limit,
                            "offset": page_param,
                        },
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
            return decode_response(response, InstancePage)

        paging = OffsetPaging[InstancePage, ObjectInstance](
            items=lambda body: body.instances,
            has_more=lambda body: body.has_more,
        )
        return first_page(fetch, offset, paging)

    def retrieve_object_type_instance(
        self,
        organization_id: UUID,
        object_type_id: UUID,
        primary_key: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ObjectInstance:
        """One instance by its primary-key value."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/instances/{primary_key}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "object_type_id": encode_path_param(
                        "object_type_id", object_type_id, "simple", False
                    ),
                    "primary_key": primary_key,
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
        return decode_response(response, ObjectInstance)

    def retrieve_object_type_instance_link(
        self,
        organization_id: UUID,
        object_type_id: UUID,
        primary_key: str,
        link_type_id: UUID,
        *,
        limit: int | None = None,
        offset: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SyncPage[ObjectInstance, InstancePage]:
        """Instances reachable from one instance across a link type — the graph
        traversal (e.g. a patient's encounters). Resolves the link direction, reads
        the join value off the source instance, then queries the other side.

        :param limit: Page size (1–200, default 50)
        :param offset: Rows to skip (default 0)"""

        def fetch(page_param: int | None) -> InstancePage:
            response = self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/instances/{primary_key}/links/{link_type_id}",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                        "object_type_id": encode_path_param(
                            "object_type_id", object_type_id, "simple", False
                        ),
                        "primary_key": primary_key,
                        "link_type_id": encode_path_param(
                            "link_type_id", link_type_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "limit": limit,
                            "offset": page_param,
                        },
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
            return decode_response(response, InstancePage)

        paging = OffsetPaging[InstancePage, ObjectInstance](
            items=lambda body: body.instances,
            has_more=lambda body: body.has_more,
        )
        return first_page(fetch, offset, paging)

    def create_object_type_property(
        self,
        organization_id: UUID,
        object_type_id: UUID,
        *,
        api_name: str,
        data_type: str,
        display_name: str,
        description: str | None | Unset = UNSET,
        is_primary_key: bool | None = None,
        is_title: bool | None = None,
        source_column: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PropertyDefinition:
        """`POST /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/properties`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/properties",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "object_type_id": encode_path_param(
                        "object_type_id", object_type_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreatePropertyDefinitionRequest(
                        api_name=api_name,
                        data_type=data_type,
                        description=description,
                        display_name=display_name,
                        is_primary_key=is_primary_key,
                        is_title=is_title,
                        source_column=source_column,
                    ),
                    CreatePropertyDefinitionRequest,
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
        return decode_response(response, PropertyDefinition)

    def delete_property(
        self,
        organization_id: UUID,
        property_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/orgs/{organization_id}/ontology/properties/{property_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/orgs/{organization_id}/ontology/properties/{property_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "property_id": encode_path_param(
                        "property_id", property_id, "simple", False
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

    def update_property(
        self,
        organization_id: UUID,
        property_id: UUID,
        *,
        data_type: str | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        display_name: str | None | Unset = UNSET,
        is_primary_key: bool | None | Unset = UNSET,
        is_title: bool | None | Unset = UNSET,
        source_column: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PropertyDefinition:
        """`PATCH /api/v1/orgs/{organization_id}/ontology/properties/{property_id}`."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/orgs/{organization_id}/ontology/properties/{property_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "property_id": encode_path_param(
                        "property_id", property_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdatePropertyDefinitionRequest(
                        data_type=data_type,
                        description=description,
                        display_name=display_name,
                        is_primary_key=is_primary_key,
                        is_title=is_title,
                        source_column=source_column,
                    ),
                    UpdatePropertyDefinitionRequest,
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
        return decode_response(response, PropertyDefinition)


class OntologyWithRawResponse:
    """The methods of :class:`Ontology`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Ontology) -> None:
        self.list_action_types = to_raw_response_wrapper(resource.list_action_types)
        self.create_action_type = to_raw_response_wrapper(resource.create_action_type)
        self.retrieve_action_type = to_raw_response_wrapper(
            resource.retrieve_action_type
        )
        self.delete_action_type = to_raw_response_wrapper(resource.delete_action_type)
        self.update_action_type = to_raw_response_wrapper(resource.update_action_type)
        self.execute_action_type = to_raw_response_wrapper(resource.execute_action_type)
        self.apply = to_raw_response_wrapper(resource.apply)
        self.assistant = to_raw_response_wrapper(resource.assistant)
        self.generate = to_raw_response_wrapper(resource.generate)
        self.list_link_types = to_raw_response_wrapper(resource.list_link_types)
        self.create_link_type = to_raw_response_wrapper(resource.create_link_type)
        self.retrieve_link_type = to_raw_response_wrapper(resource.retrieve_link_type)
        self.delete_link_type = to_raw_response_wrapper(resource.delete_link_type)
        self.update_link_type = to_raw_response_wrapper(resource.update_link_type)
        self.list_object_types = to_raw_response_wrapper(resource.list_object_types)
        self.create_object_type = to_raw_response_wrapper(resource.create_object_type)
        self.retrieve_object_type = to_raw_response_wrapper(
            resource.retrieve_object_type
        )
        self.delete_object_type = to_raw_response_wrapper(resource.delete_object_type)
        self.update_object_type = to_raw_response_wrapper(resource.update_object_type)
        self.list_object_type_instances = to_raw_response_wrapper(
            resource.list_object_type_instances
        )
        self.retrieve_object_type_instance = to_raw_response_wrapper(
            resource.retrieve_object_type_instance
        )
        self.retrieve_object_type_instance_link = to_raw_response_wrapper(
            resource.retrieve_object_type_instance_link
        )
        self.create_object_type_property = to_raw_response_wrapper(
            resource.create_object_type_property
        )
        self.delete_property = to_raw_response_wrapper(resource.delete_property)
        self.update_property = to_raw_response_wrapper(resource.update_property)
