# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class AssistantRequest(BaseModel):
    """A natural-language question about the org's ontology."""

    question: str

    model: str | None | Unset = UNSET
    """Model override, same contract as `model`;
    absent uses the deployment's configured copilot model."""


class _AssistantRequestParamRequired(t.TypedDict):
    question: str


class AssistantRequestParam(_AssistantRequestParamRequired, total=False):
    """The JSON of :class:`AssistantRequest` as a dict, keyed by its JSON names: methods take either."""

    model: str | None
    """Model override, same contract as `model`;
    absent uses the deployment's configured copilot model."""
