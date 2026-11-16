# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class AiAgentWidgetConfig(BaseModel):
    """A widget configuration. Unset optional fields stay unset on the agent: their
    defaults are applied where they are used, never stored."""

    privacy_url: str
    """The customer's privacy notice, `https://`. Required."""

    allow_any_origin: bool | None = None
    """Accept any origin. Deliberately explicit; the console flags it."""

    allowed_origins: list[str] | None = None
    """Origins allowed to embed the widget, each `https://host[:port]`
    (`http://` only for localhost). Required unless `allow_any_origin`."""

    colour: str | None | Unset = UNSET
    """`#rrggbb`. Refused when neither dark nor white text reaches WCAG AA on it."""

    greeting: str | None | Unset = UNSET

    lang: str | None | Unset = UNSET
    """`fr` or `en`."""

    max_question_length: int | None | Unset = UNSET
    """Longest visitor question, 1-4000 characters. Unset: 800."""

    session_retention_hours: int | None | Unset = UNSET
    """Idle widget conversations are kept this long, 1-720 hours. Unset: 24."""

    suggestions: list[str] | None = None
    """Up to 6 suggestion chips, 200 characters each."""

    title: str | None | Unset = UNSET


class _AiAgentWidgetConfigParamRequired(t.TypedDict):
    privacy_url: str
    """The customer's privacy notice, `https://`. Required."""


class AiAgentWidgetConfigParam(_AiAgentWidgetConfigParamRequired, total=False):
    """The JSON of :class:`AiAgentWidgetConfig` as a dict, keyed by its JSON names: methods take either."""

    allow_any_origin: bool
    """Accept any origin. Deliberately explicit; the console flags it."""

    allowed_origins: list[str]
    """Origins allowed to embed the widget, each `https://host[:port]`
    (`http://` only for localhost). Required unless `allow_any_origin`."""

    colour: str | None
    """`#rrggbb`. Refused when neither dark nor white text reaches WCAG AA on it."""

    greeting: str | None

    lang: str | None
    """`fr` or `en`."""

    max_question_length: int | None
    """Longest visitor question, 1-4000 characters. Unset: 800."""

    session_retention_hours: int | None
    """Idle widget conversations are kept this long, 1-720 hours. Unset: 24."""

    suggestions: list[str]
    """Up to 6 suggestion chips, 200 characters each."""

    title: str | None
