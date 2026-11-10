# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class AssistantRequest(BaseModel):
    """A natural-language question about the org's ontology. The assistant is
    grounded ONLY on the semantic definitions (object types, properties, links,
    actions) — pure console-DB metadata, no Trino — so it can answer "how do
    Patient and Encounter relate?" or "what can I do to an Encounter?" and point
    the user at the right object type / action to open next. It resolves no
    instances itself; navigating to real rows stays the (JWT-governed) instance
    layer's job."""

    question: str

    model: str | None | Unset = UNSET
    """Model override, same contract as [`GenerateOntologyRequest::model`];
    `None` uses the deployment's configured copilot model."""


class _AssistantRequestParamRequired(t.TypedDict):
    question: str


class AssistantRequestParam(_AssistantRequestParamRequired, total=False):
    """The JSON of :class:`AssistantRequest` as a dict, keyed by its JSON names: methods take either."""

    model: str | None
    """Model override, same contract as [`GenerateOntologyRequest::model`];
    `None` uses the deployment's configured copilot model."""
