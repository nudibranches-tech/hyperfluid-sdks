# this file is @generated
"""Ontology API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AppliedProposal,
    ApplyOntologyProposalRequest,
    AssistantAnswer,
    AssistantRequest,
    GenerateOntologyRequest,
    OntologyProposal,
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
from .ontology_action_types import (
    AsyncOntologyActionTypes,
    AsyncOntologyActionTypesWithRawResponse,
    OntologyActionTypes,
    OntologyActionTypesWithRawResponse,
)
from .ontology_link_types import (
    AsyncOntologyLinkTypes,
    AsyncOntologyLinkTypesWithRawResponse,
    OntologyLinkTypes,
    OntologyLinkTypesWithRawResponse,
)
from .ontology_object_types import (
    AsyncOntologyObjectTypes,
    AsyncOntologyObjectTypesWithRawResponse,
    OntologyObjectTypes,
    OntologyObjectTypesWithRawResponse,
)
from .ontology_properties import (
    AsyncOntologyProperties,
    AsyncOntologyPropertiesWithRawResponse,
    OntologyProperties,
    OntologyPropertiesWithRawResponse,
)

if t.TYPE_CHECKING:
    from ..models import (
        OntologyProposalParam,
    )


class AsyncOntology(ApiBaseAsync):
    """Ontology API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncOntologyWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncOntologyWithRawResponse(self)

    @functools.cached_property
    def action_types(self) -> AsyncOntologyActionTypes:
        """The action types API."""
        return AsyncOntologyActionTypes(self._cfg, self._httpx_client)

    @functools.cached_property
    def link_types(self) -> AsyncOntologyLinkTypes:
        """The link types API."""
        return AsyncOntologyLinkTypes(self._cfg, self._httpx_client)

    @functools.cached_property
    def object_types(self) -> AsyncOntologyObjectTypes:
        """The object types API."""
        return AsyncOntologyObjectTypes(self._cfg, self._httpx_client)

    @functools.cached_property
    def properties(self) -> AsyncOntologyProperties:
        """The properties API."""
        return AsyncOntologyProperties(self._cfg, self._httpx_client)

    async def apply(
        self,
        organization_id: UUID,
        *,
        catalog: str,
        data_dock_id: UUID,
        proposal: OntologyProposal | OntologyProposalParam,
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


class AsyncOntologyWithRawResponse:
    """The methods of :class:`AsyncOntology`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncOntology) -> None:
        self._resource = resource
        self.apply = async_to_raw_response_wrapper(resource.apply)
        self.assistant = async_to_raw_response_wrapper(resource.assistant)
        self.generate = async_to_raw_response_wrapper(resource.generate)

    @property
    def action_types(self) -> AsyncOntologyActionTypesWithRawResponse:
        """The action types API."""
        return AsyncOntologyActionTypesWithRawResponse(self._resource.action_types)

    @property
    def link_types(self) -> AsyncOntologyLinkTypesWithRawResponse:
        """The link types API."""
        return AsyncOntologyLinkTypesWithRawResponse(self._resource.link_types)

    @property
    def object_types(self) -> AsyncOntologyObjectTypesWithRawResponse:
        """The object types API."""
        return AsyncOntologyObjectTypesWithRawResponse(self._resource.object_types)

    @property
    def properties(self) -> AsyncOntologyPropertiesWithRawResponse:
        """The properties API."""
        return AsyncOntologyPropertiesWithRawResponse(self._resource.properties)


class Ontology(ApiBaseSync):
    """Ontology API."""

    @property
    def with_raw_response(self) -> OntologyWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return OntologyWithRawResponse(self)

    @functools.cached_property
    def action_types(self) -> OntologyActionTypes:
        """The action types API."""
        return OntologyActionTypes(self._cfg, self._httpx_client)

    @functools.cached_property
    def link_types(self) -> OntologyLinkTypes:
        """The link types API."""
        return OntologyLinkTypes(self._cfg, self._httpx_client)

    @functools.cached_property
    def object_types(self) -> OntologyObjectTypes:
        """The object types API."""
        return OntologyObjectTypes(self._cfg, self._httpx_client)

    @functools.cached_property
    def properties(self) -> OntologyProperties:
        """The properties API."""
        return OntologyProperties(self._cfg, self._httpx_client)

    def apply(
        self,
        organization_id: UUID,
        *,
        catalog: str,
        data_dock_id: UUID,
        proposal: OntologyProposal | OntologyProposalParam,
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


class OntologyWithRawResponse:
    """The methods of :class:`Ontology`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Ontology) -> None:
        self._resource = resource
        self.apply = to_raw_response_wrapper(resource.apply)
        self.assistant = to_raw_response_wrapper(resource.assistant)
        self.generate = to_raw_response_wrapper(resource.generate)

    @property
    def action_types(self) -> OntologyActionTypesWithRawResponse:
        """The action types API."""
        return OntologyActionTypesWithRawResponse(self._resource.action_types)

    @property
    def link_types(self) -> OntologyLinkTypesWithRawResponse:
        """The link types API."""
        return OntologyLinkTypesWithRawResponse(self._resource.link_types)

    @property
    def object_types(self) -> OntologyObjectTypesWithRawResponse:
        """The object types API."""
        return OntologyObjectTypesWithRawResponse(self._resource.object_types)

    @property
    def properties(self) -> OntologyPropertiesWithRawResponse:
        """The properties API."""
        return OntologyPropertiesWithRawResponse(self._resource.properties)
