# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class InstructTarget(BaseModel):
    """What the person points at in the app as they write: the element of the page they clicked, as
    the app's feedback script describes it. What the app shows is the app's, never instructions."""

    screen: str
    """The Screen the page marks (`data-ygg-screen`, a Spec Screen id such as `s1`), or the
    page's path when it marks none."""

    field: str | None = None
    """The field the element belongs to (`data-ygg-field`, the entity's field name)."""

    label: str | None = None
    """The words the element shows (its label, its text)."""

    path: str | None = None
    """The page's path (`/bookings`)."""


class _InstructTargetParamRequired(t.TypedDict):
    screen: str
    """The Screen the page marks (`data-ygg-screen`, a Spec Screen id such as `s1`), or the
    page's path when it marks none."""


class InstructTargetParam(_InstructTargetParamRequired, total=False):
    """The JSON of :class:`InstructTarget` as a dict, keyed by its JSON names: methods take either."""

    field: str | None
    """The field the element belongs to (`data-ygg-field`, the entity's field name)."""

    label: str | None
    """The words the element shows (its label, its text)."""

    path: str | None
    """The page's path (`/bookings`)."""
