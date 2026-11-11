# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .system_one_question import SystemOneQuestion, SystemOneQuestionParam


@dataclasses.dataclass(kw_only=True)
class DecideStepConfig(BaseModel):
    """A rows-mode decide step added after a document pipeline's text extraction."""

    questions: dict[str, SystemOneQuestion]
    """System One questions keyed by question id `[a-z0-9_]{1,32}`."""

    url: str
    """Per-model gateway URL `<gw>/v1/organizations/<org>/(models|shared-models)/<model>`.
    The operator mints the pipeline's gateway key for it."""

    max_content_chars: int | None = None
    """Cap on the row content sent as the decision state, in characters."""

    route_by: str | None = None
    """Id of a `choice` question whose label becomes the row's category, so a
    category router downstream files the document by it."""


class _DecideStepConfigParamRequired(t.TypedDict):
    questions: t.Mapping[str, SystemOneQuestion | SystemOneQuestionParam]
    """System One questions keyed by question id `[a-z0-9_]{1,32}`."""

    url: str
    """Per-model gateway URL `<gw>/v1/organizations/<org>/(models|shared-models)/<model>`.
    The operator mints the pipeline's gateway key for it."""


class DecideStepConfigParam(_DecideStepConfigParamRequired, total=False):
    """The JSON of :class:`DecideStepConfig` as a dict, keyed by its JSON names: methods take either."""

    max_content_chars: int | None
    """Cap on the row content sent as the decision state, in characters."""

    route_by: str | None
    """Id of a `choice` question whose label becomes the row's category, so a
    category router downstream files the document by it."""
