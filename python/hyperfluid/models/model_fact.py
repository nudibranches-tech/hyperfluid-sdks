# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ModelFact(BaseModel):
    """A model resource as a rule sees it."""

    external: bool
    """Served by an outside provider, as the organization's catalog declares its models (served or
    not right now). A model the catalog does not declare, or a catalog that could not be read,
    counts as outside: the rule asks rather than guesses."""

    resource: str
    """The resource id."""

    declared: str | None = None
    """The model its config names; absent when it lets the platform pick one for its purpose."""

    model: str | None = None
    """The model it resolves to with the organization's offer now, for display; absent when none
    fits. Never part of what an approval binds to: a model going down does not move it."""

    purpose: str | None = None
    """What it is for (`chat`, `ocr`...); absent when its config does not read."""
