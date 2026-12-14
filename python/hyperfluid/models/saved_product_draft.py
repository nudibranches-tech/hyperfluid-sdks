# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SavedProductDraft(BaseModel):
    """A saved New product: its id (the one its pages' URLs carry), its name, the workshop's state,
    and, once an app was created from it, that app."""

    created_at: datetime

    form: dict[str, t.Any]

    id: UUID

    name: str

    saved_at: datetime

    product_id: UUID | None = None
    """The app created from it. A draft used for an app is kept (which conversation an app came
    from), and its pages send on to the app's."""

    used_at: datetime | None = None
    """When the app was created from it; absent while it is a draft in progress."""
